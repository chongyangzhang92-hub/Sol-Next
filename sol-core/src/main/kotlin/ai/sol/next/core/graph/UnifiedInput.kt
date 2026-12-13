package ai.sol.next.core.graph

/** Decide what owns one submitted message. A mode selection is never carried over from an earlier turn. */
object UnifiedInput {
    enum class Route { CHAT, TASK, STEER, ADD }
    private val status=Regex("""^(?:现在|目前|请问|说下|看看|当前任务|任务)?(?:进度|进度如何|到哪了|做到哪了|办到哪了|还差什么|还有几步|完成了[吗没]|做完了吗|执行到哪一步了|汇报目前进展|进展如何|какой прогресс|what(?:'s| is) the progress|how(?:'s| is) it going|progress|task status|статус(?: задачи)?|как продвигается|что осталось)[?？!！。.]*$""",RegexOption.IGNORE_CASE)
    private val extra=Regex("""^(?:另(?:外|开|起)|同时(?:再|帮)|再帮我|追加任务|新任务|并行(?:再|帮)|also\b|in parallel\b|another task\b|отдельно\b|ещё одна задача|параллельно\b)""",RegexOption.IGNORE_CASE)
    private val amend=Regex("""^(?:等等|不对|换成|重来|继续|停止|暂停|取消|接管|交还|切回|别|改[到成为一下]|不要|只要|加上|补充|预算|限制|剩下|改用|优先|就选|第[一二三四五六七八九十0-9]|只看|选|use .+ instead|change (?:it|the|my)|switch to|pause|resume|stop|cancel|instead|пауза|отмени|замени|продолжи|только )""",RegexOption.IGNORE_CASE)
    private val explain=Regex("""^(?:请问|请)?(?:如何|怎么|怎样|为什么|能否介绍|什么是|解释|举例|讨论|假设|如果|你能不能解释|教我|翻译|帮我翻译|写一段|帮我写一段|有哪些|how (?:do|can|to|would)|why |what |explain |describe |translate |как |что |почему |объясни |переведи )""",RegexOption.IGNORE_CASE)
    private val operation=Regex("""^(?:(?:请|帮我|麻烦|帮忙|你|在手机上|给我|现在|直接|先|去|再|用手机|能否|可以|能不能)\s*)*(?:打开|切换到|启动|点击|点开|长按|滑动|向[上下左右]滑|滚动|输入|截屏|截图|读取屏幕|读屏|下拉|返回桌面|拖动|把.{1,25}(?:调到|调成|打开|关闭)|调高|调低|关闭应用|设置闹钟|提醒我|导航到|搜索附近|拨打|查一下手机|查询手机|在.{1,20}(?:里|中|上)(?:搜|查|找|比|打开|浏览)|使用.{1,16}(?:应用|软件|App))|^(?:(?:please|could you|can you)\s+)?(?:open|launch|tap|swipe|scroll|switch to|press|take a screenshot|set an alarm|remind me|show my screen)\b|^(?:открой|запусти|нажми|проведи|прокрути|напомни|сделай скриншот)\b""",RegexOption.IGNORE_CASE)
    fun explanation(text:String):Boolean = explain.containsMatchIn(text.trim()) ||
        text.contains("不要操作") || text.contains("只解释") || text.contains("不要执行") ||
        text.contains("do not execute",true) || text.contains("do not operate",true)
    fun progress(text:String)=status.matches(text.trim())
    fun route(text:String,running:Boolean=false):Route {
        val q=text.trim()
        if(q.isEmpty())return Route.CHAT
        if(running && progress(q))return Route.STEER
        if(explanation(q) || q.lowercase().trimEnd('!','！','。','?','？') in setOf("你好","在吗","谢谢","早上好","嗨","hi","hello","thanks","привет","спасибо"))return Route.CHAT
        if(running && amend.containsMatchIn(q))return Route.STEER
        if(running && extra.containsMatchIn(q))return Route.ADD
        val phone=operation.containsMatchIn(q) || CodexCapability.route(q)==CodexCapability.Lane.PHONE ||
            TravelWorkflow.matches(q) || SharedLookup.parse(q)!=null || SolSystemReadIntent.parse(q)!=null
        if(phone)return if(running)Route.ADD else Route.TASK
        if(running && !q.endsWith("?") && !q.endsWith("？") && !q.endsWith("吗") &&
            !q.startsWith("/") && !q.startsWith("聊聊"))return Route.STEER
        return Route.CHAT
    }
}
