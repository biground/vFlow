package com.chaomixian.vflow.core.workflow.module.scripted

import com.chaomixian.vflow.core.types.complex.VFile
import com.chaomixian.vflow.core.types.complex.VImage
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Test

class ScriptedModuleOutputTypeTest {

    @Test
    fun `image output keeps an existing image object`() {
        val image = VImage("content://example/image/1")

        assertSame(image, wrapScriptedModuleOutput(image, "image"))
    }

    @Test
    fun `image output wraps a returned URI`() {
        assertEquals(
            VImage("content://example/image/1"),
            wrapScriptedModuleOutput("content://example/image/1", "image")
        )
    }

    @Test
    fun `file output keeps an existing file object`() {
        val file = VFile("content://example/file/1", "text/plain")

        assertSame(file, wrapScriptedModuleOutput(file, "file"))
    }

    @Test
    fun `file output wraps a returned URI`() {
        assertEquals(
            VFile("content://example/file/1"),
            wrapScriptedModuleOutput("content://example/file/1", "file")
        )
    }
}
