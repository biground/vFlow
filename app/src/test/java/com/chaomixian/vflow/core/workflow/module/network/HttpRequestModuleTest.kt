package com.chaomixian.vflow.core.workflow.module.network

import android.content.ContextWrapper
import com.chaomixian.vflow.core.execution.ExecutionContext
import com.chaomixian.vflow.core.execution.ExecutionServices
import okhttp3.RequestBody
import okio.Buffer
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Test
import java.io.File
import java.lang.reflect.InvocationTargetException
import java.util.Stack

class HttpRequestModuleTest {

    @Test
    fun `createRequestBody builds json body for internal body type`() {
        val module = HttpRequestModule()
        val context = createExecutionContext()
        val bodyData = linkedMapOf("message" to "hello")

        val internalBody = module.invokeCreateRequestBody(context, "json", bodyData)

        assertJsonRequestBody(internalBody)
    }

    @Test
    fun `file body without an image fails instead of becoming an empty request`() {
        val module = HttpRequestModule()
        val context = createExecutionContext()

        assertThrows(IllegalStateException::class.java) {
            module.invokeCreateRequestBody(context, "file", "")
        }
    }

    @Test
    fun `none body remains absent for the caller empty-body fallback`() {
        val module = HttpRequestModule()
        val context = createExecutionContext()

        assertNull(module.invokeCreateRequestBody(context, "none", ""))
    }

    private fun createExecutionContext(): ExecutionContext {
        return ExecutionContext(
            applicationContext = ContextWrapper(null),
            variables = mutableMapOf(),
            magicVariables = mutableMapOf(),
            services = ExecutionServices(),
            allSteps = emptyList(),
            currentStepIndex = 0,
            stepOutputs = mutableMapOf(),
            loopStack = Stack(),
            namedVariables = mutableMapOf(),
            workDir = File("build/test-workdir")
        )
    }

    private fun HttpRequestModule.invokeCreateRequestBody(
        context: ExecutionContext,
        bodyType: String,
        bodyData: Any?
    ): RequestBody? {
        val method = javaClass.getDeclaredMethod(
            "createRequestBody",
            ExecutionContext::class.java,
            String::class.java,
            Any::class.java
        )
        method.isAccessible = true
        return try {
            method.invoke(this, context, bodyType, bodyData) as RequestBody?
        } catch (error: InvocationTargetException) {
            throw error.cause ?: error
        }
    }

    private fun assertJsonRequestBody(body: RequestBody?) {
        assertNotNull(body)
        assertEquals("application/json; charset=utf-8", body?.contentType().toString())

        val buffer = Buffer()
        body!!.writeTo(buffer)
        assertEquals("{\"message\":\"hello\"}", buffer.readUtf8())
    }
}
