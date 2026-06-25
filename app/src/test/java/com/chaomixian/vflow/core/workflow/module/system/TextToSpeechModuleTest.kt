package com.chaomixian.vflow.core.workflow.module.system

import com.chaomixian.vflow.core.module.ParameterType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TextToSpeechModuleTest {

    @Test
    fun `execution mode input defaults to blocking mode`() {
        val input = TextToSpeechModule.EXECUTION_MODE_INPUT_DEFINITION

        assertEquals("executionMode", input.id)
        assertEquals(ParameterType.ENUM, input.staticType)
        assertEquals(TextToSpeechModule.EXECUTION_MODE_BLOCKING, input.defaultValue)
        assertEquals(
            listOf(
                TextToSpeechModule.EXECUTION_MODE_BLOCKING,
                TextToSpeechModule.EXECUTION_MODE_NON_BLOCKING,
            ),
            input.options
        )
        assertTrue(input.isFolded)
    }

    @Test
    fun `execution mode input normalizes legacy labels`() {
        val input = TextToSpeechModule.EXECUTION_MODE_INPUT_DEFINITION

        assertEquals(TextToSpeechModule.EXECUTION_MODE_BLOCKING, input.normalizeEnumValueOrNull("阻塞"))
        assertEquals(TextToSpeechModule.EXECUTION_MODE_BLOCKING, input.normalizeEnumValueOrNull("Blocking"))
        assertEquals(TextToSpeechModule.EXECUTION_MODE_NON_BLOCKING, input.normalizeEnumValueOrNull("非阻塞"))
        assertEquals(TextToSpeechModule.EXECUTION_MODE_NON_BLOCKING, input.normalizeEnumValueOrNull("Non-blocking"))
    }

    @Test
    fun `execution mode determines whether speech blocks workflow continuation`() {
        assertTrue(
            TextToSpeechModule.shouldAwaitCompletion(
                rawExecutionMode = TextToSpeechModule.EXECUTION_MODE_BLOCKING,
                legacyAwaitCompletion = false
            )
        )
        assertFalse(
            TextToSpeechModule.shouldAwaitCompletion(
                rawExecutionMode = TextToSpeechModule.EXECUTION_MODE_NON_BLOCKING,
                legacyAwaitCompletion = true
            )
        )
        assertFalse(
            TextToSpeechModule.shouldAwaitCompletion(
                rawExecutionMode = null,
                legacyAwaitCompletion = false
            )
        )
        assertTrue(
            TextToSpeechModule.shouldAwaitCompletion(
                rawExecutionMode = null,
                legacyAwaitCompletion = null
            )
        )
    }
}
