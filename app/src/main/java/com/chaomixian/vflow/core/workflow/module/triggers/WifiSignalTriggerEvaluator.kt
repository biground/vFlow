package com.chaomixian.vflow.core.workflow.module.triggers

data class WifiSignalScanEntry(
    val ssid: String,
    val bssid: String,
    val rssi: Int
)

data class WifiSignalState(
    val isVisible: Boolean,
    val signalLevel: Int,
    val rssi: Int,
    val bssid: String = ""
)

data class WifiSignalEvaluation(
    val shouldTrigger: Boolean,
    val cooldownBlocked: Boolean,
    val previous: WifiSignalState,
    val current: WifiSignalState
)

object WifiSignalTriggerEvaluator {
    const val CONDITION_ANY_CHANGE = "any_change"
    const val CONDITION_LEVEL_AT_LEAST = "level_at_least"
    const val CONDITION_LEVEL_AT_MOST = "level_at_most"
    const val CONDITION_BECAME_VISIBLE = "became_visible"
    const val CONDITION_BECAME_INVISIBLE = "became_invisible"

    private const val MIN_RSSI = -100
    private const val MAX_RSSI = -55
    private const val SIGNAL_LEVELS = 5

    fun selectBestEntry(entries: List<WifiSignalScanEntry>, targetSsid: String): WifiSignalScanEntry? {
        val normalizedTarget = targetSsid.trim()
        if (normalizedTarget.isEmpty()) return null
        return entries
            .filter { it.ssid.equals(normalizedTarget, ignoreCase = true) }
            .maxByOrNull { it.rssi }
    }

    fun calculateLevel(rssi: Int): Int {
        return when {
            rssi <= MIN_RSSI -> 0
            rssi >= MAX_RSSI -> SIGNAL_LEVELS - 1
            else -> ((rssi - MIN_RSSI) * (SIGNAL_LEVELS - 1)) / (MAX_RSSI - MIN_RSSI)
        }
    }

    fun evaluate(
        previous: WifiSignalState?,
        currentEntry: WifiSignalScanEntry?,
        condition: String,
        threshold: Int,
        cooldownSeconds: Long,
        lastTriggeredAtMillis: Long,
        nowMillis: Long
    ): WifiSignalEvaluation {
        val previousState = previous ?: WifiSignalState(
            isVisible = false,
            signalLevel = -1,
            rssi = 0
        )
        val currentState = currentEntry?.let {
            WifiSignalState(
                isVisible = true,
                signalLevel = calculateLevel(it.rssi),
                rssi = it.rssi,
                bssid = it.bssid
            )
        } ?: WifiSignalState(
            isVisible = false,
            signalLevel = -1,
            rssi = 0
        )

        val conditionMatched = when (condition) {
            CONDITION_LEVEL_AT_LEAST -> {
                currentState.isVisible &&
                    currentState.signalLevel >= threshold &&
                    (!previousState.isVisible || previousState.signalLevel < threshold)
            }
            CONDITION_LEVEL_AT_MOST -> {
                currentState.isVisible &&
                    currentState.signalLevel <= threshold &&
                    (!previousState.isVisible || previousState.signalLevel > threshold)
            }
            CONDITION_BECAME_VISIBLE -> currentState.isVisible && !previousState.isVisible
            CONDITION_BECAME_INVISIBLE -> !currentState.isVisible && previousState.isVisible
            else -> {
                currentState.isVisible != previousState.isVisible ||
                    currentState.signalLevel != previousState.signalLevel
            }
        }

        val cooldownMillis = cooldownSeconds.coerceAtLeast(0) * 1000L
        val cooldownBlocked = conditionMatched &&
            lastTriggeredAtMillis > 0 &&
            nowMillis - lastTriggeredAtMillis < cooldownMillis

        return WifiSignalEvaluation(
            shouldTrigger = conditionMatched && !cooldownBlocked,
            cooldownBlocked = cooldownBlocked,
            previous = previousState,
            current = currentState
        )
    }
}
