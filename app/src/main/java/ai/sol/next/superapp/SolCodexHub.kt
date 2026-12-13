package ai.sol.next.superapp

import ai.sol.next.SolNextApp
import ai.sol.next.bridge.SolCodexPlanner
import ai.sol.next.core.graph.SolPlanText
import ai.sol.next.i18n.LocalSolLanguage
import ai.sol.next.i18n.solUi
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

/** A single in-memory planning conversation, isolated by account and original thread. */
class SolCodexHub(private val app:SolNextApp) {
    data class Turn(val goal:String,val answer:String,val plan:Boolean)
    data class State(val turns:List<Turn> = emptyList(),val request:String="",val streaming:String="",
                     val stage:String="",val busy:Boolean=false,val error:Boolean=false)
    val state=MutableStateFlow(State())
    private val owner=app.auth.account.value?.uid
    private val thread=app.conversations.activeThread().id
    private var job:Job?=null
    private var serial=0L
    fun current()=app.auth.account.value?.uid==owner && app.conversations.activeThread().id==thread
    @Synchronized fun start(request:String,plan:Boolean) {
        val prompt=request.trim()
        if(!current() || state.value.busy || prompt.isBlank() || prompt.length>14000) return
        val history=state.value.turns.takeLast(6).flatMap { listOf("user" to it.goal.take(2400),"assistant" to it.answer.take(6000)) }
        val id=++serial
        state.update { it.copy(busy=true,stage=if(plan)"正在规划" else "执行中",error=false,request=prompt,streaming="") }
        fun mutate(change:(State)->State) = synchronized(this) {
            if(id==serial && current()) state.update(change)
        }
        job=app.appScope.launch(Dispatchers.IO) {
            try {
                val result=SolCodexPlanner(app).run(prompt,history,plan,
                    onEvent={event-> mutate { it.copy(stage=event.take(150)) }},
                    onText={text->mutate { it.copy(streaming=(it.streaming+text).takeLast(40000)) }})
                require(result.isNotBlank())
                mutate { it.copy(busy=false,request="",streaming="",stage="",
                    turns=(it.turns+Turn(prompt,result,plan)).takeLast(16)) }
            } catch(c:CancellationException){ throw c }
            catch(e:Exception) {
                mutate { it.copy(busy=false,error=true,stage=if(!app.hasConfiguredModelApi())"模型未配置" else "未完成") }
            }
        }
    }
    @Synchronized fun cancel(reset:Boolean=false) {
        serial++
        job?.cancel();job=null
        state.value=if(reset) State() else state.value.copy(busy=false,streaming="",stage="已取消",error=false)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SolCodexSheet(app:SolNextApp,hub:SolCodexHub,initial:String,asPlan:Boolean,onDismiss:()->Unit,
                  onReview:(String,List<String>)->Unit) {
    val current by hub.state.collectAsState()
    val language=LocalSolLanguage.current.code
    var draft by remember { mutableStateOf(initial) }
    var plan by remember { mutableStateOf(asPlan) }
    val scroll=rememberLazyListState()
    val label=when(language){
        "zh-CN","zh-TW" -> "规划只生成草稿。核对每一项之后才交给 Sol 执行。使用已配置的模型服务。"
        "ru" -> "План остаётся черновиком до проверки. Используется настроенная модель."
        else -> "Review each step before Sol runs it. Uses the model provider you configured."
    }
    LaunchedEffect(current.turns.size,current.busy) {
        if(current.turns.isNotEmpty() || current.busy) scroll.scrollToItem(current.turns.size.coerceAtLeast(0))
    }
    ModalBottomSheet(onDismissRequest=onDismiss,sheetState=rememberModalBottomSheetState(skipPartiallyExpanded=true)) {
        Column(Modifier.fillMaxWidth().fillMaxHeight(.92f).navigationBarsPadding().imePadding().padding(horizontal=18.dp)
            .testTag("sol-codex-hub"),verticalArrangement=Arrangement.spacedBy(9.dp)) {
            Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween) {
                Text(solUi("Sol Next 助手"),style=MaterialTheme.typography.titleLarge)
                TextButton({hub.cancel(true);draft=""},enabled=!current.busy){Text(solUi("新对话"))}
            }
            Text(label,style=MaterialTheme.typography.bodySmall)
            Row(horizontalArrangement=Arrangement.spacedBy(6.dp)) {
                FilterChip(selected=plan,onClick={plan=true},label={Text(solUi("任务规划"))})
                FilterChip(selected=!plan,onClick={plan=false},label={Text(solUi("与 Sol Next 对话"))})
            }
            LazyColumn(Modifier.fillMaxWidth().weight(1f),state=scroll,verticalArrangement=Arrangement.spacedBy(12.dp)) {
                items(current.turns) { turn ->
                    Text(turn.goal,fontWeight=FontWeight.SemiBold)
                    androidx.compose.foundation.text.selection.SelectionContainer { Text(turn.answer) }
                    if(turn.plan) {
                        val lines=remember(turn.answer) { SolPlanText.draft(turn.answer) }
                        OutlinedButton({onReview(turn.goal,lines)},enabled=!current.busy && lines.isNotEmpty()) {
                            Text(solUi("交给 Sol 审核"))
                        }
                        if(lines.isEmpty()) Text(solUi("请将计划整理为每行一个步骤"))
                    }
                    HorizontalDivider()
                }
                item {
                    if(current.request.isNotBlank()) Text(current.request,fontWeight=FontWeight.SemiBold)
                    if(current.busy) LinearProgressIndicator(Modifier.fillMaxWidth())
                    if(current.stage.isNotBlank()) Text(solUi(current.stage))
                    if(current.streaming.isNotBlank()) Text(current.streaming)
                    if(current.error && current.request.isNotBlank()) OutlinedButton({draft=current.request}) {Text(solUi("编辑"))}
                }
            }
            OutlinedTextField(draft,{draft=it.take(14000)},modifier=Modifier.fillMaxWidth(),maxLines=5,
                label={Text(solUi(if(plan)"任务目标" else "与 Sol Next 对话"))})
            Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween) {
                TextButton(onDismiss){Text(solUi("返回聊天"))}
                if(current.busy) OutlinedButton({hub.cancel()}){Text(solUi("取消生成"))}
                else Button({hub.start(draft,plan);draft=""},enabled=draft.isNotBlank() && hub.current()) {
                    Text(solUi(if(plan)"生成步骤" else "发送"))
                }
            }
        }
    }
}
