package com.chaomixian.vflow.core.workflow.module.triggers

import org.junit.Assert.assertEquals
import org.junit.Test

class PressureTriggerPreferencesTest {

    @Test
    fun `normalize clamps pressure threshold to minimum`() {
        assertEquals(
            PressureTriggerPreferences.MIN_THRESHOLD_HPA,
            PressureTriggerPreferences.normalizeThresholdHpa(0.01f),
            0.0001f
        )
    }

    @Test
    fun `normalize clamps pressure threshold to maximum`() {
        assertEquals(
            PressureTriggerPreferences.MAX_THRESHOLD_HPA,
            PressureTriggerPreferences.normalizeThresholdHpa(6.25f),
            0.0001f
        )
    }

    @Test
    fun `normalize keeps pressure threshold in range`() {
        assertEquals(
            0.42f,
            PressureTriggerPreferences.normalizeThresholdHpa(0.42f),
            0.0001f
        )
    }
}
