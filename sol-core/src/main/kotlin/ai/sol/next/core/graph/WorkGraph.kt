package ai.sol.next.core.graph

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first

/**
 * One writer per app/display. Inputs are edges, not a global barrier. A waiting question
 * only parks its own node. Other ready nodes may run even on the same worker.
 */
class WorkGraph<T:Any>(val nodes: List<Node>) {
    data class Node(val id:String, val lane:String, val requires:Set<String> = emptySet())
    enum class State { READY, RUNNING, WAITING_INPUT, DONE, BLOCKED }
    data class Row<T>(val state:State, val result:T?=null, val reason:String="",val answer:String="")
    private val table=nodes.associate { it.id to Row<T>(State.READY) }.toMutableMap()
    private val revision=MutableStateFlow(0L)
    init {
        require(nodes.size==table.size && nodes.all { it.id.isNotBlank() && it.lane.isNotBlank() })
        val order=nodes.mapIndexed { i,v -> v.id to i }.toMap()
        require(nodes.withIndex().all { (i,n)-> n.requires.all { (order[it] ?: Int.MAX_VALUE)<i } })
    }
    @Synchronized fun snapshot():Map<String,Row<T>> = table.toMap()
    @Synchronized fun row(id:String)=table.getValue(id)
    private fun update(id:String,r:Row<T>) {
        table[id]=r
        // Nodes are topologically ordered. A failure can invalidate a whole branch in one pass.
        if (r.state==State.BLOCKED) for(n in nodes) {
            if (row(n.id).state!=State.READY) continue
            val cause=n.requires.firstOrNull { row(it).state==State.BLOCKED } ?: continue
            table[n.id]=Row(State.BLOCKED,reason="依赖项 $cause 尚未核验")
        }
        revision.value++
    }
    @Synchronized private fun claim(lane:String):Node? {
        if(nodes.any { it.lane==lane && row(it.id).state==State.RUNNING }) return null
        val n=nodes.firstOrNull { it.lane==lane && row(it.id).state==State.READY &&
            it.requires.all { parent -> row(parent).state==State.DONE } } ?: return null
        update(n.id,row(n.id).copy(state=State.RUNNING))
        return n
    }
    suspend fun take(lane:String):Node? {
        while(true) {
            val seen=revision.value
            claim(lane)?.let { return it }
            if(nodes.none { it.lane==lane && row(it.id).state in setOf(State.READY,State.WAITING_INPUT,State.RUNNING) }) return null
            revision.first { it!=seen }
        }
    }
    @Synchronized fun finish(id:String,result:T) {
        check(row(id).state==State.RUNNING)
        update(id,Row(State.DONE,result))
    }
    @Synchronized fun park(id:String,question:String) {
        check(row(id).state==State.RUNNING)
        update(id,Row(State.WAITING_INPUT,reason=question))
    }
    @Synchronized fun answer(id:String,text:String):Boolean {
        if(row(id).state!=State.WAITING_INPUT || text.isBlank()) return false
        update(id,Row(State.READY,answer=text.trim().take(240)))
        return true
    }
    @Synchronized fun block(id:String,reason:String) {
        if(row(id).state !in setOf(State.DONE,State.BLOCKED)) update(id,Row(State.BLOCKED,reason=reason.take(128)))
    }
    @Synchronized fun closeLane(lane:String,reason:String) {
        nodes.filter { it.lane==lane }.forEach { block(it.id,reason) }
    }
}
