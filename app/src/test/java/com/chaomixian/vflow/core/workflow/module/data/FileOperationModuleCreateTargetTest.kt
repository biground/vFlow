package com.chaomixian.vflow.core.workflow.module.data

import java.io.File
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class FileOperationModuleCreateTargetTest {

    private val directory = File("/tmp/vflow-selected")

    @Test
    fun `simple file name resolves directly below selected directory`() {
        assertEquals(
            File(directory, "notes.txt").absolutePath,
            resolveFileCreationTarget(directory, "notes.txt")?.absolutePath
        )
    }

    @Test
    fun `path-like file names are rejected`() {
        listOf("../escape.txt", "nested/inside.txt", "/tmp/absolute.txt", ".", "..").forEach { fileName ->
            assertNull(fileName, resolveFileCreationTarget(directory, fileName))
        }
    }
}
