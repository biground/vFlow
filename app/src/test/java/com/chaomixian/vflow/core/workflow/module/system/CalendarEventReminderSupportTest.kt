package com.chaomixian.vflow.core.workflow.module.system

import com.chaomixian.vflow.core.types.basic.VList
import com.chaomixian.vflow.core.types.basic.VString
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

    @Test
    fun `filterEventsForRange excludes stale instances returned by calendar provider`() {
        val dayStart = 1_000_000L
        val dayEndExclusive = dayStart + 86_400_000L
        val twoDaysBefore = CalendarEventRecord(
            title = "两天前提醒",
            description = "",
            startMillis = dayStart - 2 * 86_400_000L,
            endMillis = dayStart - 2 * 86_400_000L + 3_600_000L
        )
        val overlapsStart = CalendarEventRecord(
            title = "昨天跨到今天",
            description = "",
            startMillis = dayStart - 3_600_000L,
            endMillis = dayStart + 3_600_000L
        )
        val today = CalendarEventRecord(
            title = "今天提醒",
            description = "",
            startMillis = dayStart + 10_000L,
            endMillis = dayStart + 20_000L
        )
        val tomorrow = CalendarEventRecord(
            title = "明天提醒",
            description = "",
            startMillis = dayEndExclusive,
            endMillis = dayEndExclusive + 3_600_000L
        )

        val filtered = CalendarEventReminderSupport.filterEventsForRange(
            events = listOf(twoDaysBefore, overlapsStart, today, tomorrow),
            startMillis = dayStart,
            endMillisExclusive = dayEndExclusive
        )

        assertEquals(listOf(overlapsStart, today), filtered)
    }

    @Test
    fun `parseSearchTerms supports multiline comma text and list values`() {
        assertEquals(
            listOf("下班后", "晚上"),
            CalendarEventReminderSupport.parseSearchTerms("下班后\n晚上")
        )
        assertEquals(
            listOf("下班后", "晚上", "记得"),
            CalendarEventReminderSupport.parseSearchTerms("下班后，晚上、记得")
        )
        assertEquals(
            listOf("下班后", "晚上"),
            CalendarEventReminderSupport.parseSearchTerms(
                VList(listOf(VString("下班后"), VString("晚上")))
            )
        )
    }

    @Test
    fun `matchEvents matches multiple terms once and records matched term`() {
        val events = listOf(
            CalendarEventRecord(title = "下班后晚上拿快递", description = "", startMillis = 1000L, endMillis = 2000L),
            CalendarEventRecord(title = "晚上买菜", description = "", startMillis = 3000L, endMillis = 4000L)
        )

        val result = CalendarEventReminderSupport.matchEvents(
            events = events,
            searchTerms = listOf("下班后", "晚上"),
            includeDescription = false,
            reminderTemplate = ""
        ).getOrThrow()

        assertEquals(2, result.matchedEvents.size)
        assertEquals(listOf("下班后", "晚上"), result.matchedSearchTerms)
        assertEquals(listOf(0, 1), result.matchedSearchIndices)
        assertEquals(listOf("晚上拿快递", "买菜"), result.cleanedTitles)
        assertEquals(
            "找到 2 条下班后提醒：\n1. 晚上拿快递\n2. 买菜",
            result.matchedText
        )
    }

    @Test
    fun `renderReminderText supports placeholders and reports template errors`() {
        val context = CalendarEventReminderTemplateContext(
            count = 2,
            searchTerms = listOf("下班后", "晚上"),
            cleanedTitles = listOf("拿快递", "买菜")
        )

        assertEquals(
            "找到 2 条 下班后 后提醒：\n1. 拿快递\n2. 买菜",
            CalendarEventReminderSupport.renderReminderText(
                template = "找到 {count} 条 {search[0]} 后提醒：",
                context = context
            ).getOrThrow()
        )
        assertEquals(
            "搜索 下班后、晚上：拿快递、买菜\n1. 拿快递\n2. 买菜",
            CalendarEventReminderSupport.renderReminderText(
                template = "搜索 {search}：{matched}",
                context = context
            ).getOrThrow()
        )
        assertTrue(
            CalendarEventReminderSupport.renderReminderText("找到 {foo}", context).isFailure
        )
        assertTrue(
            CalendarEventReminderSupport.renderReminderText("找到 {search[2]}", context).isFailure
        )
        assertTrue(
            CalendarEventReminderSupport.renderReminderText("找到 {search[x]}", context).isFailure
        )
    }
}
