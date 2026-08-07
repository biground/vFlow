package com.chaomixian.vflow.core.workflow.module.boundary

import com.chaomixian.vflow.core.workflow.module.ui.UiSessionBus
import com.chaomixian.vflow.core.workflow.module.ui.UiEvent
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.concurrent.ConcurrentHashMap

class UiSessionBusLifecycleTest {

    @Test
    fun notifyClosed_doesNotRecreateUnregisteredSession() {
        val sessionId = "already-unregistered"
        UiSessionBus.registerSession(sessionId)
        UiSessionBus.unregisterSession(sessionId)

        UiSessionBus.notifyClosed(sessionId)

        try {
            assertFalse(activeSessions().containsKey(sessionId))
        } finally {
            UiSessionBus.unregisterSession(sessionId)
        }
    }

    @Test
    fun closeSession_publishesClosedEventAndMarksSessionInactive() = runBlocking {
        val sessionId = "active-session"
        UiSessionBus.registerSession(sessionId)
        val event = async(start = CoroutineStart.UNDISPATCHED) {
            sessionEventFlows()[sessionId]!!.first()
        }

        try {
            UiSessionBus.closeSession(sessionId, mapOf("field" to "value"))
            val closedEvent = withTimeout(1_000) { event.await() }

            assertEquals("closed", closedEvent.type)
            assertEquals(sessionId, closedEvent.sessionId)
            assertEquals("value", closedEvent.allComponentValues["field"])
            assertTrue(UiSessionBus.isSessionClosed(sessionId))
        } finally {
            event.cancel()
            UiSessionBus.unregisterSession(sessionId)
        }
    }

    @Test
    fun synchronousEvent_isQueuedBeforeFollowingClose() = runBlocking {
        val sessionId = "back-pressed-session"
        UiSessionBus.registerSession(sessionId)
        val events = async(start = CoroutineStart.UNDISPATCHED) {
            sessionEventFlows()[sessionId]!!.take(2).toList()
        }

        try {
            assertTrue(
                UiSessionBus.tryEmitEvent(
                    UiEvent(sessionId, "system", "back_pressed", null, emptyMap())
                )
            )
            UiSessionBus.closeSession(sessionId, emptyMap())

            assertEquals(
                listOf("back_pressed", "closed"),
                withTimeout(1_000) { events.await() }.map(UiEvent::type)
            )
        } finally {
            events.cancel()
            UiSessionBus.unregisterSession(sessionId)
        }
    }

    @Suppress("UNCHECKED_CAST")
    private fun activeSessions(): ConcurrentHashMap<String, Boolean> {
        val field = UiSessionBus::class.java.getDeclaredField("activeSessions")
        field.isAccessible = true
        return field.get(UiSessionBus) as ConcurrentHashMap<String, Boolean>
    }

    @Suppress("UNCHECKED_CAST")
    private fun sessionEventFlows(): ConcurrentHashMap<String, MutableSharedFlow<UiEvent>> {
        val field = UiSessionBus::class.java.getDeclaredField("sessionEventFlows")
        field.isAccessible = true
        return field.get(UiSessionBus) as ConcurrentHashMap<String, MutableSharedFlow<UiEvent>>
    }
}
