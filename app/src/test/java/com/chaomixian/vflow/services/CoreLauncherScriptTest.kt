package com.chaomixian.vflow.services

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test
import java.nio.file.Files

class CoreLauncherScriptTest {

    @Test
    fun selfDeletingScript_runsCommandAfterRemovingItsOwnPath() {
        val tempDir = Files.createTempDirectory("vflow-core-launcher-test")
        try {
            val script = tempDir.resolve("launch script.sh")
            val marker = tempDir.resolve("started")
            val command = "printf started > '${marker.toString().replace("'", "'\\''")}'"
            script.toFile().writeText(buildSelfDeletingShellScript(command))

            val process = ProcessBuilder("sh", script.toString())
                .redirectErrorStream(true)
                .start()
            val output = process.inputStream.bufferedReader().use { it.readText() }

            assertEquals(output, 0, process.waitFor())
            assertEquals("started", marker.toFile().readText())
            assertFalse(Files.exists(script))
        } finally {
            tempDir.toFile().deleteRecursively()
        }
    }
}
