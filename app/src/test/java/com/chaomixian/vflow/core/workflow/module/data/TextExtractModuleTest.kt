package com.chaomixian.vflow.core.workflow.module.data

import android.content.ContextWrapper
import com.chaomixian.vflow.core.execution.ExecutionContext
import com.chaomixian.vflow.core.execution.ExecutionServices
import com.chaomixian.vflow.core.module.ExecutionResult
import com.chaomixian.vflow.core.types.VObjectFactory
import com.chaomixian.vflow.core.types.basic.VString
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import java.util.Stack

class TextExtractModuleTest {

    @Test
    fun executeChar_clampsLargeCountWithoutOverflow() = runBlocking {
        val context = ExecutionContext(
            applicationContext = ContextWrapper(null),
            variables = mutableMapOf(
                "text" to VObjectFactory.from("abc"),
                "mode" to VObjectFactory.from("char"),
                "index" to VObjectFactory.from(1),
                "count" to VObjectFactory.from(Int.MAX_VALUE)
            ),
            magicVariables = mutableMapOf(),
            services = ExecutionServices(),
            allSteps = emptyList(),
            currentStepIndex = 0,
            stepOutputs = mutableMapOf(),
            loopStack = Stack(),
            namedVariables = mutableMapOf(),
            workDir = File("build/test-workdir")
        )

        val result = TextExtractModule().execute(context) { }

        assertTrue(result is ExecutionResult.Success)
        assertEquals("bc", ((result as ExecutionResult.Success).outputs["result"] as VString).raw)
    }
}
