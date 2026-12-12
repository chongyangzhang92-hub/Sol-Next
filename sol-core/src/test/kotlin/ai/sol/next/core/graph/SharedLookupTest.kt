package ai.sol.next.core.graph

import org.junit.Assert.*
import org.junit.Test

class SharedLookupTest {
    @Test fun missingProductStillPreservesBothAppsForOneSharedQuestion() {
        val p=SharedLookup.parse("去京东和淘宝上询价")!!
        assertEquals("",p.subject)
        assertEquals(listOf("打开京东询价","打开淘宝询价"),p.tasks())
        assertEquals(listOf("打开京东询价5090","打开淘宝询价5090"),p.tasks("5090"))
    }
    @Test fun sharedPriceQueriesRetainModelBudgetAndSourceOrder() {
        val p=SharedLookup.parse("去京东和淘宝上询价5090")!!
        assertEquals(listOf("打开京东询价5090","打开淘宝询价5090"),p.tasks())
        assertEquals(listOf("打开淘宝询价5090","打开京东询价5090"),SharedLookup.parse("查淘宝和京东上5090多少钱")!!.tasks())
        val rich=SharedLookup.parse("请在京东、淘宝和拼多多上查询RTX 5090 32GB，预算20000元，然后汇总")!!
        assertEquals(3,rich.apps.size)
        assertEquals("RTX 5090 32GB，预算20000元",rich.subject)
        assertTrue(rich.tasks().all { "RTX 5090 32GB，预算20000元" in it })
    }
    @Test fun writesExtraActionsAndAliasDuplicatesCannotEnterSharedReads() {
        for(text in listOf("去京东和淘宝询价5090然后下单","去京东和淘宝询价5090联系卖家", "去京东和淘宝询价5090然后发给朋友", "去京东和JD上询价5090", "去淘宝和taobao上搜索耳机", "去京东上询价5090", "去京东和淘宝上支付100元", "查淘宝和京东上5090多少钱，然后删除订单")) {
            assertNull(text,SharedLookup.parse(text))
        }
    }
    @Test fun optionalSummaryDoesNotBecomeTheProductOrDiscardItsConstraints() {
        assertEquals("5090",SharedLookup.parse("去京东和淘宝上询价5090，然后汇总")!!.subject)
        assertEquals("",SharedLookup.parse("去京东和淘宝上询价，然后汇总")!!.subject)
        assertNull(SharedLookup.parse("去京东和淘宝上询价5090，然后汇总发送给小王"))
    }
}
