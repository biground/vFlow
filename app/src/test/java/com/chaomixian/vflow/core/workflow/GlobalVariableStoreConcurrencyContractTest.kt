package com.chaomixian.vflow.core.workflow

import org.junit.Assert.assertTrue
import org.junit.Test
import java.lang.reflect.Modifier

class GlobalVariableStoreConcurrencyContractTest {

    @Test
    fun `snapshot mutators share the store monitor`() {
        listOf("put", "remove", "replaceAll").forEach { methodName ->
            val method = GlobalVariableStore::class.java.declaredMethods.single {
                it.name == methodName
            }

            assertTrue(
                "$methodName must serialize its read-modify-write sequence",
                Modifier.isSynchronized(method.modifiers)
            )
        }
    }
}
