package com.chaomixian.vflow.server

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ProcessProbeTest {

    @Test
    fun `pidof match skips process list fallback`() {
        val commands = mutableListOf<List<String>>()

        val alive = isProcessAlive("com.example.app") { command ->
            commands += command
            ProcessCommandResult(exitCode = 0, output = "1234")
        }

        assertTrue(alive)
        assertEquals(listOf(listOf("pidof", "-s", "com.example.app")), commands)
    }

    @Test
    fun `process list is checked when pidof is unavailable`() {
        val commands = mutableListOf<List<String>>()

        val alive = isProcessAlive("com.example.app") { command ->
            commands += command
            when (command.first()) {
                "pidof" -> ProcessCommandResult(exitCode = 127, output = "")
                else -> ProcessCommandResult(exitCode = 0, output = "u0_a123 1234 com.example.app")
            }
        }

        assertTrue(alive)
        assertEquals(
            listOf(
                listOf("pidof", "-s", "com.example.app"),
                listOf("ps")
            ),
            commands
        )
    }
}
