package com.chaomixian.vflow.core.workflow.module.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class FileOperationModuleShellReadTest {

    @Test
    fun `framed empty shell output remains an empty file payload`() {
        assertEquals("", extractShellFileReadPayload("__VFLOW_FILE_CONTENT__"))
    }

    @Test
    fun `framed shell output preserves its Base64 payload`() {
        assertEquals(
            "YWJj\nZA==",
            extractShellFileReadPayload("__VFLOW_FILE_CONTENT__YWJj\nZA==\n")
        )
    }

    @Test
    fun `generic shell success messages are not file payloads`() {
        assertNull(extractShellFileReadPayload("Success"))
        assertNull(extractShellFileReadPayload("Command executed successfully"))
    }
}
