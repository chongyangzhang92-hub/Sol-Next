package ai.sol.next.core.agent

import ai.sol.next.core.graph.ItineraryPlanner
import ai.sol.next.core.graph.OsDriverPort
import ai.sol.next.core.graph.TravelWorkflow
import ai.sol.next.core.hyper.SolBuilderModelSelector
import ai.sol.next.core.hyper.SolWorkbenchCliEngine
import ai.sol.next.core.net.SolMeshClient
import ai.sol.next.core.rsi.RsiSkillCompiler
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test
import java.io.File
import java.nio.file.Files
import java.time.LocalDate

class SolFrontierPlanningAndCliTest {
    @Test
    fun taobaoSellerInquiryIsNotHijackedByOfflineSearchAndDecomposesIntoThreeMilestones() {
        val goal = "打开淘宝搜索工厂搬运机器人找个商家询询价"
        assertNull("Multi-step inquiry must route to full AI agent, never offline search", LocalScreenAgent.parse(goal))
        assertEquals(2, LocalScreenAgent.parse("打开淘宝搜索无线耳机")?.steps?.size)

        val agent = SolGroundedAgent(
            mesh = SolMeshClient(routerBaseUrl = "", worldDirectUrl = "", worldPublicUrl = ""),
            rsi = RsiSkillCompiler(File.createTempFile("rsi_frontier_plan", ".json")),
            rawOs = object : OsDriverPort {
                override fun isConnected() = false
                override fun currentForegroundPackage() = ""
                override fun readUiGraphSummary() = ""
                override suspend fun tap(xNorm: Int, yNorm: Int) = "ok"
                override suspend fun swipe(x1: Int, y1: Int, x2: Int, y2: Int, durationMs: Long) = "ok"
                override suspend fun openApp(query: String) = "ok"
                override suspend fun globalAction(action: String) = "ok"
            },
        )
        val checklist = agent.extractGoalChecklist(goal)
        assertEquals(listOf("打开淘宝", "搜索工厂搬运机器人", "找个商家询询价"), checklist)
        val constraints = agent.extractHardConstraints(goal)
        assertTrue(constraints.any { "询价" in it })
        // Searching alone must NOT satisfy the inquiry milestone!
        val missing = agent.findUnverifiedChecklistClause(checklist, "已打开淘宝 com.taobao.taobao 已搜索工厂搬运机器人")
        assertEquals("找个商家询询价", missing)
    }

    @Test
    fun nantongMultiCityAppOnlyItineraryBuildsStructuredBriefAndValidatesOverOneHourRoutes() = runBlocking {
        val prompt = "我明天从南通出发去北京，去北京天安门玩，然后在那住一晚，然后从北京回南通，然后再从南通去上海，然后再从上海回到南通，然后再从南通去无锡，然后再从无锡回到南通，然后再从南通到南京，然后再从南京再到南通，每到一个地方都要住一晚上，然后玩的话，无锡到太湖，南京到夫子庙。帮我规划大交通、小交通，然后帮我规划住宿、吃饭，小交通用高德 App，大交通用去哪儿 App，到一个新地方都要留一晚上，不是当天就来回，只用app规划"
        assertTrue(TravelWorkflow.matches(prompt))
        val plan = requireNotNull(ItineraryPlanner.parse(prompt, LocalDate.of(2026, 12, 13)))
        assertEquals(8, plan.legs.size)
        assertEquals(4, plan.legs.sumOf { it.nights })
        assertTrue(plan.clarifications.isEmpty())
        val wf = TravelWorkflow(plan)
        val brief = wf.buildAgentExecutionBrief()
        assertTrue(brief.contains("去哪儿"))
        assertTrue(brief.contains("高德"))
        assertTrue(brief.contains("天安门"))
        assertTrue(brief.contains("太湖"))
        assertTrue(brief.contains("夫子庙"))

        // Validate Amap >60min route ("1小时20分钟" -> 80 mins passes; misleading "20" still fails!)
        wf.graph.take("去哪儿")
        wf.graph.finish("T1", listOf("南通站", "北京南站", "G888", "08:00", "13:00", "￥520"))
        wf.graph.take("去哪儿")
        wf.graph.finish("H1", listOf("全季酒店(北京天安门广场店)", "￥380"))
        val a1 = wf.byId.getValue("A1")
        val screen = "北京 2026-12-14\n南通站 北京南站 到 全季酒店(北京天安门...\n地铁4号线转1号线 1小时20分钟"
        val selected = "地铁4号线转1号线 1小时20分钟"
        assertNull(wf.validate(a1, listOf("地铁4号线转1号线", "80"), screen, selected))
        assertNotNull(wf.validate(a1, listOf("地铁4号线转1号线", "20"), screen, selected))
    }

    @Test
    fun chatModeRoutesSubstantivePromptsToFullCliRuntimeWithoutBuilderConsentPrompt() = runBlocking {
        val dir = Files.createTempDirectory("sol_chat_cli_full").toFile()
        try {
            var nativeCalledWithModel = ""
            var nativeCalledWithEffort = ""
            val chatCandidate = SolBuilderModelSelector.CandidateModel(
                profileId = "active_chat_cli",
                displayName = "gpt-5.4",
                baseUrl = "https://api.example.com/v1",
                modelId = "gpt-5.4",
                apiKey = "sk-test",
            )
            val chatRoute = SolBuilderModelSelector.SelectedBuilderRoute(
                candidate = chatCandidate,
                routeSnapshot = SolMeshClient.PrimaryRouteSnapshot(
                    baseUrl = chatCandidate.baseUrl,
                    model = chatCandidate.modelId,
                    apiKey = chatCandidate.apiKey,
                ),
                effort = "high",
                autoStrongestFallback = false,
                capabilityScore = 100,
            )
            val engine = SolWorkbenchCliEngine(
                workspaceRoot = dir,
                meshProvider = { SolMeshClient(routerBaseUrl = "", worldDirectUrl = "", worldPublicUrl = "") },
                chatCliRouteProvider = { chatRoute },
                nativeAgentPort = { _, _, _, selected, _, _, _ ->
                    nativeCalledWithModel = selected.candidate.modelId
                    nativeCalledWithEffort = selected.effort
                    SolWorkbenchCliEngine.NativeAgentRunResult(
                        reply = "已在工作区完成分析与命令校验",
                        toolLogs = listOf("⚡ 执行：ls -la"),
                        toolCallsExecuted = 1,
                    )
                },
            )
            assertTrue(SolWorkbenchCliEngine.isTrivialSmallTalk("你好"))
            assertFalse(SolWorkbenchCliEngine.isTrivialSmallTalk("帮我分析当前目录并给出架构优化建议"))
            val res = engine.runChatSession(
                userText = "帮我分析当前目录并给出架构优化建议",
                systemBasePrompt = "test",
                history = emptyList(),
                allowTools = true,
            )
            assertEquals("gpt-5.4", nativeCalledWithModel)
            assertEquals("high", nativeCalledWithEffort)
            assertEquals("已在工作区完成分析与命令校验", res.reply)
            assertTrue(res.routeLabel.contains("Sol 全权限 CLI"))
        } finally {
            dir.deleteRecursively()
        }
    }
}
