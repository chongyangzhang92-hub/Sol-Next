package ai.sol.next.core.agent

import ai.sol.next.core.graph.OsDriverPort
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeoutOrNull

/** Bounded, read-only feed navigation. No simulated dwell or coordinate randomization. */
object FeedBrowse {
    data class Request(val app:String,val count:Int,val defaultCount:Boolean=false)
    private val apps="抖音极速版|快手极速版|抖音|快手|TikTok|tiktok"
    private val number="[0-9一二两三四五六七八九十百]+"
    private val plain=Regex("^(?:请帮我|帮我|请)?(?:快速|直接)?(?:刷|浏览|看看|看)($apps)(?:短视频|视频)?$",RegexOption.IGNORE_CASE)
    private val counted=Regex("^(?:请帮我|帮我|请)?(?:快速|连续|直接)?(?:在|用)?($apps)(?:里|上)?(?:刷|浏览|看看|看)($number)(?:条|个)(?:短视频|视频)?$",RegexOption.IGNORE_CASE)
    private val postfix=Regex("^(?:请帮我|帮我|请)?(?:快速|连续|直接)?(?:刷|浏览|看)($apps)($number)(?:条|个)(?:短视频|视频)?$",RegexOption.IGNORE_CASE)
    private val prefixCount=Regex("^(?:请帮我|帮我|请)?(?:刷|浏览|看)($number)(?:条|个)($apps)(?:短视频|视频)?$",RegexOption.IGNORE_CASE)
    private val next=Regex("^(?:请帮我|帮我|请)?(?:在|用)?($apps)?(?:里|上)?(?:切换到|切到|切换|看)?下一条(?:视频)?$",RegexOption.IGNORE_CASE)
    private val supported=setOf("com.ss.android.ugc.aweme","com.ss.android.ugc.aweme.lite",
        "com.smile.gifmaker","com.kuaishou.nebula","com.zhiliaoapp.musically","com.ss.android.ugc.trill")
    fun parse(text:String):Request? {
        val s=text.trim().replace(Regex("\\s+"),"").trimEnd('。','！','!')
        plain.matchEntire(s)?.let { return Request(it.groupValues[1],3,true) }
        next.matchEntire(s)?.let { return Request(it.groupValues[1],1) }
        for(r in listOf(counted,postfix)) r.matchEntire(s)?.let {
            return count(it.groupValues[2])?.let { n->Request(it.groupValues[1],n) }
        }
        prefixCount.matchEntire(s)?.let { return count(it.groupValues[1])?.let { n->Request(it.groupValues[2],n) } }
        return null
    }
    private fun count(raw:String):Int? {
        raw.toIntOrNull()?.let { return it.takeIf { n->n in 1..10000 } }
        val digits=mapOf('一' to 1,'二' to 2,'两' to 2,'三' to 3,'四' to 4,'五' to 5,'六' to 6,'七' to 7,'八' to 8,'九' to 9)
        if(raw.length==1) return digits[raw[0]] ?: when(raw) { "十"->10; "百"->100;else->null }
        var value=0;var pending=0
        for(c in raw) when {
            c in digits -> { if(pending!=0)return null;pending=digits.getValue(c) }
            c=='十' -> { value+=(if(pending==0)1 else pending)*10;pending=0 }
            c=='百' -> { if(pending==0 || value>0)return null;value=pending*100;pending=0 }
            else -> return null
        }
        return (value+pending).takeIf { it in 1..999 }
    }
    private val authorId=Regex("author|nickname|user_name|username|creator|account_name",RegexOption.IGNORE_CASE)
    private val captionId=Regex("desc|caption|video_title|content_desc|video_content",RegexOption.IGNORE_CASE)
    private val changingId=Regex("subtitle|lyric|transcript|clock|progress|like_count|comment_count|play_count|time_text",RegexOption.IGNORE_CASE)
    private val clockText=Regex("""(?<![0-9])(?:[0-2]?[0-9])[:：][0-5][0-9](?:[:：][0-5][0-9])?(?![0-9])""")
    private val chrome=Regex("^(?:首页|朋友|推荐|同城|关注|精选|我|消息|直播|搜索|分享|转发|收藏|评论|点赞|不感兴趣|播放|暂停|加载中|正在加载|loading|home|following|for you|search|share|comment|like)$",RegexOption.IGNORE_CASE)
    private val counter=Regex("^(?:[0-9.,]+[万亿wkmb]?|[0-9:：/]+|.*(?:点赞|评论|粉丝|播放|人在线|分钟前|小时前|秒前|秒后|刚刚).*)$",RegexOption.IGNORE_CASE)
    private val blocker=Regex("登录后|请登录|验证码|滑块验证|网络异常|加载失败|青少年模式|隐私政策|允许访问|更新应用|立即更新|sign in|captcha",RegexOption.IGNORE_CASE)
    internal fun identity(s:UiSnapshot):Set<String> {
        fun clean(value:String)=clockText.replace(value,"").trim().replace(Regex("\\s+")," ")
        val nodes=s.elements.filter { it.enabled && !it.editable && it.bounds.isValid && !changingId.containsMatchIn(it.resourceId) }
        val authors=nodes.filter { authorId.containsMatchIn(it.resourceId) || it.label.trim().startsWith("@") }
            .map { "a:"+clean(it.label) }.filter { it.length>3 }.toSet()
        val captions=nodes.filter { captionId.containsMatchIn(it.resourceId) }.map { clean(it.label) }
            .filter { it.length>=4 && !counter.matches(it) && !chrome.matches(it) }.map { "c:$it" }.toSet()
        if(authors.isNotEmpty() && captions.isNotEmpty()) return authors+captions
        // OCR has no resource IDs. Require an author marker and a stable lower-page caption.
        if(authors.isEmpty()) return emptySet()
        val authorBottom=nodes.filter { it.label.trim().startsWith("@") }.minOfOrNull { it.bounds.bottom } ?: return emptySet()
        val lower=nodes.filter { it.bounds.centerY in maxOf(650,authorBottom-20)..875 && it.bounds.centerX<820 }
            .map { clean(it.label) }.filter { it.length>=6 && !it.startsWith("@") && !counter.matches(it) &&
                !chrome.matches(it) && !blocker.containsMatchIn(it) }
        return if(lower.isEmpty()) emptySet() else authors+lower.map { "c:$it" }
    }
    private fun blocked(s:UiSnapshot)=s.elements.any { it.editable && it.focused || it.role.contains("dialog",true) ||
        it.className.contains("dialog",true) || blocker.containsMatchIn(it.label) }

