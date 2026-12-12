package ai.sol.next.core.graph

/** Explicit read-only lookup shared by distinct applications, including a missing subject. */
data class SharedLookup(val apps:List<String>,val action:String,val subject:String) {
    fun tasks(value:String=subject):List<String> = apps.map { "打开$it$action${value.trim()}" }
    companion object {
        private val prefix=Regex("""^(?:(?:请帮我|帮我|请|同时|分别|并行|一起|去|在|用|打开)\s*)*""")
        private val post=Regex("""^(.+?)(?:里|上|中)?(?:同时|分别|一起)?\s*(询价|查价|查询|搜索|检索|比价|查找|查看|调研|查|搜)\s*(.*)$""")
        private val before=Regex("""^(?:查询|查看|查)\s*(.+?)(?:里|上|中)\s*(.*?)\s*(?:多少钱|价格是多少|售价是多少|价格|售价)[?？。.!！]*$""")
        private val separators=Regex("""\s*(?:和|与|跟|及|、|，|,|\band\b)\s*""",RegexOption.IGNORE_CASE)
        private val trailingSummary=Regex("""[，,；;]?\s*(?:然后|最后|再|并且|并)?\s*(?:汇总一下|汇总结果|整理结果|给我汇总|汇总)[。.!！?？]*$""")
        private val extraAction=Regex("""然后|接着|之后|再去|再发|支付|下单|购买|订购|预订|私信|联系|客服|问卖家|发给|发送|回复|留言|加购|加入购物车|转账|拨打|删除|取消|提交|发布|修改|登录|复制|粘贴|[；;\n]""")
        fun parse(text:String):SharedLookup? {
            if(text.length !in 4..2048) return null
            val trimmed=text.trim()
            if(ExecutionPolicy.risky(trimmed)) return null
            val request=prefix.replaceFirst(trailingSummary.replaceFirst(trimmed,""),"").trim().trimEnd('。','!','！','?','？')
            if(extraAction.containsMatchIn(request)) return null
            val ahead=before.matchEntire(request)
            val after=if(ahead==null) post.matchEntire(request) else null
            val names:String
            val action:String
            val subject:String
            if(ahead!=null) {
                names=ahead.groupValues[1];action="询价";subject=ahead.groupValues[2].trim()
            } else if(after!=null) {
                names=after.groupValues[1];action=after.groupValues[2];subject=after.groupValues[3].trim()
            } else return null
            val apps=separators.split(names).map {
                it.trim().removeSuffix("平台").replace(Regex("\\s*(?:App|APP|app)$"),"").trim()
            }
            if(apps.size<2 || apps.any { it.length !in 2..24 || SolMultiTaskSplitter.extractTargetAppKey(it)==null }) return null
            val keys=apps.map { SolMultiTaskSplitter.extractTargetAppKey(it) }
            if(keys.distinct().size!=keys.size) return null
            if(subject.contains("然后") || subject.contains("接着")) return null
            return SharedLookup(apps,action,subject)
        }
    }
}
