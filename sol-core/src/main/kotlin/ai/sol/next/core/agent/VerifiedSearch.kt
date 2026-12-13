package ai.sol.next.core.agent

import ai.sol.next.core.graph.OsDriverPort
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive

/** One search transaction. Retrying an observation never repeats the preceding side effect. */
object VerifiedSearch {
    data class Result(val frame:UiSnapshot?,val evidence:String?,val started:Boolean,val submitted:Boolean,val reason:String)
    private val search=Regex("""搜索|查找|检索|search|query|検索|검색|buscar|recherch|suchen|поиск""",RegexOption.IGNORE_CASE)
    private val unsafe=Regex("""密码|口令|验证码|手机号码|手机号|地址|账号|用户名|邮箱|聊天|消息|评论|回复|发送|登录|密码|password|passwd|passcode|pwd|otp|account|username|address|email|message|chat|comment|reply|send|compose|пароль|сообщение|адрес""",RegexOption.IGNORE_CASE)
    private val submit=Regex("""搜索|查找|检索|search|поиск|найти|検索|검색|buscar|suchen""",RegexOption.IGNORE_CASE)
    private val noise=Regex("""搜索历史|历史搜索|搜索建议|热搜|猜你|相关搜索|推荐搜索|搜索框|搜索结果|搜索中|最近搜索|未找到|暂无|无结果|suggestion|search history|search results|no results|не найден""",RegexOption.IGNORE_CASE)

    private fun candidate(e:UiElement):Boolean {
        if(!e.enabled || !e.bounds.isValid || e.fromOcr || e.id<=0 || e.checkable)return false
        val label=if(e.editable && e.value.isNotEmpty())"" else e.label
        val meta=listOf(e.hint,e.resourceId.substringAfterLast('/'),e.className.substringAfterLast('.'),label).joinToString(" ")
        return search.containsMatchIn(meta) && !unsafe.containsMatchIn(meta)
    }
    fun field(frame:UiSnapshot):UiElement? {
        if(frame.focusedInput?.isPassword==true)return null
        return frame.elements.singleOrNull {it.editable && candidate(it)}
    }
    fun focused(frame:UiSnapshot,expected:String?=null):UiElement? {
        val e=field(frame) ?: return null
        val focus=frame.focusedInput
        if(!e.focused || frame.elements.any {it.editable && it.focused && it.id!=e.id})return null
        if(focus?.elementId!=null && focus.elementId!=e.id)return null
        if(expected!=null) {
            val read=focus?.text ?: e.value
            if(read!=expected || (e.value.isNotEmpty() && e.value!=expected))return null
        }
        return e
    }
    private fun sameField(old:UiElement,next:UiElement):Boolean =
        old.resourceId==next.resourceId && (old.resourceId.isNotBlank() ||
            old.hint==next.hint && old.bounds.centerDistanceTo(next.bounds)<=48)

    private fun evidence(old:UiSnapshot,next:UiSnapshot,query:String):String? {
        val needle=LocalActionRanker.normalize(query)
        val prior=old.elements.filterNot {it.editable}.map {LocalActionRanker.normalize(it.label)}.toSet()
        return next.elements.firstOrNull {e->
            val line=LocalActionRanker.normalize(e.label)
            !e.editable && e.bounds.isValid && e.enabled && !e.fromOcr && line!=needle &&
                needle in line && line !in prior && !noise.containsMatchIn(line+" "+e.resourceId) &&
                !search.containsMatchIn(e.resourceId.substringAfterLast('/').substringBefore("result")) &&
                !unsafe.containsMatchIn(e.label) && !search.containsMatchIn(e.label.removePrefix(query)) &&
                (e.clickable || next.elements.any {it.label.trim() in setOf("搜索结果","Search results","Результаты поиска")})
        }?.label
    }

    suspend fun run(initial:UiSnapshot,query:String,driver:OsDriverPort,gate:suspend()->Boolean,
                    enter:(suspend ()->Boolean)?=null):Result {
        var started=false
        var submitted=false
        fun stop(why:String)=Result(null,null,started,submitted,why)
        suspend fun allowed():Boolean {
            currentCoroutineContext().ensureActive()
            return gate() && driver.currentForegroundPackage().equals(initial.pkg,true) && gate()
        }
        fun valid(s:UiSnapshot)=s.displayId==initial.displayId && s.pkg==initial.pkg && s.pkg.isNotBlank() &&
            !s.pkg.startsWith("ai.sol.next") && s.pkg!="com.android.systemui" && !SolSensitiveGuard.isFinancePackageOrName(s.pkg) &&
            !SolSensitiveGuard.isPaymentScreen(s.ocrSummary+"\n"+s.elements.joinToString("\n"){it.label}) &&
            s.focusedInput?.isPassword!=true
        suspend fun observe(attempts:Int,ready:(UiSnapshot)->Boolean):UiSnapshot? {
            repeat(attempts) { n->
                if(!allowed())return null
                if(n>0)driver.awaitForegroundChange((55L*n).coerceAtMost(200))
                if(!allowed())return null
                val fresh=driver.captureGroundedSnapshot(false,false) ?: return@repeat
                if(!valid(fresh) || !allowed())return null
                if(ready(fresh))return fresh
            }
            return null
        }
        if(query.isBlank() || !valid(initial) || !allowed())return stop("页面或指令已变化。")
        val field=field(initial)
        val missing="未找到唯一可核验的搜索框。"
        var typing=initial
        if(focused(initial)==null) {
            if(field==null && initial.elements.any {it.editable && candidate(it)})return stop(missing)
            val target=field ?: initial.elements.singleOrNull {it.clickable && !it.editable && candidate(it) &&
                submit.matches(it.label.trim().ifBlank {it.hint.trim()})} ?: return stop(missing)
            if(!allowed())return stop("指令已变化。")
            started=true
            if(!driver.groundedClick(id=target.id).ok)return stop("搜索入口未核验，不重复点击。")
            typing=observe(5){focused(it)!=null} ?: return stop(missing)
        }
        val editor=focused(typing) ?: return stop(missing)
        if(field!=null && !sameField(field,editor))return stop(missing)
        if(!allowed())return stop("指令已变化。")
        started=true
        if(focused(typing,query)==null) {
            val typed=driver.groundedType(id=editor.id,text=query,clear=true,submit=false)
            if(!typed.ok || typed.verifiedReadback.isNotEmpty() && typed.verifiedReadback!=query)
                return stop("输入内容未核验，未提交。")
        }
        val readback=observe(4) {s->s.activity==typing.activity && focused(s,query)?.let {sameField(editor,it)}==true}
            ?: return stop("搜索框焦点或内容已变化，未提交。")
        if(!allowed())return stop("指令已变化，未提交。")
        val buttons=readback.elements.filter {it.clickable && !it.editable && candidate(it) &&
            submit.matches(it.label.trim()) && kotlin.math.abs(it.bounds.centerY-editor.bounds.centerY)<=100}
        if(buttons.size>1)return stop("多个搜索按钮，请核对。")
        val button=buttons.singleOrNull()
        if(button!=null || enter!=null) {
            if(!allowed())return stop("指令已变化，未提交。")
            submitted=if(button!=null)driver.groundedClick(id=button.id).ok else checkNotNull(enter).invoke()
            if(!submitted)return stop("提交结果未核验，不重复提交。")
        }
        val base=if(submitted)readback else initial
        val result=observe(9){evidence(base,it,query)!=null}
            ?: return stop("未看到新的匹配结果，不重复提交。")
        if(!allowed())return stop("任务已变更，结果待核对。")
        return Result(result,evidence(base,result,query),true,submitted,"")
    }
}
