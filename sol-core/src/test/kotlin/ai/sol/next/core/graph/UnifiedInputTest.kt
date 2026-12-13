package ai.sol.next.core.graph

import org.junit.Assert.*
import org.junit.Test

class UnifiedInputTest {
    @Test fun oneBoxDistinguishesQuestionsFromCommands() {
        listOf("怎么打开手机上的设置？","如何在虚拟屏里查询价格","只解释如何点击，不要操作","what is a virtual screen?","Как открыть приложение?").forEach {
            assertEquals(it,UnifiedInput.Route.CHAT,UnifiedInput.route(it))
        }
        listOf("打开设置","帮我打开地图","去京东和淘宝询价","Open the calculator","Открой настройки").forEach {
            assertEquals(it,UnifiedInput.Route.TASK,UnifiedInput.route(it))
        }
    }
    @Test fun parallelAndCorrectionsHaveDifferentDestinations() {
        listOf("换成蓝色","预算300元以内","把日期改成周三","切回单屏","только с гарантией").forEach {
            assertEquals(it,UnifiedInput.Route.STEER,UnifiedInput.route(it,true))
        }
        listOf("另外打开京东","also open the calendar","Ещё одна задача").forEach {
            assertEquals(it,UnifiedInput.Route.ADD,UnifiedInput.route(it,true))
        }
        listOf("你好","Привет!","这是什么意思？","How do I compare those?").forEach {
            assertEquals(it,UnifiedInput.Route.CHAT,UnifiedInput.route(it,true))
        }
    }
    @Test fun inquiriesAreProgressOnlyDuringAnActiveRun() {
        for(text in listOf("进展如何","做到哪了？","汇报目前进展","What's the progress?","Какой прогресс?")){
            assertTrue(text,UnifiedInput.progress(text))
            assertEquals(UnifiedInput.Route.STEER,UnifiedInput.route(text,true))
        }
    }
}
