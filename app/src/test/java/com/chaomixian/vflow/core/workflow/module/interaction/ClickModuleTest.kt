package com.chaomixian.vflow.core.workflow.module.interaction

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ClickModuleTest {

    @Test
    fun `gesture fallback requires non-empty node bounds`() {
        assertTrue(canGestureClickNodeBounds(10, 20, 30, 40))
        assertFalse(canGestureClickNodeBounds(0, 0, 0, 0))
        assertFalse(canGestureClickNodeBounds(10, 20, 10, 40))
        assertFalse(canGestureClickNodeBounds(10, 20, 30, 20))
    }
}
