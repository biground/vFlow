package com.chaomixian.vflow.core.workflow.module.data

import android.content.ContextWrapper
import com.chaomixian.vflow.core.execution.ExecutionContext
import com.chaomixian.vflow.core.execution.ExecutionServices
import com.chaomixian.vflow.core.module.ExecutionResult
import com.chaomixian.vflow.core.types.basic.VString
import com.chaomixian.vflow.core.types.VObjectFactory
import com.chaomixian.vflow.core.types.basic.VNumber
import com.chaomixian.vflow.core.workflow.model.ActionStep
import java.io.File
import java.util.Date
import java.util.Locale
import java.util.Stack
import java.util.TimeZone
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class GetCurrentTimeModuleTest {

    @Test
    fun execute_exposesTimestampSecondsOutput() = runBlocking {
        val module = GetCurrentTimeModule()
        val context = createContext("timestamp_seconds", "")

        val result = module.execute(context) { }

        assertTrue(result is ExecutionResult.Success)
        val outputs = (result as ExecutionResult.Success).outputs
        val timestampMillis = (outputs["timestamp"] as VNumber).raw.toLong()
        val timestampSeconds = (outputs["timestamp_seconds"] as VNumber).raw.toLong()
        val timeString = (outputs["time"] as VString).raw

        assertEquals(timestampMillis / 1000, timestampSeconds)
        assertEquals(timestampSeconds.toString(), timeString)
    }

    @Test
    fun validate_rejectsUnknownTimezoneInsteadOfFallingBackToGmt() {
        val result = GetCurrentTimeModule().validate(
            ActionStep(
                moduleId = "vflow.data.get_current_time",
                parameters = mapOf("timezone" to "Asia/Shanghi")
            ),
            emptyList()
        )

        assertFalse(result.isValid)
    }

    @Test
    fun execute_rejectsUnknownTimezoneInsteadOfReturningGmtTime() = runBlocking {
        val result = GetCurrentTimeModule().execute(
            createContext("datetime", "Asia/Shanghi")
        ) { }

        assertTrue(result is ExecutionResult.Failure)
    }

    @Test
    fun validate_acceptsSupportedTimezoneForms() {
        listOf("Asia/Shanghai", "UTC", "GMT", "GMT+08:00", "PST", "+08:00").forEach { timezone ->
            val result = GetCurrentTimeModule().validate(
                ActionStep(
                    moduleId = "vflow.data.get_current_time",
                    parameters = mapOf("timezone" to timezone)
                ),
                emptyList()
            )

            assertTrue("Expected supported timezone: $timezone", result.isValid)
        }
    }

    @Test
    fun iso8601_includesSelectedTimezoneOffset() {
        assertEquals(
            "1970-01-01T08:00:00.000+08:00",
            formatIso8601Time(
                Date(0),
                TimeZone.getTimeZone("Asia/Shanghai"),
                Locale.US
            )
        )
    }

    @Test
    fun weekdayName_usesSelectedTimezone() {
        assertEquals(
            "Wednesday",
            formatWeekdayName(
                Date(0),
                TimeZone.getTimeZone("America/Los_Angeles"),
                Locale.US
            )
        )
    }

    private fun createContext(format: String, timezone: String) = ExecutionContext(
        applicationContext = ContextWrapper(null),
        variables = mutableMapOf(
            "format" to VObjectFactory.from(format),
            "timezone" to VObjectFactory.from(timezone)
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
}
