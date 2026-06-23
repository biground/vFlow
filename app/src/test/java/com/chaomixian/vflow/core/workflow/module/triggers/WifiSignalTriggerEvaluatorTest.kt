package com.chaomixian.vflow.core.workflow.module.triggers

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class WifiSignalTriggerEvaluatorTest {

    @Test
    fun selectBestEntry_returnsStrongestEntryForMatchingSsid() {
        val entries = listOf(
            WifiSignalScanEntry(ssid = "Home", bssid = "00:00:00:00:00:01", rssi = -78),
            WifiSignalScanEntry(ssid = "Cafe", bssid = "00:00:00:00:00:02", rssi = -40),
            WifiSignalScanEntry(ssid = "Home", bssid = "00:00:00:00:00:03", rssi = -52)
        )

        val best = WifiSignalTriggerEvaluator.selectBestEntry(entries, "home")

        assertEquals("00:00:00:00:00:03", best?.bssid)
        assertEquals(-52, best?.rssi)
    }

    @Test
    fun selectBestEntry_returnsNullWhenSsidIsNotVisible() {
        val entries = listOf(
            WifiSignalScanEntry(ssid = "Cafe", bssid = "00:00:00:00:00:02", rssi = -40)
        )

        val best = WifiSignalTriggerEvaluator.selectBestEntry(entries, "Home")

        assertNull(best)
    }

    @Test
    fun calculateLevel_convertsRssiToZeroThroughFour() {
        assertEquals(0, WifiSignalTriggerEvaluator.calculateLevel(-100))
        assertEquals(1, WifiSignalTriggerEvaluator.calculateLevel(-85))
        assertEquals(2, WifiSignalTriggerEvaluator.calculateLevel(-73))
        assertEquals(3, WifiSignalTriggerEvaluator.calculateLevel(-62))
        assertEquals(4, WifiSignalTriggerEvaluator.calculateLevel(-55))
    }

    @Test
    fun evaluate_anyChangeTriggersOnlyWhenSignalLevelChanges() {
        val previous = WifiSignalState(isVisible = true, signalLevel = 2, rssi = -73)

        val changed = WifiSignalTriggerEvaluator.evaluate(
            previous = previous,
            currentEntry = WifiSignalScanEntry("Home", "bssid", -62),
            condition = WifiSignalTriggerEvaluator.CONDITION_ANY_CHANGE,
            threshold = 0,
            cooldownSeconds = 60,
            lastTriggeredAtMillis = 0,
            nowMillis = 120_000
        )
        val unchanged = WifiSignalTriggerEvaluator.evaluate(
            previous = previous,
            currentEntry = WifiSignalScanEntry("Home", "bssid", -74),
            condition = WifiSignalTriggerEvaluator.CONDITION_ANY_CHANGE,
            threshold = 0,
            cooldownSeconds = 60,
            lastTriggeredAtMillis = 0,
            nowMillis = 120_000
        )

        assertTrue(changed.shouldTrigger)
        assertEquals(3, changed.current.signalLevel)
        assertFalse(unchanged.shouldTrigger)
        assertEquals(2, unchanged.current.signalLevel)
    }

    @Test
    fun evaluate_levelAtLeastTriggersWhenCrossingUpward() {
        val result = WifiSignalTriggerEvaluator.evaluate(
            previous = WifiSignalState(isVisible = true, signalLevel = 2, rssi = -73),
            currentEntry = WifiSignalScanEntry("Home", "bssid", -55),
            condition = WifiSignalTriggerEvaluator.CONDITION_LEVEL_AT_LEAST,
            threshold = 4,
            cooldownSeconds = 60,
            lastTriggeredAtMillis = 0,
            nowMillis = 120_000
        )

        assertTrue(result.shouldTrigger)
        assertEquals(4, result.current.signalLevel)
    }

    @Test
    fun evaluate_levelAtMostTriggersWhenCrossingDownward() {
        val result = WifiSignalTriggerEvaluator.evaluate(
            previous = WifiSignalState(isVisible = true, signalLevel = 3, rssi = -62),
            currentEntry = WifiSignalScanEntry("Home", "bssid", -85),
            condition = WifiSignalTriggerEvaluator.CONDITION_LEVEL_AT_MOST,
            threshold = 1,
            cooldownSeconds = 60,
            lastTriggeredAtMillis = 0,
            nowMillis = 120_000
        )

        assertTrue(result.shouldTrigger)
        assertEquals(1, result.current.signalLevel)
    }

    @Test
    fun evaluate_visibilityConditionsTriggerOnVisibilityEdges() {
        val becameVisible = WifiSignalTriggerEvaluator.evaluate(
            previous = WifiSignalState(isVisible = false, signalLevel = -1, rssi = 0),
            currentEntry = WifiSignalScanEntry("Home", "bssid", -62),
            condition = WifiSignalTriggerEvaluator.CONDITION_BECAME_VISIBLE,
            threshold = 0,
            cooldownSeconds = 60,
            lastTriggeredAtMillis = 0,
            nowMillis = 120_000
        )
        val becameInvisible = WifiSignalTriggerEvaluator.evaluate(
            previous = WifiSignalState(isVisible = true, signalLevel = 3, rssi = -62),
            currentEntry = null,
            condition = WifiSignalTriggerEvaluator.CONDITION_BECAME_INVISIBLE,
            threshold = 0,
            cooldownSeconds = 60,
            lastTriggeredAtMillis = 0,
            nowMillis = 120_000
        )

        assertTrue(becameVisible.shouldTrigger)
        assertTrue(becameInvisible.shouldTrigger)
        assertEquals(-1, becameInvisible.current.signalLevel)
    }

    @Test
    fun evaluate_cooldownBlocksRepeatedTriggers() {
        val result = WifiSignalTriggerEvaluator.evaluate(
            previous = WifiSignalState(isVisible = true, signalLevel = 2, rssi = -73),
            currentEntry = WifiSignalScanEntry("Home", "bssid", -62),
            condition = WifiSignalTriggerEvaluator.CONDITION_ANY_CHANGE,
            threshold = 0,
            cooldownSeconds = 60,
            lastTriggeredAtMillis = 100_000,
            nowMillis = 120_000
        )

        assertFalse(result.shouldTrigger)
        assertTrue(result.cooldownBlocked)
    }
}
