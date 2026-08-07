package com.chaomixian.vflow.core.workflow.module.data

import org.junit.Assert.assertEquals
import org.junit.Test

class FileOperationModuleBufferSizeTest {

    @Test
    fun `read buffer size stays within its declared bounds`() {
        assertEquals(8192, resolveFileReadBufferSize(null))
        assertEquals(1024, resolveFileReadBufferSize(-1))
        assertEquals(1024, resolveFileReadBufferSize(0))
        assertEquals(2048, resolveFileReadBufferSize(2048))
        assertEquals(65536, resolveFileReadBufferSize(Int.MAX_VALUE))
        assertEquals(65536, resolveFileReadBufferSize(Long.MAX_VALUE))
    }
}
