package com.chaomixian.vflow.core.workflow.module.scripted

import com.chaomixian.vflow.core.types.VTypeRegistry
import com.google.gson.Gson
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test

class ModuleManifestTest {

    @Test
    fun `json output maps to registry type ids`() {
        assertEquals(
            VTypeRegistry.IMAGE.id,
            JsonOutput("result", "结果", "image").toOutputDefinition().typeName
        )
        assertEquals(
            VTypeRegistry.STRING.id,
            JsonOutput("result", "结果", "unknown").toOutputDefinition().typeName
        )
    }

    @Test
    fun `missing magic variable flag defaults to enabled`() {
        val input = Gson().fromJson(
            """{"id":"value","name":"Value","type":"string"}""",
            JsonInput::class.java
        ).toInputDefinition()

        assertTrue(input.acceptsMagicVariable)
        assertTrue(input.acceptsNamedVariable)
    }

    @Test
    fun `explicit false magic variable flag remains disabled`() {
        val input = Gson().fromJson(
            """{"id":"value","name":"Value","type":"string","magic_variable":false}""",
            JsonInput::class.java
        ).toInputDefinition()

        assertFalse(input.acceptsMagicVariable)
        assertFalse(input.acceptsNamedVariable)
    }

    @Test
    fun `enum input without options is rejected`() {
        val input = Gson().fromJson(
            """{"id":"mode","name":"Mode","type":"enum"}""",
            JsonInput::class.java
        )

        assertThrows(IllegalArgumentException::class.java) {
            input.toInputDefinition()
        }
    }

    @Test
    fun `null enum option is rejected`() {
        val input = Gson().fromJson(
            """{"id":"mode","name":"Mode","type":"enum","options":[null]}""",
            JsonInput::class.java
        )

        assertThrows(IllegalArgumentException::class.java) {
            input.toInputDefinition()
        }
    }

    @Test
    fun `valid enum options keep their order`() {
        val input = Gson().fromJson(
            """{"id":"mode","name":"Mode","type":"enum","options":["first","second"]}""",
            JsonInput::class.java
        ).toInputDefinition()

        assertEquals(listOf("first", "second"), input.options)
    }
}
