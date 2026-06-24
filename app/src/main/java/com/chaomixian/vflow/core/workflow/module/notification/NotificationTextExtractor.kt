package com.chaomixian.vflow.core.workflow.module.notification

import android.app.Notification
import com.chaomixian.vflow.core.logging.WorkflowDiagnosticLogFormatter

internal data class ExtractedNotificationText(
    val title: String,
    val content: String,
    val rawFields: Map<String, Any?> = emptyMap()
)

internal object NotificationTextExtractor {
    fun from(notification: Notification): ExtractedNotificationText {
        val extras = notification.extras
        val text = extras.getCharSequence(Notification.EXTRA_TEXT)
        val bigText = extras.getCharSequence(Notification.EXTRA_BIG_TEXT)
        val subText = extras.getCharSequence(Notification.EXTRA_SUB_TEXT)
        val summaryText = extras.getCharSequence(Notification.EXTRA_SUMMARY_TEXT)
        val textLines = extras.getCharSequenceArray(Notification.EXTRA_TEXT_LINES)
        val title = extras.getCharSequence(Notification.EXTRA_TITLE)
        val titleBig = extras.getCharSequence(Notification.EXTRA_TITLE_BIG)
        return ExtractedNotificationText(
            title = firstNonBlank(
                title,
                titleBig
            ),
            content = buildBodyText(
                text = text,
                bigText = bigText,
                subText = subText,
                summaryText = summaryText,
                textLines = textLines
            ),
            rawFields = mapOf(
                "title" to title,
                "titleBig" to titleBig,
                "text" to text,
                "bigText" to bigText,
                "subText" to subText,
                "summaryText" to summaryText,
                "textLines" to textLines?.toList()
            )
        )
    }

    internal fun buildBodyText(
        text: CharSequence?,
        bigText: CharSequence?,
        subText: CharSequence?,
        summaryText: CharSequence?,
        textLines: Array<CharSequence>?
    ): String {
        val parts = mutableListOf<String>()
        appendUnique(parts, text)
        appendUnique(parts, bigText)
        appendUnique(parts, subText)
        appendUnique(parts, summaryText)
        textLines.orEmpty().forEach { appendUnique(parts, it) }
        return parts.joinToString("\n")
    }

    fun describeDiagnostic(
        packageName: String,
        title: String,
        content: String,
        rawFields: Map<String, Any?>,
        appMatches: Boolean,
        titleMatches: Boolean,
        contentMatches: Boolean
    ): String {
        return WorkflowDiagnosticLogFormatter.formatKeyValues(
            linkedMapOf(
                "package" to packageName,
                "title" to title,
                "content" to content,
                "appMatches" to appMatches,
                "titleMatches" to titleMatches,
                "contentMatches" to contentMatches
            ) + rawFields
        )
    }

    private fun firstNonBlank(vararg values: CharSequence?): String {
        return values.firstNotNullOfOrNull { value ->
            value?.toString()?.trim()?.takeIf { it.isNotEmpty() }
        }.orEmpty()
    }

    private fun appendUnique(parts: MutableList<String>, value: CharSequence?) {
        val text = value?.toString()?.trim()?.takeIf { it.isNotEmpty() } ?: return
        if (text !in parts) {
            parts.add(text)
        }
    }
}
