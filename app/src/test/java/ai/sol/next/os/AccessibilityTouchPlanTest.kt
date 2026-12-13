package ai.sol.next.os

import ai.sol.next.core.graph.MultiTouchTrack
import ai.sol.next.core.graph.MultiTouchPoint
import org.junit.Assert.*
import org.junit.Test

class AccessibilityTouchPlanTest {
    @Test fun fiveStaggeredFingersUseOneNativeDispatch() {
        val tracks=List(5){MultiTouchTrack(0,it,999,it,it*30L,4500L-it*30)}
        val phase=AccessibilityTouchPlan.build(tracks,1080,2400).phases.single()
        assertEquals(tracks.map{it.startMs},phase.strokes.map{it.start})
        assertEquals(tracks.map{it.endMs},phase.strokes.map{it.end})
        assertEquals(1079f,phase.strokes.first().path.last().x,0f)
        assertTrue(phase.strokes.none {it.fromPrevious || it.continues})
    }
    @Test fun holdsAndCurvesKeepEveryOtherPointerContinuous() {
        val a=MultiTouchTrack(100,100,500,500,0,600,listOf(MultiTouchPoint(100,100,200),MultiTouchPoint(500,100,400)))
        val b=MultiTouchTrack(900,900,500,500,100,550)
        val plan=AccessibilityTouchPlan.build(listOf(a,b),1000,1000)
        assertEquals(200L,plan.phases.first().end)
        assertEquals(2,plan.phases.first().strokes.size)
        for((prev,next) in plan.phases.zipWithNext())for(part in prev.strokes.filter {it.continues}) {
            val continued=next.strokes.single {it.finger==part.finger}
            assertTrue(continued.fromPrevious)
            assertEquals(part.path.last(),continued.path.first())
            assertEquals(part.end,continued.start)
        }
        assertFalse(plan.phases.last().strokes.any {it.continues})
    }
    @Test fun twoFingerRotationAndScaleKeepsWaypoints() {
        val tracks=listOf(-1,1).map {sign->MultiTouchTrack(500+100*sign,500,500,500+200*sign,0,600,
            listOf(MultiTouchPoint(500+110*sign,500+110*sign,300)))}
        val phases=AccessibilityTouchPlan.build(tracks,1000,1000).phases
        for(i in 0..1) {
            val points=phases.flatMap {it.strokes.single {s->s.finger==i}.path}
            assertTrue(points.any {it.x==tracks[i].points.single().x.toFloat() && it.y==tracks[i].points.single().y.toFloat()})
        }
    }
    @Test fun rejectsInvalidInputWithoutTruncating() {
        val a=MultiTouchTrack(100,100,900,900)
        for(bad in listOf(List(6){a},listOf(a.copy(x1=-1)),listOf(a.copy(endMs=4501)),listOf(a.copy(startMs=350)),
            listOf(a.copy(points=listOf(MultiTouchPoint(200,200,90),MultiTouchPoint(300,300,40))))))
            assertThrows(IllegalArgumentException::class.java){AccessibilityTouchPlan.build(bad,1080,1920)}
    }
}
