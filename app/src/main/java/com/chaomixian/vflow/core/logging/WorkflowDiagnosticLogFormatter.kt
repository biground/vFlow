package com.chaomixian.vflow.core.logging

object WorkflowDiagnosticLogFormatter {
    private const val MAX_VALUE_LENGTH = 240

    fun formatKeyValues(values: Map<String, Any?>): String {
        return values.entries.joinToString(" ") { (key, value) ->
            "$key=${formatValue(value)}"
        }
    }

    fun formatValue(value: Any?): String {
        val text = when (value) {
            null -> "<null>"
            is Collection<*> -> value.joinToString(prefix = "[", postfix = "]") {
                it?.toString().orEmpty()
            }
            is Array<*> -> value.joinToString(prefix = "[", postfix = "]") {
                it?.toString().orEmpty()
            }
            else -> value.toString()
        }.replace("\n", "\\n")

        return if (text.length > MAX_VALUE_LENGTH) {
            text.take(MAX_VALUE_LENGTH) + "...(truncated ${text.length - MAX_VALUE_LENGTH} chars)"
        } else {
            text
        }
    }
}
