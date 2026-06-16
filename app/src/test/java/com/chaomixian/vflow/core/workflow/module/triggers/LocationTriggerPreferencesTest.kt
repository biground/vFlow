package com.chaomixian.vflow.core.workflow.module.triggers

import org.junit.Assert.assertEquals
import org.junit.Test

class LocationTriggerPreferencesTest {

    @Test
    fun `default interval is five minutes`() {
        assertEquals(5, LocationTriggerPreferences.DEFAULT_INTERVAL_MINUTES)
    }

    @Test
    fun `normalize clamps interval to supported range`() {
        assertEquals(1, LocationTriggerPreferences.normalizeIntervalMinutes(0))
        assertEquals(1, LocationTriggerPreferences.normalizeIntervalMinutes(-10))
        assertEquals(12, LocationTriggerPreferences.normalizeIntervalMinutes(12))
        assertEquals(30, LocationTriggerPreferences.normalizeIntervalMinutes(99))
    }

    @Test
    fun `default strategy mode is power saving`() {
        assertEquals(
            LocationTriggerPreferences.MODE_POWER_SAVING,
            LocationTriggerPreferences.DEFAULT_STRATEGY_MODE
        )
    }

    @Test
    fun `normalize accepts only supported strategy modes`() {
        assertEquals(
            LocationTriggerPreferences.MODE_POWER_SAVING,
            LocationTriggerPreferences.normalizeStrategyMode("")
        )
        assertEquals(
            LocationTriggerPreferences.MODE_POWER_SAVING,
            LocationTriggerPreferences.normalizeStrategyMode("invalid")
        )
        assertEquals(
            LocationTriggerPreferences.MODE_ACCURATE,
            LocationTriggerPreferences.normalizeStrategyMode(LocationTriggerPreferences.MODE_ACCURATE)
        )
    }
}
