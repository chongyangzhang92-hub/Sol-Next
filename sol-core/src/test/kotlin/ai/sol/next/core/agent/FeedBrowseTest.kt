package ai.sol.next.core.agent

import ai.sol.next.core.graph.OsDriverPort
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test

class FeedBrowseTest {
    private val pkg="com.ss.android.ugc.aweme"
    private fun frame(caption:String="第一段内容",epoch:Long=1,display:Int=7)=UiSnapshot(epoch,display,pkg=pkg,
        frameDHash=epoch.toString(),elements=listOf(
            UiElement(1,"text","@旅行作者",resourceId="author",bounds=UiBounds(20,630,420,680)),
            UiElement(2,"text",caption,resourceId="video_desc",bounds=UiBounds(20,690,780,800)),
            UiElement(3,"text",epoch.toString(),resourceId="like_count",bounds=UiBounds(900,450,990,500))))
    private inner class Port(val frames:List<UiSnapshot>):OsDriverPort {
        var reads=0;var scrolls=0;var visualReads=0
        override fun isConnected()=true
        override fun currentForegroundPackage()=pkg
        override fun readUiGraphSummary()=""
        override suspend fun tap(xNorm:Int,yNorm:Int)=""
        override suspend fun swipe(x1:Int,y1:Int,x2:Int,y2:Int,durationMs:Long)=""
        override suspend fun openApp(query:String)=""
        override suspend fun globalAction(action:String)=""
        override suspend fun captureGroundedSnapshot(includeAnnotatedImage:Boolean,encodeImage:Boolean):UiSnapshot {
            if(includeAnnotatedImage)visualReads++
            return frames[(reads++).coerceAtMost(frames.lastIndex)]
        }
        override suspend fun groundedScroll(direction:String,id:Int?,findText:String?,maxPages:Int):GroundedActionResult {
            scrolls++
            return GroundedActionResult(true,"ack")
        }
    }
    @Test fun exactParserPreservesExtraInstructionsAndDeclaresDefault() {
        assertEquals(3,FeedBrowse.parse("刷抖音")!!.count)
        assertTrue(FeedBrowse.parse("刷抖音")!!.defaultCount)
        assertEquals(12,FeedBrowse.parse("在快手浏览十二条视频")!!.count)
        assertEquals(3,FeedBrowse.parse("刷三条抖音视频")!!.count)
        assertEquals(1,FeedBrowse.parse("抖音下一条")!!.count)
        for(input in listOf("刷抖音10分钟","刷抖音并点赞","刷抖音关注作者","刷抖音搜索旅行",
            "刷抖音评论不错","刷抖音只看旅游","刷抖音然后打赏","刷抖音直到看到猫"))
            assertNull(input,FeedBrowse.parse(input))
    }

    @Test fun realCaptionChangeCompletesWithoutVisualFallbackOrExtraActions()=runTest {
        val p=Port(listOf(frame(),frame("第二段不同内容",2),frame("第三段视频内容",3)))
        val progress=mutableListOf<String>()
        val result=FeedBrowse.run(FeedBrowse.Request("抖音",2),p,pkg,7,{true},progress::add)
        assertTrue(result.verified)
        assertEquals(2,result.completed)
        assertEquals(2,p.scrolls)
        assertEquals(0,p.visualReads)
        assertEquals(2,progress.size)
    }

    @Test fun naturalFramesCountersAndClockChangesCannotVerifyAnotherVideo()=runTest {
        val p=Port(listOf(frame("今天旅行 12:01",1),frame("今天旅行 12:02",2),frame("今天旅行 12:03",3)))
        val result=FeedBrowse.run(FeedBrowse.Request("抖音",1),p,pkg,7,{true},{})
        assertFalse(result.verified)
        assertEquals(0,result.completed)
        assertEquals(1,p.scrolls)
    }

    @Test fun switchingDisplayOrOpeningDialogStopsFurtherGestures()=runTest {
        val dialog=frame("新页面内容",2).copy(elements=frame().elements+UiElement(4,"dialog","请登录",bounds=UiBounds(100,200,900,800)))
        for(other in listOf(frame("新页面内容",2,8),dialog)) {
            val p=Port(listOf(frame(),other))
            val result=FeedBrowse.run(FeedBrowse.Request("抖音",3),p,pkg,7,{true},{})
            assertFalse(result.verified)
            assertEquals(1,p.scrolls)
            assertEquals(0,result.completed)
        }
    }

    @Test fun unknownAppAndUserPauseCannotDispatch()=runTest {
        val p=Port(listOf(frame()))
        assertFalse(FeedBrowse.run(FeedBrowse.Request("",1),p,"com.android.settings",7,{true},{}).verified)
        assertFalse(FeedBrowse.run(FeedBrowse.Request("抖音",1),p,pkg,7,{false},{}).verified)
        assertEquals(0,p.scrolls)
    }

    @Test fun subtitleAndChromeChangesDoNotSupplyItemIdentity() {
        val base=frame().copy(elements=listOf(
            UiElement(1,"text","@作者",resourceId="author",bounds=UiBounds(20,630,420,680)),
            UiElement(2,"text","视频字幕正在发生变化",resourceId="subtitle_caption",bounds=UiBounds(20,690,780,800))))
        assertTrue(FeedBrowse.identity(base).isEmpty())
    }
}
