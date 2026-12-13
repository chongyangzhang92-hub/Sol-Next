package ai.sol.next.core.agent

import ai.sol.next.core.graph.MultiTouchPoint
import ai.sol.next.core.graph.MultiTouchTrack
import ai.sol.next.core.graph.OsDriverPort
import kotlinx.serialization.json.*
import kotlin.math.*

/** Decodes an entire batch before dispatch. An invalid finger invalidates the whole gesture. */
internal object SolGesturePaths {
    suspend fun dispatch(args: JsonObject, width: Int, height: Int, driver: OsDriverPort): String? {
        val tracks = decode(args, width, height) ?: return null
        return driver.multiTouch(tracks)
    }

    val pointSchema = buildJsonObject {
        put("type","array")
        put("minItems",2)
        put("maxItems",32)
        put("description","含按下和抬起的完整航点。at_ms 为整组手势开始后的绝对毫秒，全部递增或全部留空。连续坐标相同表示按住。")
        put("items",buildJsonObject {
            put("type","object")
            put("properties",buildJsonObject {
                for (axis in listOf("x", "y", "at_ms")) put(axis,buildJsonObject {
                    put("type","integer")
                    put("minimum",0)
                    put("maximum",if (axis == "at_ms") 4500 else 999)
                })
            })
            put("required",buildJsonArray { add("x");add("y") })
        })
    }
    private fun JsonObject.number(name: String): Double? {
        if (name !in this) return null
        return (this[name] as? JsonPrimitive)?.doubleOrNull?.takeIf { it.isFinite() }
            ?: error("Invalid $name")
    }
    private fun JsonObject.time(name: String): Long? {
        if (name !in this) return null
        return (this[name] as? JsonPrimitive)?.longOrNull?.takeIf { it in 0..4500 }
            ?: error("Invalid $name")
    }
    private fun JsonObject.coord(name: String, dimension: Int): Int? {
        val n = number(name) ?: return null
        require(n >= 0)
        return when {
            n <= 1.0 && this[name]?.jsonPrimitive?.content != "1" -> (n * 999).roundToInt()
            n <= 999 -> n.roundToInt()
            dimension > 999 && n <= dimension -> (n * 999 / dimension).roundToInt()
            dimension <= 999 && n <= 1280 -> (n * 999 / 1280).roundToInt()
            else -> error("Outside display")
        }
    }

    fun decode(args: JsonObject, width: Int, height: Int): List<MultiTouchTrack>? = try {
        when ((args["kind"] as? JsonPrimitive)?.content?.lowercase()) {
            "multi_touch", "multitouch" -> {
                val tracks = args.getValue("tracks").jsonArray
                require(tracks.size in 1..5)
                tracks.map { track(it.jsonObject, width, height) }
            }
            "rotate", "pinch_rotate", "pinch" -> rotate(args, width, height)
            else -> null
        }
    } catch (_: IllegalArgumentException) { null }
      catch (_: IllegalStateException) { null }
      catch (_: NoSuchElementException) { null }

    private fun track(o: JsonObject, w: Int, h: Int): MultiTouchTrack {
        val x = o.coord("x1", w) ?: o.coord("x", w)
        val y = o.coord("y1", h) ?: o.coord("y", h)
        val ex = o.coord("x2", w)
        val ey = o.coord("y2", h)
        val start = o.time("start_ms")
        val end = o.time("end_ms")
        val points = o["points"]?.jsonArray
        if (points == null) {
            val down = start ?: 0L
            val up = end ?: down + 350L
            require(x != null && y != null && down <= 4000 && up in down + 40..4500L)
            return MultiTouchTrack(x, y, ex ?: x, ey ?: y, down, up)
        }
        require(points.size in 2..32)
        val times = points.map { it.jsonObject.time("at_ms") }
        require(times.all { it == null } || times.none { it == null })
        val down = start ?: times.first() ?: 0L
        val up = end ?: times.last() ?: down + 350L
        require(down <= 4000 && up in down + 40..4500L)
        val parsed = points.mapIndexed { i, item ->
            val p = item.jsonObject
            MultiTouchPoint(requireNotNull(p.coord("x", w)), requireNotNull(p.coord("y", h)),
                times[i] ?: down + (up - down) * i / points.lastIndex)
        }
        val first = parsed.first()
        val last = parsed.last()
        require(first.atMs == down && last.atMs == up && parsed.zipWithNext().all { (a,b) -> b.atMs > a.atMs })
        require((x == null || x == first.x) && (y == null || y == first.y) &&
            (ex == null || ex == last.x) && (ey == null || ey == last.y))
        val smooth = o["curve"]?.let { requireNotNull(it.jsonPrimitive.booleanOrNull) } ?: false
        return complete(if (smooth) curve(parsed) else parsed)
    }

