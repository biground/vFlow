package com.chaomixian.vflow.core.workflow.module.scripted

import com.google.gson.Gson
import java.nio.file.Files
import org.junit.Assert.assertSame
import org.junit.Assert.assertThrows
import org.junit.Test

class ModuleInstallPreflightTest {

    @Test
    fun `invalid manifest is rejected before an install session is created`() {
        val root = Files.createTempDirectory("vflow-module-preflight").toFile()
        try {
            val manifest = Gson().fromJson(
                """{
                    "id":"user.invalid",
                    "name":"Invalid",
                    "description":"Invalid module",
                    "inputs":[null]
                }""".trimIndent(),
                ModuleManifest::class.java
            )

            assertThrows(Exception::class.java) {
                createValidatedInstallSession(
                    manifest = manifest,
                    scriptContent = "return {}",
                    moduleRoot = root.resolve("source"),
                    stagingDir = root.resolve("staging"),
                    modulesDir = root.resolve("modules")
                )
            }
        } finally {
            root.deleteRecursively()
        }
    }

    @Test
    fun `valid manifest keeps the prepared session paths`() {
        val root = Files.createTempDirectory("vflow-module-preflight").toFile()
        try {
            val manifest = ModuleManifest("user.valid", "Valid", "Valid module")
            val moduleRoot = root.resolve("source")
            val stagingDir = root.resolve("staging")

            val session = createValidatedInstallSession(
                manifest = manifest,
                scriptContent = "return {}",
                moduleRoot = moduleRoot,
                stagingDir = stagingDir,
                modulesDir = root.resolve("modules")
            )

            assertSame(manifest, session.manifest)
            assertSame(moduleRoot, session.tempDir)
            assertSame(stagingDir, session.stagingDir)
        } finally {
            root.deleteRecursively()
        }
    }
}
