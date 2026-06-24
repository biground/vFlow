package com.chaomixian.vflow.core.workflow.module.notification

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class NotificationTextExtractorTest {

    @Test
    fun `body text includes expanded notification text`() {
        val body = NotificationTextExtractor.buildBodyText(
            text = "考勤提醒",
            bigText = "钉钉提醒：下班打卡成功",
            subText = null,
            summaryText = null,
            textLines = null
        )

        assertTrue(body.contains("下班打卡"))
    }

    @Test
    fun `body text includes messaging style text lines`() {
        val body = NotificationTextExtractor.buildBodyText(
            text = null,
            bigText = null,
            subText = null,
            summaryText = null,
            textLines = arrayOf("考勤助手", "请完成下班打卡")
        )

        assertTrue(body.contains("下班打卡"))
    }

    @Test
    fun `body text removes duplicate fields while preserving order`() {
        val body = NotificationTextExtractor.buildBodyText(
            text = "请完成下班打卡",
            bigText = "请完成下班打卡",
            subText = "钉钉",
            summaryText = "钉钉",
            textLines = arrayOf("请完成下班打卡", "已进入考勤范围")
        )

        assertEquals("请完成下班打卡\n钉钉\n已进入考勤范围", body)
    }

    @Test
    fun `diagnostic text includes source fields and match results`() {
        val diagnostic = NotificationTextExtractor.describeDiagnostic(
            packageName = "com.alibaba.android.rimet",
            title = "钉钉",
            content = "请完成下班打卡",
            rawFields = mapOf(
                "text" to "请完成下班打卡",
                "bigText" to null,
                "textLines" to listOf("考勤助手", "请完成下班打卡")
            ),
            appMatches = true,
            titleMatches = true,
            contentMatches = true
        )

        assertTrue(diagnostic.contains("package=com.alibaba.android.rimet"))
        assertTrue(diagnostic.contains("content=请完成下班打卡"))
        assertTrue(diagnostic.contains("textLines=[考勤助手, 请完成下班打卡]"))
        assertTrue(diagnostic.contains("contentMatches=true"))
    }
}
