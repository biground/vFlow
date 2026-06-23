package com.chaomixian.vflow.core.workflow.module.triggers

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class PressureChangeDetectorTest {

    @Test
    fun `pressure decrease emits up direction`() {
        val detector = PressureChangeDetector(thresholdHpa = 0.35f, cooldownMillis = 30_000L)

        assertNull(detector.onPressureSample(1010.00f, nowMillis = 0L))
        val event = detector.onPressureSample(1009.60f, nowMillis = 1_000L)

        assertEquals(PressureChangeDirection.UP, event?.direction)
        assertEquals(1009.60f, event?.pressure ?: 0f, 0.0001f)
        assertEquals(-0.40f, event?.pressureDelta ?: 0f, 0.0001f)
    }

    @Test
    fun `pressure increase emits down direction`() {
        val detector = PressureChangeDetector(thresholdHpa = 0.35f, cooldownMillis = 30_000L)

        detector.onPressureSample(1010.00f, nowMillis = 0L)
        val event = detector.onPressureSample(1010.40f, nowMillis = 1_000L)

        assertEquals(PressureChangeDirection.DOWN, event?.direction)
        assertEquals(0.40f, event?.pressureDelta ?: 0f, 0.0001f)
    }

    @Test
    fun `cooldown suppresses repeated triggers`() {
        val detector = PressureChangeDetector(thresholdHpa = 0.35f, cooldownMillis = 30_000L)

        detector.onPressureSample(1010.00f, nowMillis = 0L)
        val first = detector.onPressureSample(1010.40f, nowMillis = 1_000L)
        val second = detector.onPressureSample(1010.80f, nowMillis = 5_000L)

        assertEquals(PressureChangeDirection.DOWN, first?.direction)
        assertNull(second)
    }

    @Test
    fun `baseline resets after trigger to avoid immediate duplicate`() {
        val detector = PressureChangeDetector(thresholdHpa = 0.35f, cooldownMillis = 0L)

        detector.onPressureSample(1010.00f, nowMillis = 0L)
        val first = detector.onPressureSample(1010.40f, nowMillis = 1_000L)
        val second = detector.onPressureSample(1010.50f, nowMillis = 2_000L)

        assertEquals(PressureChangeDirection.DOWN, first?.direction)
        assertNull(second)
    }
}
