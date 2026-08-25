package com.chaomixian.vflow.core.execution

import com.chaomixian.vflow.core.types.complex.VFile
import com.chaomixian.vflow.core.types.complex.VImage
import org.junit.Assert.assertSame
import org.junit.Test

class LuaComplexTypeBridgeTest {

    @Test
    fun `image keeps its type across the Lua boundary`() {
        val image = VImage("content://example/image/1")

        val roundTrip = LuaValueConverter.coerceToKotlin(
            LuaValueConverter.coerceToLua(image)
        )

        assertSame(image, roundTrip)
    }

    @Test
    fun `file keeps its type across the Lua boundary`() {
        val file = VFile("content://example/file/1", "text/plain")

        val roundTrip = LuaValueConverter.coerceToKotlin(
            LuaValueConverter.coerceToLua(file)
        )

        assertSame(file, roundTrip)
    }
}
