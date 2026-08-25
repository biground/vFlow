package com.chaomixian.vflow.core.workflow.module.scripted

import java.nio.file.Files
import org.junit.Assert.assertFalse
import org.junit.Assert.assertSame
import org.junit.Test

class ModuleInstallStagingTest {

    @Test
    fun `failed install removes the complete staging tree`() {
        val stagingDir = Files.createTempDirectory("vflow-module-staging").toFile()
        val nestedFile = stagingDir.resolve("wrapper/module/script.lua")
        requireNotNull(nestedFile.parentFile).mkdirs()
        nestedFile.writeText("return {}")
        val error = IllegalStateException("invalid module")

        val result: Result<Unit> = failedModuleInstall(stagingDir, error)

        assertSame(error, result.exceptionOrNull())
        assertFalse(stagingDir.exists())
    }

    @Test
    fun `discard install removes the complete staging tree`() {
        val stagingDir = Files.createTempDirectory("vflow-module-staging").toFile()
        val moduleDir = stagingDir.resolve("wrapper/module").apply { mkdirs() }
        moduleDir.resolve("script.lua").writeText("return {}")
        val session = ModuleManager.InstallSession(
            manifest = ModuleManifest(
                id = "user.example",
                name = "Example",
                description = "Example module"
            ),
            tempDir = moduleDir,
            stagingDir = stagingDir
        )

        ModuleManager.discardInstall(session)

        assertFalse(stagingDir.exists())
    }
}
