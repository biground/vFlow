package com.chaomixian.vflow.core.workflow.module.network

import com.chaomixian.vflow.core.workflow.model.ActionStep
import com.google.gson.JsonParser
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FeishuGetMessageHistoryModuleTest {

    @Test
    fun `sort type defaults to descending`() {
        val module = FeishuGetMessageHistoryModule()

        val sortTypeInput = module.getInputs().first { it.id == "sort_type" }

        assertEquals("ByCreateTimeDesc", sortTypeInput.defaultValue)
    }

    @Test
    fun `validate resolved request rejects time range for thread`() {
        val module = FeishuGetMessageHistoryModule()

        val error = module.validateResolvedRequest(
            containerIdType = "thread",
            containerId = "omt_xxx",
            startTime = "1710000000",
            endTime = "",
            sortType = "ByCreateTimeAsc",
            pageSize = 20
        )

        assertEquals("thread 模式暂不支持按时间范围查询，请清空开始时间和结束时间", error)
    }

    @Test
    fun `validate accepts exact integer page sizes`() {
        val module = FeishuGetMessageHistoryModule()

        listOf<Number>(20, 20.0).forEach { pageSize ->
            val result = module.validatePageSize(pageSize)

            assertTrue("pageSize=$pageSize", result.isValid)
        }
    }

    @Test
    fun `validate rejects fractional Number page size`() {
        val result = FeishuGetMessageHistoryModule().validatePageSize(20.5)

        assertFalse(result.isValid)
        assertEquals("分页大小必须在 1 到 50 之间", result.errorMessage)
    }

    @Test
    fun `validate rejects fractional numeric text page size`() {
        val result = FeishuGetMessageHistoryModule().validatePageSize("20.5")

        assertFalse(result.isValid)
        assertEquals("分页大小必须在 1 到 50 之间", result.errorMessage)
    }

    private fun FeishuGetMessageHistoryModule.validatePageSize(pageSize: Any) =
        validate(
            ActionStep(
                moduleId = id,
                parameters = mapOf(
                    "container_id" to "oc_123",
                    "page_size" to pageSize
                )
            ),
            emptyList()
        )

    @Test
    fun `parser extracts text content for text message`() {
        val items = JsonParser.parseString(
            """
            [
              {
                "message_id": "om_123",
                "msg_type": "text",
                "chat_id": "oc_123",
                "body": {
                  "content": "{\"text\":\"hello world\"}"
                },
                "mentions": [
                  {
                    "key": "@_user_1",
                    "id": "ou_123",
                    "name": "Tom"
                  }
                ]
              }
            ]
            """.trimIndent()
        ).asJsonArray

        val parsed = FeishuMessageHistoryParser.parseItems(items)
        val first = parsed.first()
        val body = first["body"] as Map<*, *>
        val content = body["parsed_content"] as Map<*, *>

        assertEquals("hello world", first["text"])
        assertEquals("hello world", body["text"])
        assertEquals("hello world", content["text"])
        assertEquals("hello world", FeishuMessageHistoryParser.extractMessageText(first))
        assertTrue((first["mentions"] as List<*>).isNotEmpty())
    }
}
