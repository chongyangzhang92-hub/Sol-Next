package ai.sol.next.core.agent

import ai.sol.next.core.graph.ItineraryPlanner
import ai.sol.next.core.graph.LiveSteerBus
import ai.sol.next.core.graph.OsDriverPort
import ai.sol.next.core.graph.SolTaskRun
import ai.sol.next.core.graph.TravelWorkflow
import ai.sol.next.core.hyper.SolBuilderModelSelector
import ai.sol.next.core.hyper.SolWorkbenchCliEngine
import ai.sol.next.core.net.SolMeshClient
import ai.sol.next.core.rsi.RsiSkillCompiler
import kotlinx.coroutines.delay
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.currentTime
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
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

    @Test
    fun codexCliPlannerActivatesOnlyForComplexTasksAndExtractsNumberedMilestones() {
        // Trivial 1-step & realtime game commands incur strictly 0ms overhead (never call Codex CLI planner)
        assertFalse(SolWorkbenchCliEngine.shouldUseCodexCliPlanner("打开微信"))
        assertFalse(SolWorkbenchCliEngine.shouldUseCodexCliPlanner("返回桌面"))
        assertFalse(SolWorkbenchCliEngine.shouldUseCodexCliPlanner("你好"))
        assertFalse(SolWorkbenchCliEngine.shouldUseCodexCliPlanner("帮我打一把王者荣耀排位"))

        // Multi-step & multi-app tasks activate parallel Codex CLI Task Architect
        assertTrue(SolWorkbenchCliEngine.shouldUseCodexCliPlanner("打开淘宝搜索工厂搬运机器人找个商家询询价"))
        assertTrue(SolWorkbenchCliEngine.shouldUseCodexCliPlanner("我明天从南通出发去北京，去北京天安门玩，然后在那住一晚，大交通用去哪儿App，小交通用高德App，只用app规划"))

        val sampleBlueprint = """
            【硬性约束】
            - 仅使用去哪儿 App 查大交通与住宿，高德 App 查市内小交通与餐饮。
            【顺序执行步骤】
            1. 打开去哪儿 App，查询南通到北京高铁与天安门附近酒店价格。
            2. 依次查询上海、无锡、南京往返高铁与每城1晚酒店。
            3. 打开高德 App，规划北京天安门、无锡太湖、南京夫子庙市内交通及附近餐馆。
        """.trimIndent()
        val milestones = SolWorkbenchCliEngine.extractCodexBlueprintMilestones(sampleBlueprint)
        assertEquals(3, milestones.size)
        assertTrue(milestones[0].contains("去哪儿"))
        assertTrue(milestones[2].contains("高德"))
    }

    @Test
    fun generalizedMissingAppHelpersAndUniversalInstallToolWorkAcrossAnyApp() {
        assertTrue(SolGroundedAgent.isMissingAppOpenResult("未找到匹配「去哪儿」的已安装应用"))
        assertTrue(SolGroundedAgent.isMissingAppOpenResult("未找到匹配「小红书」的已安装应用"))
        assertTrue(SolGroundedAgent.isMissingAppOpenResult("App not installed on device"))
        assertFalse(SolGroundedAgent.isMissingAppOpenResult("已在后台独立屏 #2 启动「去哪儿旅行」(com.Qunar)"))

        assertEquals("去哪儿", SolGroundedAgent.normalizeMissingAppName("去哪儿 App"))
        assertEquals("小红书", SolGroundedAgent.normalizeMissingAppName("小红书客户端"))
        assertEquals("Notion", SolGroundedAgent.normalizeMissingAppName("Notion app"))
        assertTrue(SolGroundedAgent.normalizeMissingAppName("qunar://home").contains("去哪儿"))

        assertFalse(SolGroundedAgent.isInstallProhibitedByIntent("大交通用去哪儿 App，小交通用高德 App，只用app规划"))
        assertTrue(SolGroundedAgent.isInstallProhibitedByIntent("用去哪儿查机票，如果没有就不要下载安装"))
        assertTrue(SolGroundedAgent.isInstallProhibitedByIntent("Check Notion, do not install anything"))

        val agentWithInstaller = SolGroundedAgent(
            mesh = SolMeshClient(routerBaseUrl = "", worldDirectUrl = "", worldPublicUrl = ""),
            rsi = RsiSkillCompiler(File.createTempFile("rsi_auto_install_tool", ".json")),
            rawOs = object : OsDriverPort {
                override fun isConnected() = true
                override fun currentForegroundPackage() = ""
                override fun readUiGraphSummary() = ""
                override suspend fun tap(xNorm: Int, yNorm: Int) = "ok"
                override suspend fun swipe(x1: Int, y1: Int, x2: Int, y2: Int, durationMs: Long) = "ok"
                override suspend fun openApp(query: String) = "未找到匹配「$query」的已安装应用"
                override suspend fun globalAction(action: String) = "ok"
            },
            appInstallToolProvider = { _, app, _, _ -> "已直达手机应用商店安装页（$app）" },
        )
        for (prompt in listOf(
            "帮我规划南通到北京行程，大交通用去哪儿 App，小交通用高德 App",
            "打开小红书查一下南京夫子庙美食攻略",
            "Open Notion and check my reading list",
        )) {
            val tools = agentWithInstaller.selectToolProfileForIntent(prompt)
            val names = tools.mapNotNull { it.jsonObject["function"]?.jsonObject?.get("name")?.jsonPrimitive?.content }
            assertTrue("app_install must be universally available for '$prompt'", "app_install" in names)
        }

        // Scoped SolTaskRun must allow official App Stores once missing-app auto-install activates!
        val run = SolTaskRun("打开去哪儿查南通到北京高铁，再用高德查市内交通")
        assertTrue(run.hasAppScope())
        assertFalse(run.acceptsForeground("com.xiaomi.market"))
        assertFalse(run.acceptsForeground("com.android.vending"))
        run.allowAppStoreForInstall()
        for (storePkg in listOf(
            "com.android.vending",
            "com.xiaomi.market",
            "com.huawei.appmarket",
            "com.hihonor.appmarket",
            "com.heytap.market",
            "com.bbk.appstore",
            "com.sec.android.app.samsungapps",
            "com.android.packageinstaller",
        )) {
            assertTrue("Official store $storePkg must be accepted during install", run.acceptsForeground(storePkg))
        }
        assertFalse("Unrelated non-store app must remain rejected", run.acceptsForeground("com.tencent.mm"))
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun proactiveRealTimeBackgroundReviewThinksInParallelWithoutBlockingExecutor() = runTest {
        val owner = SolGroundedReview.Owner("u1", "th1", "turn1")
        var bgCalls = 0
        val review = SolGroundedReview(
            owner = { owner },
            available = { true },
            planner = {
                bgCalls++
                delay(40)
                "优先核对日期筛选并直达目的地列表"
            },
            dispatcher = StandardTestDispatcher(testScheduler),
            nowMs = { currentTime },
            proactiveRealTimeMode = true,
        )
        val bus = LiveSteerBus("规划南通到北京行程")
        val run = requireNotNull(review.begin(this, "规划南通到北京行程", bus, pureQa = false))
        val page1 = UiSnapshot(
            snapshotId = 1L, displayId = 2, pkg = "com.Qunar", activity = "Home",
            structuralHash = "h1", frameDHash = "f1",
            elements = listOf(UiElement(1, "button", "火车票", bounds = UiBounds(10, 20, 200, 100), clickable = true)),
        )
        val page2 = UiSnapshot(
            snapshotId = 2L, displayId = 2, pkg = "com.Qunar", activity = "TrainList",
            structuralHash = "h2", frameDHash = "f2",
            elements = listOf(UiElement(1, "button", "出发地", bounds = UiBounds(10, 20, 200, 100), clickable = true)),
        )
        val historyActions = listOf("S1:app_open(去哪儿)", "S2:ui_click(火车票)")
        // Round 1 records screen 1; Round 2 transitions to screen 2 -> launches async background thinking immediately (0ms wait!)
        assertNull(run.next(page1, emptyList(), historyActions, round = 1, milestone = 0, stalled = false))
        assertNull(run.next(page2, emptyList(), historyActions, round = 2, milestone = 0, stalled = false))
        assertEquals("Background thinker must not have blocked next()", 0, bgCalls)
        runCurrent()
        assertEquals(1, bgCalls)
        advanceTimeBy(50)
        // Next boundary collects the ready thought in 0ms!
        assertEquals("优先核对日期筛选并直达目的地列表", run.next(page2, emptyList(), historyActions, round = 3, milestone = 0, stalled = false))
        run.close()
    }
}
