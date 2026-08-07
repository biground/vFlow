package com.chaomixian.vflow.core.execution

import com.chaomixian.vflow.core.types.basic.VString
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.luaj.vm2.LuaValue

class LuaProxyTablesTest {

    @Test
    fun `map proxy stops scanning after the successor key`() {
        val backingMap = CountingKeysMap(
            linkedMapOf<String, Any?>(
                "alpha" to 1,
                "beta" to 2,
                "gamma" to 3,
                "delta" to 4
            )
        )

        val result = MapProxy(backingMap).next(LuaValue.valueOf("alpha"))

        assertEquals("beta", result.arg1().tojstring())
        assertEquals(2, result.arg(2).toint())
        assertEquals(2, backingMap.visitedKeys)
    }

    @Test
    fun `proxy iteration keeps first last and unknown key behavior`() {
        val anyProxy = MapProxy(linkedMapOf("alpha" to "A", "beta" to "B"))
        val objectProxy = VObjectMapProxy(
            linkedMapOf("alpha" to VString("A"), "beta" to VString("B"))
        )

        assertEquals("alpha", anyProxy.next(LuaValue.NIL).arg1().tojstring())
        assertTrue(anyProxy.next(LuaValue.valueOf("beta")).arg1().isnil())
        assertEquals("alpha", anyProxy.next(LuaValue.valueOf("missing")).arg1().tojstring())

        assertEquals("beta", objectProxy.next(LuaValue.valueOf("alpha")).arg1().tojstring())
        assertEquals("B", objectProxy.next(LuaValue.valueOf("alpha")).arg(2).tojstring())
    }

    private class CountingKeysMap<V>(
        private val backingMap: LinkedHashMap<String, V>
    ) : MutableMap<String, V> by backingMap {
        var visitedKeys: Int = 0
            private set

        override val keys: MutableSet<String>
            get() = object : AbstractMutableSet<String>() {
                override val size: Int
                    get() = backingMap.size

                override fun iterator(): MutableIterator<String> {
                    val iterator = backingMap.keys.iterator()
                    return object : MutableIterator<String> {
                        override fun hasNext(): Boolean = iterator.hasNext()

                        override fun next(): String {
                            visitedKeys++
                            return iterator.next()
                        }

                        override fun remove() = iterator.remove()
                    }
                }

                override fun add(element: String): Boolean =
                    throw UnsupportedOperationException()
            }
    }
}
