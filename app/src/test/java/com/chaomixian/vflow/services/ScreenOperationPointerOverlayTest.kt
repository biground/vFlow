package com.chaomixian.vflow.services

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ScreenOperationPointerOverlayTest {

    @Test
    fun `cancelled animation skips completion action`() {
        var completed = false

        runIfAnimationCompleted(wasCancelled = true) { completed = true }

        assertFalse(completed)
    }

    @Test
    fun `naturally ended animation runs completion action`() {
        var completed = false

        runIfAnimationCompleted(wasCancelled = false) { completed = true }

        assertTrue(completed)
    }
}
