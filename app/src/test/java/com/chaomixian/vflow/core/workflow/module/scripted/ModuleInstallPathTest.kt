package com.chaomixian.vflow.core.workflow.module.scripted

import java.nio.file.Files
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class ModuleInstallPathTest {

    @Test
    fun `valid module id resolves to direct child`() {
        val modulesDir = Files.createTempDirectory("vflow-modules").toFile()
        try {
            assertEquals(
                modulesDir.resolve("user.example").canonicalFile,
                resolveModuleDirectory(modulesDir, "user.example")
            )
        } finally {
            modulesDir.deleteRecursively()
        }
    }

    @Test
    fun `traversal module id is rejected`() {
        val modulesDir = Files.createTempDirectory("vflow-modules").toFile()
        try {
            assertThrows(IllegalArgumentException::class.java) {
                resolveModuleDirectory(modulesDir, "../backups")
            }
        } finally {
            modulesDir.deleteRecursively()
        }
    }
}