    suspend fun run(request:Request,driver:OsDriverPort,pkg:String,display:Int?,
                    gate:suspend ()->Boolean,onProgress:(String)->Unit):LocalScreenAgent.Outcome {
        var completed=0
        var pinned=display
        val defaultNote=if(request.defaultCount) "未指定数量，默认切换并核验 3 条。\n" else ""
        fun finish(ok:Boolean,message:String)=LocalScreenAgent.Outcome(ok,defaultNote+message,completed)
        if(pkg !in supported || request.count !in 1..10000 || !driver.isConnected())
            return finish(false,"当前应用不支持本地短视频浏览。")
        suspend fun capture(visual:Boolean):UiSnapshot? {
            currentCoroutineContext().ensureActive()
            if(!gate() || driver.currentForegroundPackage()!=pkg) return null
            val s=driver.captureGroundedSnapshot(visual,false) ?: return null
            if(s.pkg!=pkg || pinned!=null && s.displayId!=pinned || driver.currentForegroundPackage()!=pkg || !gate()) return null
            pinned=s.displayId
            return s
        }
        suspend fun observe():UiSnapshot? {
            val native=capture(false) ?: return null
            if(blocked(native)) return native
            return if(identity(native).isNotEmpty()) native else capture(true) ?: native
        }
        var frame=observe() ?: return finish(false,"页面失焦或任务已暂停，未执行滑动。")
        if(blocked(frame)) return finish(false,"当前出现弹窗或输入界面，需要先处理后继续浏览。")
        var key=identity(frame)
        if(key.isEmpty()) return finish(false,"未找到当前视频的作者与内容标识，尚不能可靠核验切换。")
        val seen=mutableSetOf(key)
        repeat(request.count) {
            currentCoroutineContext().ensureActive()
            if(!gate() || driver.currentForegroundPackage()!=pkg) return finish(false,"任务已暂停或页面变化。")
            val result=driver.groundedScroll("down",null,null,1)
            if(!result.ok || result.scrollState=="AT_EDGE") return finish(false,"本次滚动未完成，已核验 $completed 条。")
            val fresh=withTimeoutOrNull(2000L) {
                var match:UiSnapshot?=null
                while(match==null) {
                    val candidate=observe() ?: break
                    if(blocked(candidate)) break
                    val identity=identity(candidate)
                    val newCaption=identity.filter { it.startsWith("c:") }.toSet()
                    val oldCaption=key.filter { it.startsWith("c:") }.toSet()
                    if(identity.isNotEmpty() && identity !in seen && newCaption!=oldCaption) match=candidate
                    else driver.awaitForegroundChange(40L)
                }
                match
            } ?: return finish(false,"没有读到可核验的新视频内容，停止追加滑动。已核验 $completed 条。")
            if(!gate()) return finish(false,"任务已切换，当前结果待核验。")
            frame=fresh
            key=identity(frame);seen+=key
            completed++
            onProgress("已切换并核验 $completed/${request.count} 条")
        }
        return finish(true,"已切换并核验 $completed 条短视频内容。")
    }
}
