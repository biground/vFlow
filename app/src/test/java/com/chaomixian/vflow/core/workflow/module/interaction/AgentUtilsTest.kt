package com.chaomixian.vflow.core.workflow.module.interaction

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class AgentUtilsTest {

    @Test
    fun `successful jpeg compression passes the screenshot boundary`() {
        requireSuccessfulAgentScreenshotCompression(true)
    }

    @Test
    fun `failed jpeg compression aborts screenshot publication`() {
        val error = assertThrows(IllegalStateException::class.java) {
            requireSuccessfulAgentScreenshotCompression(false)
        }

        assertEquals("JPEG 图像编码失败。", error.message)
    }
}
