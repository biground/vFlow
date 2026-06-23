package com.chaomixian.vflow.core.workflow.module.triggers

object WifiSavedNetworkParser {
    private val rowRegex = Regex("^\\s*\\d+\\s+(.+?)\\s+\\S+\\s*$")

    fun parseListNetworksOutput(output: String): List<String> {
        return output
            .lineSequence()
            .mapNotNull { line ->
                val trimmed = line.trim()
                if (trimmed.isBlank() || trimmed.startsWith("Network Id", ignoreCase = true)) {
                    null
                } else {
                    rowRegex.matchEntire(line)?.groupValues?.getOrNull(1)?.trim()
                }
            }
            .filter { it.isNotBlank() }
            .distinct()
            .toList()
    }
}
