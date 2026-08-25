package com.chaomixian.vflow.core.execution

import org.junit.Assert.assertTrue
import org.junit.Test
import java.lang.reflect.Modifier

class WorkflowExecutorConcurrencyContractTest {

    @Test
    fun `execute serializes reentry decision through instance registration`() {
        val executeMethod = WorkflowExecutor::class.java.declaredMethods.single { method ->
            method.name == "execute"
        }

        assertTrue(
            "execute must synchronize the reentry check and instance registration",
            Modifier.isSynchronized(executeMethod.modifiers)
        )
    }
}
