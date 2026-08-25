package com.chaomixian.vflow.core.workflow.module.boundary

import com.chaomixian.vflow.core.workflow.module.ui.rethrowUiSessionCancellation
import kotlinx.coroutines.CancellationException
import org.junit.Assert.assertSame
import org.junit.Assert.assertThrows
import org.junit.Test

class UiSessionBusCancellationTest {

    @Test
    fun uiEventWaitCancellationPolicy_rethrowsOriginalCancellation() {
        val cancellation = CancellationException("workflow stopped")

        val thrown = assertThrows(CancellationException::class.java) {
            rethrowUiSessionCancellation(cancellation)
        }

        assertSame(cancellation, thrown)
    }
}
