package com.chaomixian.vflow.core.workflow.module.triggers.handlers

import org.junit.Assert.assertEquals
import org.junit.Test

class LocationTriggerSchedulePolicyTest {

    @Test
    fun `power saving clamps far outside coarse check to thirty minutes`() {
        val decision = LocationTriggerSchedulePolicy.decide(
            mode = LocationTriggerSchedulePolicy.Mode.POWER_SAVING,
            distanceToNearestFenceEdgeMeters = 80_000.0,
            fixedIntervalMillis = 5 * 60_000L
        )

        assertEquals(LocationTriggerSchedulePolicy.ProviderStrategy.PASSIVE, decision.strategy)
        assertEquals(30 * 60_000L, decision.coarseCheckDelayMillis)
    }

    @Test
    fun `power saving uses eighty kilometers per hour for outside coarse checks`() {
        val decision = LocationTriggerSchedulePolicy.decide(
            mode = LocationTriggerSchedulePolicy.Mode.POWER_SAVING,
            distanceToNearestFenceEdgeMeters = 8_000.0,
            fixedIntervalMillis = 5 * 60_000L
        )

        assertEquals(LocationTriggerSchedulePolicy.ProviderStrategy.PASSIVE, decision.strategy)
        assertEquals(6 * 60_000L, decision.coarseCheckDelayMillis)
    }

    @Test
    fun `power saving keeps inside fences passive with max interval dwell check`() {
        val decision = LocationTriggerSchedulePolicy.decide(
            mode = LocationTriggerSchedulePolicy.Mode.POWER_SAVING,
            distanceToNearestFenceEdgeMeters = -300.0,
            fixedIntervalMillis = 5 * 60_000L
        )

        assertEquals(LocationTriggerSchedulePolicy.ProviderStrategy.PASSIVE, decision.strategy)
        assertEquals(30 * 60_000L, decision.coarseCheckDelayMillis)
    }

    @Test
    fun `power saving enters gps window near outside fence edge`() {
        val decision = LocationTriggerSchedulePolicy.decide(
            mode = LocationTriggerSchedulePolicy.Mode.POWER_SAVING,
            distanceToNearestFenceEdgeMeters = 300.0,
            fixedIntervalMillis = 5 * 60_000L
        )

        assertEquals(LocationTriggerSchedulePolicy.ProviderStrategy.GPS, decision.strategy)
        assertEquals(60_000L, decision.activeIntervalMillis)
        assertEquals(null, decision.coarseCheckDelayMillis)
    }

    @Test
    fun `accurate mode uses fixed interval with active provider outside gps window`() {
        val decision = LocationTriggerSchedulePolicy.decide(
            mode = LocationTriggerSchedulePolicy.Mode.ACCURATE,
            distanceToNearestFenceEdgeMeters = 80_000.0,
            fixedIntervalMillis = 7 * 60_000L
        )

        assertEquals(LocationTriggerSchedulePolicy.ProviderStrategy.NETWORK, decision.strategy)
        assertEquals(7 * 60_000L, decision.activeIntervalMillis)
        assertEquals(null, decision.coarseCheckDelayMillis)
    }

    @Test
    fun `accurate mode uses gps near inside fence edge`() {
        val decision = LocationTriggerSchedulePolicy.decide(
            mode = LocationTriggerSchedulePolicy.Mode.ACCURATE,
            distanceToNearestFenceEdgeMeters = -300.0,
            fixedIntervalMillis = 7 * 60_000L
        )

        assertEquals(LocationTriggerSchedulePolicy.ProviderStrategy.GPS, decision.strategy)
        assertEquals(7 * 60_000L, decision.activeIntervalMillis)
        assertEquals(null, decision.coarseCheckDelayMillis)
    }
}
