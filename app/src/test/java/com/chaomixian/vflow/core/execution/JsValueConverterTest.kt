package com.chaomixian.vflow.core.execution

import org.junit.Assert.assertEquals
import org.junit.Test
import org.mozilla.javascript.Context
import org.mozilla.javascript.NativeArray

class JsValueConverterTest {

    @Test
    fun `iterable conversion traverses its source once`() {
        var iteratorCalls = 0
        val values = Iterable {
            iteratorCalls++
            listOf("alpha", "beta").iterator()
        }
        val context = Context.enter()

        try {
            val scope = context.initStandardObjects()
            val result = JsValueConverter.coerceToJs(context, scope, values) as NativeArray

            assertEquals(1, iteratorCalls)
            assertEquals(2L, result.length)
            assertEquals("alpha", result.get(0, result))
            assertEquals("beta", result.get(1, result))
        } finally {
            Context.exit()
        }
    }
}
