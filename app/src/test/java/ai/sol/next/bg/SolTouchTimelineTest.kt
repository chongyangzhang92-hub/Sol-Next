package ai.sol.next.bg

import ai.sol.next.bg.SolTouchTimeline.Event
import ai.sol.next.bg.SolTouchTimeline.Kind
import ai.sol.next.bg.SolTouchTimeline.Path
import ai.sol.next.bg.SolTouchTimeline.Plan
import ai.sol.next.bg.SolTouchTimeline.Point
import org.junit.Assert.*
import org.junit.Test

class SolTouchTimelineTest {
    private val bent = Path(listOf(Point(0f, 10f, 3),Point(102.5f, 16.25f, 19),Point(4f,0f,37)))
    private fun path(a:Long,b:Long) = Path(listOf(Point(5f,1f,a),Point(90f,12f,b)))

    @Test fun subpixelPacketAndLegacyAbi() {
        val plan = Plan(3, listOf(bent, path(0,45)))
        val packet = SolTouchTimeline.encode(plan)!!
        assertEquals(plan,SolTouchTimeline.decode(packet))
        assertNull(SolTouchTimeline.decode(packet.copyOf(packet.size-1)))
        assertNull(SolTouchTimeline.decode(packet + 0))
        assertEquals(5,SolTouchTimeline.decode(IntArray(30))!!.paths.size)
        assertNull(SolTouchTimeline.decode(IntArray(36)))
        assertNull(SolTouchTimeline.encode(Plan(0,List(6){bent})))
        assertNull(SolTouchTimeline.encode(Plan(0,listOf(path(3,3)))))
    }

    @Test fun staggeredFivePointersRetainKnotsAndReleasePositionsEvenWhenLate() {
        var now = 850L
        val records = mutableListOf<Event>()
        val plan = Plan(1, listOf(bent,path(4,37),path(5,22),path(6,25),path(7,33)))
        assertTrue(SolTouchTimeline.play(plan,{now},{now+=it},{true}) { event ->
            records += event
            if (event.at == 7L) now+=20
            true
        })
        assertEquals(5,records.maxOf { it.fingers.size })
        assertEquals(listOf(3L,4L,5L,6L,7L),records.filter { it.kind==Kind.DOWN }.map { it.at })
        assertEquals(102.5f,records.first { it.at==19L }.fingers.first().point.x)
        assertEquals(5,records.count { it.kind==Kind.UP })
        assertEquals(Point(4f,0f,37),records.last().fingers.single().point)
        assertEquals(887L,now)
        assertTrue(records.zipWithNext().all { (a,b) -> b.at>=a.at })
    }

    @Test fun failedDispatchOrLostDisplayCancelsOnlyTheHeldPointers() {
        for (cause in listOf("screen","failedUp","failedMove")) {
            val records=mutableListOf<Event>()
            var now=0L
            val ok=SolTouchTimeline.play(Plan(0,listOf(bent)),{now},{now+=it},{cause!="screen" || now<11}) {
                records+=it
                !(cause=="failedUp" && it.kind==Kind.UP || cause=="failedMove" && it.kind==Kind.MOVE)
            }
            assertFalse(ok)
            assertEquals(Kind.CANCEL,records.last().kind)
            assertEquals(1,records.count { it.kind==Kind.CANCEL })
        }
    }

    @Test fun simultaneousEndAndStartAreOrderedAndHoldsHaveNoSyntheticJitter() {
        var now=0L
        val still=Path(listOf(Point(9f,10f,0),Point(9f,10f,15)))
        val events=mutableListOf<Event>()
        assertTrue(SolTouchTimeline.play(Plan(0,listOf(still,path(15,18))),{now},{now+=it},{true}){events+=it;true})
        assertEquals(listOf(Kind.DOWN,Kind.UP,Kind.DOWN,Kind.UP),events.map{it.kind})
        assertEquals(listOf(0L,15L,15L,18L),events.map{it.at})
    }
}