    private fun complete(points: List<MultiTouchPoint>): MultiTouchTrack {
        val a = points.first()
        val b = points.last()
        return MultiTouchTrack(a.x, a.y, b.x, b.y, a.atMs, b.atMs, points)
    }

    /** Bounded cubic Hermite interpolation. Stops at a reversal and never moves during a hold. */
    private fun curve(p: List<MultiTouchPoint>): List<MultiTouchPoint> = buildList {
        add(p.first())
        fun tangent(prev: Double, next: Double) =
            if (prev * next <= 0.0) 0.0 else 2.0 * prev * next / (prev + next)
        for (i in 0 until p.lastIndex) {
            val a = p[i]
            val b = p[i + 1]
            val duration = b.atMs - a.atMs
            val n = minOf((duration / 16).coerceAtLeast(1).toInt(), 96 / p.lastIndex)
            fun axis(t: Double, read: (MultiTouchPoint) -> Int): Int {
                fun slope(k: Int): Double = (read(p[k+1]) - read(p[k])).toDouble() / (p[k+1].atMs - p[k].atMs)
                val m = slope(i)
                val ma = if (i == 0) m else tangent(slope(i-1), m)
                val mb = if (i+1 == p.lastIndex) m else tangent(m, slope(i+1))
                val v = read(a) + (read(b)-read(a))*t*t*(3-2*t) +
                    duration*t*(1-t)*((1-t)*ma - t*mb)
                return v.roundToInt().coerceIn(min(read(a),read(b)), max(read(a),read(b)))
            }
            for (j in 1 until n) {
                val dt = duration * j / n
                val t = dt.toDouble() / duration
                add(MultiTouchPoint(axis(t) { it.x }, axis(t) { it.y }, a.atMs + dt))
            }
            add(b)
        }
    }

    /** Opposite fingers on a physical circle, even on tall portrait or ultrawide displays. */
    private fun rotate(o: JsonObject, width: Int, height: Int): List<MultiTouchTrack> {
        require(width > 0 && height > 0)
        val cx = o.coord("x1", width) ?: o.coord("x", width) ?: 500
        val cy = o.coord("y1", height) ?: o.coord("y", height) ?: 500
        val angle = requireNotNull(o.number("angle_deg"))
        val scale = o.number("scale") ?: 1.0
        val duration = o.time("duration_ms") ?: 500L
        require(angle in -360.0..360.0 && scale in 0.25..4.0 && duration in 100L..4500L)
        require(angle != 0.0 || scale != 1.0)
        val short = min(width, height).toDouble()
        val rx = short / width
        val ry = short / height
        val maxRadius = min(min(cx,999-cx)/rx, min(cy,999-cy)/ry) / max(1.0,scale)
        val radius = o.number("radius") ?: min(120.0, maxRadius)
        require(radius in 16.0..450.0 && radius <= maxRadius)
        val steps = max(ceil(abs(angle)/6).toInt(),(duration/16).toInt()).coerceIn(6,96)
        return listOf(-1,1).map { side ->
            complete((0..steps).map { i ->
                val at = duration * i / steps
                val f = at.toDouble() / duration
                val radians = Math.toRadians(angle * f)
                val r = side * radius * (1.0 + (scale-1.0)*f)
                MultiTouchPoint(cx+(cos(radians)*rx*r).roundToInt(),cy+(sin(radians)*ry*r).roundToInt(),at)
            })
        }
    }
}
