/*
 * Copyright (c) 2026 张重阳 (Chongyang Zhang) — Sol Next Project
 * Licensed under the Apache License, Version 2.0.
 */
package ai.sol.next.os

import ai.sol.next.core.graph.MultiTouchTrack
import kotlin.math.abs
import kotlin.math.hypot

/**
 * Android follows each stroke at constant *pixel* arc speed. A single Path preserves shape but
 * loses holds and variable speed. Cut the entire gesture at shared time boundaries only when a
 * waypoint would drift by more than a frame. Every finger uses the same time origin.
 */
internal object AccessibilityTouchPlan {
    private const val MAX_PHASES = 24
    private const val TOLERANCE_MS = 8.0
    data class Pixel(val x:Float, val y:Float)
    data class Stroke(
        val finger:Int, val start:Long, val end:Long,
        val path:List<Pixel>, val fromPrevious:Boolean, val continues:Boolean,
    )
    data class Phase(val start:Long, val end:Long, val strokes:List<Stroke>) {
        /** A late callback can consume part of the next interval. Preserve positive durations,
         * common end times for continuing fingers and at least 2/3 of a moving interval. */
        fun correction(elapsed:Long):Long {
            val lag=(elapsed-start).coerceAtLeast(0L)
            return minOf(lag,(end-start)/3,strokes.minOf { (it.end-start)/3 })
        }
    }
    data class Plan(val phases:List<Phase>,val maxSkewMs:Double)
    private data class Point(val time:Long,val pixel:Pixel)

    fun build(tracks:List<MultiTouchTrack>,width:Int,height:Int):Plan {
        require(tracks.size in 1..5 && width>=2 && height>=2)
        val input=tracks.map { track->
            require(track.startMs>=0 && track.endMs<=4500 && track.startMs<track.endMs)
            require(track.points.size<=97)
            val frozen=track.copy(points=track.points.toList())
            val points=frozen.timedPoints()
            require(points.size in 2..97)
            require(points.all {it.x in 0..999 && it.y in 0..999})
            require(points.zipWithNext().all {(a,b)->a.atMs<b.atMs})
            // Both implicit and explicit endpoints are valid. Never silently discard bad timestamps.
            require(frozen.points.isEmpty() || frozen.points==points ||
                frozen.points==points.subList(1,points.lastIndex))
            frozen.copy(points=points)
        }
        fun pixel(x:Float,y:Float)=Pixel(x*(width-1)/999f,y*(height-1)/999f)
        fun sample(t:MultiTouchTrack,time:Long):Point {
            val (x,y)=t.sampleAt(time)
            return Point(time,pixel(x,y))
        }
        fun section(track:MultiTouchTrack,from:Long,to:Long):List<Point> = buildList {
            add(sample(track,from))
            for(point in track.points)if(point.atMs>from && point.atMs<to)
                add(Point(point.atMs,pixel(point.x.toFloat(),point.y.toFloat())))
            add(sample(track,to))
        }
        val cuts=sortedSetOf(0L,input.maxOf {it.endMs})
        val order=input.indices.sortedBy {input[it].startMs}
        while(true) {
            var worst=0.0
            var split=0L
            val phases=cuts.zipWithNext().map { (low,high)->
                val strokes=order.mapNotNull { index->
                    val track=input[index]
                    val from=maxOf(low,track.startMs)
                    val to=minOf(high,track.endMs)
                    if(to<=from)return@mapNotNull null
                    val section=section(track,from,to)
                    if(section.size>2) {
                        val lengths=DoubleArray(section.size)
                        for(i in 1 until section.size) {
                            val p=section[i-1].pixel
                            val q=section[i].pixel
                            lengths[i]=lengths[i-1]+hypot((q.x-p.x).toDouble(),(q.y-p.y).toDouble())
                        }
                        val distance=lengths.last()
                        if(distance>0.0)for(i in 1 until section.lastIndex) {
                            val expected=section[i].time
                            val drift=abs(from+(to-from)*lengths[i]/distance-expected)
                            if(drift>worst){worst=drift;split=expected}
                        }
                    }
                    Stroke(index,from,to,section.map {it.pixel},from>track.startMs,to<track.endMs)
                }
                Phase(low,high,strokes)
            }
            if(worst<=TOLERANCE_MS || phases.size>=MAX_PHASES) {
                check(phases.all {it.strokes.isNotEmpty()})
                return Plan(phases,worst)
            }
            check(cuts.add(split))
        }
    }
}
