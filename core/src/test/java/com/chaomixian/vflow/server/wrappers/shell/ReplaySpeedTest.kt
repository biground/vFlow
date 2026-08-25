package com.chaomixian.vflow.server.wrappers.shell

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ReplaySpeedTest {

    @Test
    fun `only finite positive replay speeds are valid`() {
        assertTrue(isValidReplaySpeed(0.5f))
        assertTrue(isValidReplaySpeed(1.0f))
        assertFalse(isValidReplaySpeed(0.0f))
        assertFalse(isValidReplaySpeed(-1.0f))
        assertFalse(isValidReplaySpeed(Float.NaN))
        assertFalse(isValidReplaySpeed(Float.POSITIVE_INFINITY))
        assertFalse(isValidReplaySpeed(Float.NEGATIVE_INFINITY))
    }
}
