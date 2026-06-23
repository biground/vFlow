package com.chaomixian.vflow.core.workflow.module.system

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CalendarEventReminderSupportTest {
    @Test
    fun `matchEvents returns all keyword matches with cleaned reminder text`() {
        val events = listOf(
            CalendarEventRecord(title = "上午例会", description = "", startMillis = 1000L, endMillis = 2000L),
            CalendarEventRecord(title = "下班后记得拿冰箱里的菜", description = "", startMillis = 3000L, endMillis = 4000L),
            CalendarEventRecord(title = "下班后：去拿快递", description = "", startMillis = 5000L, endMillis = 6000L),
            CalendarEventRecord(title = "下班后, 给妈妈回电话", description = "", startMillis = 7000L, endMillis = 8000L)
        )

        val result = CalendarEventReminderSupport.matchEvents(
            events = events,
            keyword = "下班后",
            includeDescription = false
        )

        assertTrue(result.found)
        assertEquals(3, result.matchedEvents.size)
        assertEquals(
            listOf("记得拿冰箱里的菜", "去拿快递", "给妈妈回电话"),
            result.cleanedTitles
        )
        assertEquals(
            "找到 3 条下班后提醒：\n1. 记得拿冰箱里的菜\n2. 去拿快递\n3. 给妈妈回电话",
            result.matchedText
        )
    }

    @Test
    fun `cleanTitle removes only the first keyword and falls back when empty`() {
        assertEquals(
            "下班后",
            CalendarEventReminderSupport.cleanTitle("下班后", "下班后")
        )
        assertEquals(
            "买菜下班后顺路",
            CalendarEventReminderSupport.cleanTitle("下班后买菜下班后顺路", "下班后")
        )
    }
}
