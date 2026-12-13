package ai.sol.next.core.agent

import ai.sol.next.core.graph.*
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.*
import org.junit.Assert.*
import org.junit.Test
import kotlin.math.*

class SolGesturePathsTest {
    private fun args(body:String) = Json.parseToJsonElement(body).jsonObject
    private fun tracks(items:String) = args("""{"kind":"multi_touch","tracks":[$items]}""")
    private val curve = """{"curve":true,"points":[{"x":30,"y":400,"at_ms":100},{"x":250,"y":100,"at_ms":250},{"x":250,"y":100,"at_ms":450},{"x":700,"y":720,"at_ms":750}]}"""

    @Test fun legacyTracksInterpolateAndClampOutsideTheInterval() {
        val old = MultiTouchTrack(30,60,530,660,100,500)
        assertEquals(2,old.timedPoints().size)
        assertEquals(30f to 60f,old.sampleAt(-1))
        assertEquals(280f to 360f,old.sampleAt(300))
        assertEquals(530f to 660f,old.sampleAt(1000))
        val explicit = old.copy(points=listOf(MultiTouchPoint(300,100,300)))
        assertEquals(3,explicit.timedPoints().size)
        assertEquals(165f to 80f,explicit.sampleAt(200))
    }

    @Test fun smoothWaypointsPreserveHoldTimesAndDoNotOvershoot() {
        val t = SolGesturePaths.decode(tracks(curve),1080,2400)!!.single()
        assertTrue(t.points.size in 5..97)
        assertEquals(100L,t.startMs)
        assertEquals(750L,t.endMs)
        assertTrue(t.points.zipWithNext().all { (a,b) -> b.atMs>a.atMs })
        assertTrue(t.points.all { it.x in 30..700 && it.y in 100..720 })
        for (i in 250L..450L) assertEquals(250f to 100f,t.sampleAt(i))
        assertNotEquals(140f to 250f,t.sampleAt(175))
        assertEquals(700f to 720f,t.sampleAt(750))
    }

    @Test fun rotationWithZoomStaysCircularInPhysicalSpace() {
        for ((w,h) in listOf(1080 to 2400,2400 to 1080,1800 to 1800)) {
            val raw=args("""{"kind":"pinch_rotate","angle_deg":90,"scale":2,"radius":120,"duration_ms":500}""")
            val pair=SolGesturePaths.decode(raw,w,h)!!
            assertEquals(2,pair.size)
            assertTrue(pair[1].y2>pair[1].y1)
            for (i in 0L..500L step 10) {
                val (x,y)=pair[1].sampleAt(i)
                val (a,b)=pair[0].sampleAt(i)
                assertEquals(1000f,x+a,.01f)
                assertEquals(1000f,y+b,.01f)
                val distance=hypot((x-500.0)*w,(y-500.0)*h)/min(w,h)
                assertEquals(120.0*(1+i/500.0),distance,1.8)
            }
        }
    }

    @Test fun malformedFingersCauseNoPartialGesture() {
        for (bad in listOf("""{"x":1}""","""{"x":5,"y":6,"end_ms":20}""",
            """{"x":-1,"y":200}""","""{"points":[{"x":100,"y":80},{"x":55,"y":40,"at_ms":80}]}""",
            curve.replace("450","240"),curve.replace("750","5500"),"null","{}")) {
            assertNull(bad,SolGesturePaths.decode(tracks("$curve,$bad"),1080,2400))
        }
        assertNull(SolGesturePaths.decode(tracks(List(6){curve}.joinToString()),1080,2400))
        assertNull(SolGesturePaths.decode(args("""{"kind":"rotate","x1":2,"angle_deg":120,"radius":120}"""),1080,2400))
    }

    @Test fun oneDriverCallReceivesAllFiveFingersWithTheSameClock() = runBlocking {
        val received=mutableListOf<List<MultiTouchTrack>>()
        val os=object:OsDriverPort {
            override fun isConnected()=true
            override fun currentForegroundPackage()="sample"
            override fun readUiGraphSummary()=""
            override suspend fun tap(xNorm:Int,yNorm:Int)=error("unexpected")
            override suspend fun swipe(x1:Int,y1:Int,x2:Int,y2:Int,durationMs:Long)=error("unexpected")
            override suspend fun openApp(query:String)=error("unexpected")
            override suspend fun globalAction(action:String)=error("unexpected")
            override suspend fun multiTouch(tracks:List<MultiTouchTrack>):String {received+=tracks;return "ok"}
        }
        val scoped=SolScopedOsDriver(os)
        val others=(1..4).joinToString { """{"x1":${100*it},"y1":250,"start_ms":${it*50},"end_ms":600}""" }
        assertEquals("ok",SolGesturePaths.dispatch(tracks("$curve,$others"),1080,2400,scoped))
        assertEquals(5,received.single().size)
        assertEquals(listOf(100L,50L,100L,150L,200L),received.single().map {it.startMs})
        assertNull(SolGesturePaths.dispatch(tracks("$curve,$others,{}"),1080,2400,scoped))
        assertEquals(1,received.size)
    }
}
