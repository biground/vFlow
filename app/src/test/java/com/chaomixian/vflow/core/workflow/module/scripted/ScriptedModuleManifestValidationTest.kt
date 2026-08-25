package com.chaomixian.vflow.core.workflow.module.scripted

import com.google.gson.Gson
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test

class ScriptedModuleManifestValidationTest {
    private val gson = Gson()

    @Test
    fun `null input entry is rejected before registration`() {
        assertThrows(Exception::class.java) {
            createValidatedScriptedModule(manifestWith("\"inputs\":[null]"), "return {}")
        }
    }

    @Test
    fun `null output entry is rejected before registration`() {
        assertThrows(Exception::class.java) {
            createValidatedScriptedModule(manifestWith("\"outputs\":[null]"), "return {}")
        }
    }

    @Test
    fun `null permission entry is rejected before registration`() {
        assertThrows(Exception::class.java) {
            createValidatedScriptedModule(manifestWith("\"permissions\":[null]"), "return {}")
        }
    }

    @Test
    fun `missing optional lists remain valid`() {
        val module = createValidatedScriptedModule(manifestWith(null), "return {}")

        assertEquals("user.valid", module.id)
        assertEquals("用户脚本", module.metadata.category)
        assertEquals("Unknown", module.author)
        assertEquals("Unknown", module.version)
        assertTrue(module.getInputs().isEmpty())
        assertTrue(module.getOutputs().isEmpty())
        assertTrue(module.requiredPermissions.isEmpty())
    }

    private fun manifestWith(field: String?): ModuleManifest {
        val optionalField = field?.let { ",$it" }.orEmpty()
        return gson.fromJson(
            """{
                "id":"user.valid",
                "name":"Valid",
                "description":"Valid module"$optionalField
            }""".trimIndent(),
            ModuleManifest::class.java
        )
    }
}
