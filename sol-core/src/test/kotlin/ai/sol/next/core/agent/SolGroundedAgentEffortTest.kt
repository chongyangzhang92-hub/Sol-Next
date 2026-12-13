package ai.sol.next.core.agent

import org.junit.Assert.assertEquals
import org.junit.Test

class SolGroundedAgentEffortTest {
    private fun pick(
        model: String = "deepseek-flash",
        strong: String = "",
        configured: String = "low",
        round: Int = 2,
        isPureQa: Boolean = false,
        isGame: Boolean = false,
        gameStall: Int = 0,
        noChange: Int = 0,
        stallFuse: Int = 0,
        oscillation: Boolean = false,
        verifyNudges: Int = 0,
        steer: Boolean = false,
    ) = SolGroundedAgent.resolveTaskStepEffort(
        effectiveModel = model,
        strongModelAlias = strong,
        configuredEffortRaw = configured,
        round = round,
        isPureQa = isPureQa,
        isGameModeOrCanvas = isGame,
        gameStallStreak = gameStall,
        noChangeStreak = noChange,
        stallFuseStreak = stallFuse,
        oscillationDetected = oscillation,
        verifyNudges = verifyNudges,
        justConsumedSteerInRound = steer,
    )

    @Test
    fun fastModeStaysLowAndEscalatesEarlierOnStallOrSteer() {
        assertEquals("low", pick(configured = "low", round = 1).second)
        assertEquals("low", pick(configured = "low", round = 3).second)
        assertEquals("medium", pick(configured = "low", stallFuse = 2).second)
        assertEquals("high", pick(configured = "low", oscillation = true).second)
        assertEquals("high", pick(configured = "low", steer = true).second)
    }

    @Test
    fun balancedAndDeepModesAreHonoredDuringPhoneTasks() {
        assertEquals("medium", pick(model = "deepseek-chat", configured = "medium", round = 1).second)
        assertEquals("medium", pick(model = "deepseek-flash", configured = "medium", round = 4).second)
        assertEquals("high", pick(model = "deepseek-flash", configured = "medium", stallFuse = 2).second)
        assertEquals("high", pick(model = "deepseek-chat", configured = "high", round = 1).second)
        assertEquals("high", pick(model = "deepseek-flash", configured = "high", round = 4).second)
        assertEquals("max", pick(model = "gpt-5", configured = "max", round = 2).second)
    }

    @Test
    fun synthesisEffortMatchesConfiguredMode() {
        assertEquals("low", SolGroundedAgent.resolveSynthesisEffort("low"))
        assertEquals("low", SolGroundedAgent.resolveSynthesisEffort("none"))
        assertEquals("medium", SolGroundedAgent.resolveSynthesisEffort("medium"))
        assertEquals("high", SolGroundedAgent.resolveSynthesisEffort("high"))
        assertEquals("max", SolGroundedAgent.resolveSynthesisEffort("max"))
    }
}
