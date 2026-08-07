package com.chaomixian.vflow.core.execution

import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test
import java.util.Collections

class RegisteredCoroutineLauncherTest {

    @Test
    fun `registration happens before a fast coroutine body starts`() = runBlocking {
        val events = Collections.synchronizedList(mutableListOf<String>())

        val job = launchRegistered(
            register = { events += "registered" }
        ) {
            events += "started"
        }
        job.join()

        assertEquals(listOf("registered", "started"), events)
    }
}
