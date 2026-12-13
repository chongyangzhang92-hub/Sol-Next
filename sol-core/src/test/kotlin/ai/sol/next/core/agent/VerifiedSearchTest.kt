package ai.sol.next.core.agent

import ai.sol.next.core.graph.OsDriverPort
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test

class VerifiedSearchTest {
    private val field=UiElement(2,"input","搜索",hint="搜索商品",resourceId="search_input",
        bounds=UiBounds(40,80,860,145),clickable=true,editable=true)
    private val other=field.copy(id=1,hint="请输入地址",label="输入地址",resourceId="address")
    private val focus=field.copy(focused=true)
    private val typed=focus.copy(label="耳机",value="耳机")
    private val item=UiElement(8,"button","耳机 蓝色 199 元",bounds=UiBounds(40,320,680,465),clickable=true)
    private fun frame(vararg elements:UiElement)=UiSnapshot(1,7,pkg="app.shop",activity="Shop",elements=elements.toList(),
        focusedInput=elements.singleOrNull { it.focused }?.let {FocusedInputSnapshot(it.id,it.value,it.hint)})
    private class Port(val snapshots:List<UiSnapshot>):OsDriverPort {
        val clicks=mutableListOf<Int?>()
        var writes=0;var enters=0;var reads=0
        override fun isConnected()=true
        override fun currentForegroundPackage()="app.shop"
        override fun readUiGraphSummary()=""
        override suspend fun tap(xNorm:Int,yNorm:Int):String=error("no coordinate fallback")
        override suspend fun swipe(x1:Int,y1:Int,x2:Int,y2:Int,durationMs:Long)=""
        override suspend fun openApp(query:String)=""
        override suspend fun globalAction(action:String):String=error("no blind submit")
        override suspend fun awaitForegroundChange(timeoutMs:Long) {}
        override suspend fun captureGroundedSnapshot(includeAnnotatedImage:Boolean,encodeImage:Boolean):UiSnapshot =
            snapshots[(reads++).coerceAtMost(snapshots.lastIndex)]
        override suspend fun groundedClick(id:Int?,text:String?,xNorm:Int?,yNorm:Int?,longPress:Boolean,longPressDurationMs:Long):GroundedActionResult {
            clicks+=id;return GroundedActionResult(true,"dispatched")
        }
        override suspend fun groundedType(id:Int?,target:String?,text:String,clear:Boolean,submit:Boolean):GroundedActionResult {
            assertFalse(submit);assertEquals(2,id);writes++
            return GroundedActionResult(true,"typed",verifiedReadback=text)
        }
        suspend fun run(initial:UiSnapshot,gate:()->Boolean={true})=
            VerifiedSearch.run(initial,"耳机",this,{gate()},{enters++;true})
    }
    @Test fun onlyExplicitSearchFieldIsUsedAndResultsAreReadOnce()=runBlocking {
        val port=Port(listOf(frame(other,focus),frame(other,typed),frame(item)))
        val result=port.run(frame(other,field))
        assertEquals(item.label,result.evidence)
        assertEquals(listOf(2),port.clicks);assertEquals(1,port.writes);assertEquals(1,port.enters)
    }
    @Test fun rejectsAmbiguousEditorsPasswordsAndMessageFields()=runBlocking {
        for(snapshot in listOf(frame(field,field.copy(id=3)),frame(other),
            frame(field.copy(resourceId="pwd",hint="搜索密码")),frame(field.copy(resourceId="chat_message")),
            frame(focus).copy(focusedInput=FocusedInputSnapshot(2,"","搜索",true)))) {
            val port=Port(listOf(snapshot))
            assertNull(port.run(snapshot).evidence)
            assertTrue(port.clicks.isEmpty());assertEquals(0,port.writes);assertEquals(0,port.enters)
        }
    }
    @Test fun foreignFocusOrTakeoverAfterClickStopsBeforeTyping()=runBlocking {
        for(after in listOf(frame(other.copy(focused=true)),frame(focus).copy(displayId=8),frame(focus).copy(pkg="other.app"))) {
            val port=Port(listOf(after))
            assertNull(port.run(frame(field)).evidence)
            assertEquals(0,port.writes);assertEquals(0,port.enters);assertEquals(listOf(2),port.clicks)
        }
    }
    @Test fun aSteerDuringWriteOrMismatchedReadbackPreventsSubmit()=runBlocking {
        val port=Port(listOf(frame(typed)))
        assertNull(port.run(frame(focus)){port.writes==0}.evidence)
        assertEquals(0,port.enters)
        val mismatch=Port(listOf(frame(typed.copy(value="耳机旧词"))))
        assertNull(mismatch.run(frame(focus)).evidence)
        assertEquals(0,mismatch.enters)
    }
    @Test fun unchangedContentAndKeywordEchoAreNotResults()=runBlocking {
        val port=Port(listOf(frame(typed,item),frame(typed,item,item.copy(id=9,label="耳机"))))
        assertNull(port.run(frame(focus,item)).evidence)
        assertEquals(1,port.enters);assertEquals(1,port.writes)
    }
}
