package com.chaomixian.vflow.core.workflow.module.scripted

import java.io.IOException
import java.nio.file.Files
import org.junit.Assert.assertFalse
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test

class ModuleCommitContractTest {

    @Test
    fun `missing source fails before deleting existing target`() {
        val root = Files.createTempDirectory("vflow-module-commit").toFile()
        try {
            val missingSource = root.resolve("missing-source")
            val target = root.resolve("installed").apply { mkdirs() }
            val existingFile = target.resolve("existing.lua").apply { writeText("old") }

            assertThrows(IOException::class.java) {
                installModuleFiles(missingSource, target)
            }

            assertTrue(existingFile.exists())
        } finally {
            root.deleteRecursively()
        }
    }

    @Test
    fun `incomplete module directory is not reported as loaded`() {
        val moduleDir = Files.createTempDirectory("vflow-module-incomplete").toFile()
        try {
            assertFalse(ModuleManager.loadSingleModule(moduleDir))
        } finally {
            moduleDir.deleteRecursively()
        }
    }
}
