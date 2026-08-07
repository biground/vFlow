package com.chaomixian.vflow.core.workflow.module.interaction

import com.chaomixian.vflow.ui.overlay.AgentOverlayStoppedException
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertSame
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test

class AgentModuleTest {

    @Test
    fun `parse agent tool arguments preserves nested json structure`() {
        val parsed = parseAgentToolArguments(
            """
            {
              "x": 123,
              "enabled": true,
              "target": "搜索",
              "payload": {
                "items": [1, "two", false],
                "position": {
                  "left": 0.1,
                  "top": 0.2
                }
              }
            }
            """.trimIndent()
        )

        assertEquals(123, (parsed["x"] as Number).toInt())
        assertEquals(true, parsed["enabled"])
        assertEquals("搜索", parsed["target"])

        val payload = parsed["payload"] as Map<*, *>
        val items = payload["items"] as List<*>
        val position = payload["position"] as Map<*, *>

        assertEquals(1, (items[0] as Number).toInt())
        assertEquals("two", items[1])
        assertEquals(false, items[2])
        assertEquals(0.1, (position["left"] as Number).toDouble(), 0.0)
        assertEquals(0.2, (position["top"] as Number).toDouble(), 0.0)
    }

    @Test
    fun `parse agent tool arguments returns empty map for invalid json`() {
        assertTrue(parseAgentToolArguments("not-json").isEmpty())
        assertTrue(parseAgentToolArguments("[1,2,3]").isEmpty())
    }

    @Test
    fun `parse agent tool arguments preserves null values`() {
        val parsed = parseAgentToolArguments(
            """
            {
              "result": null,
              "success": false
            }
            """.trimIndent()
        )

        assertTrue(parsed.containsKey("result"))
        assertEquals(null, parsed["result"])
        assertEquals(false, parsed["success"])
    }

    @Test
    fun `agent defaults target the selected provider`() {
        val defaults = AgentModule().getInputs().associate { it.id to it.defaultValue }

        assertEquals("bigmodel", defaults["provider"])
        assertEquals("https://open.bigmodel.cn/api/paas/v4", defaults["base_url"])
        assertEquals("glm-4.6v-flash", defaults["model"])
    }

    @Test
    fun `agent cancellation is rethrown unchanged`() {
        val cancellation = kotlinx.coroutines.CancellationException("stop")

        val thrown = assertThrows(kotlinx.coroutines.CancellationException::class.java) {
            rethrowAgentCancellation(cancellation)
        }

        assertSame(cancellation, thrown)
    }

    @Test
    fun `ordinary agent exception is not rethrown`() {
        rethrowAgentCancellation(IllegalStateException("tool failed"))
    }

    @Test
    fun `overlay stop uses a non-coroutine signal`() {
        val error: Exception = AgentOverlayStoppedException()

        assertFalse(error is kotlinx.coroutines.CancellationException)
        assertEquals("用户手动停止了任务", error.message)
    }
}
