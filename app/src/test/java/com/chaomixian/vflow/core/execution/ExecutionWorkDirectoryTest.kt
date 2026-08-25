package com.chaomixian.vflow.core.execution

import org.junit.Assert.assertEquals
import org.junit.Test
import java.io.File
import java.util.UUID

class ExecutionWorkDirectoryTest {

    @Test
    fun workDirectoryUsesTrustedTokenDirectlyUnderTempRoot() {
        val tempRoot = File("build/execution-temp").canonicalFile
        val executionToken = UUID.fromString("12345678-1234-1234-1234-123456789abc")

        val workDir = createExecutionWorkDir(tempRoot, executionToken)

        assertEquals(tempRoot, workDir.canonicalFile.parentFile)
        assertEquals("exec_$executionToken", workDir.name)
    }
}
