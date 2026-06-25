package com.chaomixian.vflow.core.workflow.module.system

import android.content.ContentUris
import android.content.Context
import android.provider.CalendarContract
import com.chaomixian.vflow.R
import com.chaomixian.vflow.core.execution.ExecutionContext
import com.chaomixian.vflow.core.execution.VariableResolver
import com.chaomixian.vflow.core.module.ActionMetadata
import com.chaomixian.vflow.core.module.AiModuleRiskLevel
import com.chaomixian.vflow.core.module.BaseModule
import com.chaomixian.vflow.core.module.ExecutionResult
import com.chaomixian.vflow.core.module.InputDefinition
import com.chaomixian.vflow.core.module.InputStyle
import com.chaomixian.vflow.core.module.OutputDefinition
import com.chaomixian.vflow.core.module.ParameterType
import com.chaomixian.vflow.core.module.ProgressUpdate
import com.chaomixian.vflow.core.module.directToolMetadata
import com.chaomixian.vflow.core.types.VObject
import com.chaomixian.vflow.core.types.VTypeRegistry
import com.chaomixian.vflow.core.types.basic.VBoolean
import com.chaomixian.vflow.core.types.basic.VDictionary
import com.chaomixian.vflow.core.types.basic.VList
import com.chaomixian.vflow.core.types.basic.VNumber
import com.chaomixian.vflow.core.types.basic.VString
import com.chaomixian.vflow.core.workflow.model.ActionStep
import com.chaomixian.vflow.permissions.PermissionManager
import com.chaomixian.vflow.ui.workflow_editor.PillUtil
import java.util.Calendar

data class CalendarEventRecord(
    val title: String,
    val description: String,
    val startMillis: Long,
    val endMillis: Long,
    val allDay: Boolean = false,
    val eventId: Long = -1L,
    val calendarName: String = ""
)

data class CalendarEventReminderMatch(
    val found: Boolean,
    val matchedEvents: List<CalendarEventRecord>,
    val cleanedTitles: List<String>,
    val matchedText: String,
    val rawText: String
)

object CalendarEventReminderSupport {
    fun filterEventsForRange(
        events: List<CalendarEventRecord>,
        startMillis: Long,
        endMillisExclusive: Long
    ): List<CalendarEventRecord> {
        if (endMillisExclusive <= startMillis) return emptyList()

        return events
            .filter { event ->
                val eventEndExclusive = if (event.endMillis > event.startMillis) {
                    event.endMillis
                } else {
                    event.startMillis + 1L
                }
                event.startMillis < endMillisExclusive && eventEndExclusive > startMillis
            }
            .sortedBy { it.startMillis }
    }

    fun matchEvents(
        events: List<CalendarEventRecord>,
        keyword: String,
        includeDescription: Boolean
    ): CalendarEventReminderMatch {
        val normalizedKeyword = keyword.trim()
        if (normalizedKeyword.isEmpty()) {
            return CalendarEventReminderMatch(
                found = false,
                matchedEvents = emptyList(),
                cleanedTitles = emptyList(),
                matchedText = "",
                rawText = ""
            )
        }

        val matched = events
            .sortedBy { it.startMillis }
            .filter { event ->
                event.title.contains(normalizedKeyword, ignoreCase = true) ||
                    (includeDescription && event.description.contains(normalizedKeyword, ignoreCase = true))
            }
        val cleanedTitles = matched.map { cleanTitle(it.title, normalizedKeyword) }
        val rawTitles = matched.map { it.title.ifBlank { it.description.ifBlank { normalizedKeyword } } }

        return CalendarEventReminderMatch(
            found = matched.isNotEmpty(),
            matchedEvents = matched,
            cleanedTitles = cleanedTitles,
            matchedText = formatReminderText(normalizedKeyword, cleanedTitles),
            rawText = formatReminderText(normalizedKeyword, rawTitles)
        )
    }

    fun cleanTitle(title: String, keyword: String): String {
        val source = title.trim()
        if (source.isEmpty()) return source

        val index = source.indexOf(keyword, ignoreCase = true)
        if (index < 0) return source

        val cleaned = (source.substring(0, index) + source.substring(index + keyword.length))
            .trim()
            .trimStart(' ', '\t', '\n', '\r', ':', '：', ',', '，', ';', '；', '、', '-', '—')
            .trim()

        return cleaned.ifBlank { source }
    }

    private fun formatReminderText(keyword: String, titles: List<String>): String {
        if (titles.isEmpty()) return ""
        return buildString {
            append("找到 ")
            append(titles.size)
            append(" 条")
            append(keyword)
            append("提醒：")
            titles.forEachIndexed { index, title ->
                append('\n')
                append(index + 1)
                append(". ")
                append(title)
            }
        }
    }
}

class CalendarEventReminderModule : BaseModule() {
    override val id = "vflow.system.find_calendar_events"

    override val metadata = ActionMetadata(
        name = "查找日历日程",
        nameStringRes = R.string.module_vflow_system_find_calendar_events_name,
        description = "读取今日日历日程，并按关键词查找提醒事项。",
        descriptionStringRes = R.string.module_vflow_system_find_calendar_events_desc,
        iconRes = R.drawable.rounded_list_alt_check_24,
        category = "应用与系统",
        categoryId = "device"
    )

    override val aiMetadata = directToolMetadata(
        riskLevel = AiModuleRiskLevel.READ_ONLY,
        directToolDescription = "Read today's calendar events and find entries containing a keyword.",
        workflowStepDescription = "Read today's calendar events, filter by a keyword, remove the first keyword occurrence from reminder text, and return all matches.",
        inputHints = mapOf(
            "keyword" to "Keyword to search in event titles, such as 下班后.",
            "includeDescription" to "Also search event descriptions when true."
        ),
        requiredInputIds = setOf("keyword")
    )

    override val requiredPermissions = listOf(PermissionManager.CALENDAR)

    override fun getInputs(): List<InputDefinition> = listOf(
        InputDefinition(
            id = "keyword",
            name = "关键词",
            staticType = ParameterType.STRING,
            defaultValue = "下班后",
            acceptsMagicVariable = true,
            acceptsNamedVariable = true,
            supportsRichText = true,
            nameStringRes = R.string.param_vflow_system_find_calendar_events_keyword_name
        ),
        InputDefinition(
            id = "includeDescription",
            name = "同时搜索描述",
            staticType = ParameterType.BOOLEAN,
            defaultValue = false,
            inputStyle = InputStyle.SWITCH,
            isFolded = true,
            nameStringRes = R.string.param_vflow_system_find_calendar_events_include_description_name
        )
    )

    override fun getOutputs(step: ActionStep?): List<OutputDefinition> = listOf(
        OutputDefinition("found", "是否找到", VTypeRegistry.BOOLEAN.id, nameStringRes = R.string.output_vflow_system_find_calendar_events_found_name),
        OutputDefinition("matched_count", "命中数量", VTypeRegistry.NUMBER.id, nameStringRes = R.string.output_vflow_system_find_calendar_events_matched_count_name),
        OutputDefinition("events", "今日日程列表", VTypeRegistry.LIST.id, listElementType = VTypeRegistry.DICTIONARY.id, nameStringRes = R.string.output_vflow_system_find_calendar_events_events_name),
        OutputDefinition("matched_events", "命中日程列表", VTypeRegistry.LIST.id, listElementType = VTypeRegistry.DICTIONARY.id, nameStringRes = R.string.output_vflow_system_find_calendar_events_matched_events_name),
        OutputDefinition("matched_text", "提醒文本", VTypeRegistry.STRING.id, nameStringRes = R.string.output_vflow_system_find_calendar_events_matched_text_name),
        OutputDefinition("matched_raw_text", "原始提醒文本", VTypeRegistry.STRING.id, nameStringRes = R.string.output_vflow_system_find_calendar_events_matched_raw_text_name)
    )

    override fun getSummary(context: Context, step: ActionStep): CharSequence {
        val keywordPill = PillUtil.createPillFromParam(
            step.parameters["keyword"],
            getInputs().find { it.id == "keyword" }
        )
        return PillUtil.buildSpannable(
            context,
            context.getString(R.string.summary_vflow_system_find_calendar_events_prefix),
            keywordPill
        )
    }

    override suspend fun execute(
        context: ExecutionContext,
        onProgress: suspend (ProgressUpdate) -> Unit
    ): ExecutionResult {
        val keyword = VariableResolver.resolve(context.getVariableAsString("keyword", "下班后"), context).trim()
        if (keyword.isEmpty()) {
            return ExecutionResult.Failure(
                appContext.getString(R.string.error_vflow_system_find_calendar_events_keyword_empty),
                appContext.getString(R.string.error_vflow_system_find_calendar_events_keyword_empty_desc)
            )
        }

        val includeDescription = context.getVariableAsBoolean("includeDescription") ?: false
        onProgress(ProgressUpdate(appContext.getString(R.string.msg_vflow_system_find_calendar_events_scanning)))

        val events = try {
            queryTodayEvents()
        } catch (e: SecurityException) {
            return ExecutionResult.Failure(
                appContext.getString(R.string.error_vflow_system_find_calendar_events_permission_denied),
                appContext.getString(R.string.error_vflow_system_find_calendar_events_permission_denied_desc)
            )
        }
        val match = CalendarEventReminderSupport.matchEvents(events, keyword, includeDescription)

        onProgress(
            ProgressUpdate(
                appContext.getString(
                    R.string.msg_vflow_system_find_calendar_events_matched,
                    match.matchedEvents.size
                )
            )
        )

        return ExecutionResult.Success(
            mapOf(
                "found" to VBoolean(match.found),
                "matched_count" to VNumber(match.matchedEvents.size.toDouble()),
                "events" to VList(events.map { eventToDictionary(it) }),
                "matched_events" to VList(match.matchedEvents.mapIndexed { index, event ->
                    eventToDictionary(event, match.cleanedTitles.getOrNull(index).orEmpty())
                }),
                "matched_text" to VString(match.matchedText),
                "matched_raw_text" to VString(match.rawText)
            )
        )
    }

    private fun queryTodayEvents(): List<CalendarEventRecord> {
        val (startMillis, endMillisExclusive) = todayRangeMillis()
        val uriBuilder = CalendarContract.Instances.CONTENT_URI.buildUpon()
        ContentUris.appendId(uriBuilder, startMillis)
        ContentUris.appendId(uriBuilder, endMillisExclusive)

        val projection = arrayOf(
            CalendarContract.Instances.EVENT_ID,
            CalendarContract.Instances.TITLE,
            CalendarContract.Instances.DESCRIPTION,
            CalendarContract.Instances.BEGIN,
            CalendarContract.Instances.END,
            CalendarContract.Instances.ALL_DAY,
            CalendarContract.Instances.CALENDAR_DISPLAY_NAME
        )

        val events = mutableListOf<CalendarEventRecord>()
        val cursor = appContext.contentResolver.query(
            uriBuilder.build(),
            projection,
            null,
            null,
            "${CalendarContract.Instances.BEGIN} ASC"
        )

        cursor?.use {
            val eventIdIndex = it.getColumnIndexOrThrow(CalendarContract.Instances.EVENT_ID)
            val titleIndex = it.getColumnIndexOrThrow(CalendarContract.Instances.TITLE)
            val descriptionIndex = it.getColumnIndexOrThrow(CalendarContract.Instances.DESCRIPTION)
            val beginIndex = it.getColumnIndexOrThrow(CalendarContract.Instances.BEGIN)
            val endIndex = it.getColumnIndexOrThrow(CalendarContract.Instances.END)
            val allDayIndex = it.getColumnIndexOrThrow(CalendarContract.Instances.ALL_DAY)
            val calendarNameIndex = it.getColumnIndexOrThrow(CalendarContract.Instances.CALENDAR_DISPLAY_NAME)

            while (it.moveToNext()) {
                events.add(
                    CalendarEventRecord(
                        eventId = it.getLong(eventIdIndex),
                        title = it.getString(titleIndex).orEmpty(),
                        description = it.getString(descriptionIndex).orEmpty(),
                        startMillis = it.getLong(beginIndex),
                        endMillis = it.getLong(endIndex),
                        allDay = it.getInt(allDayIndex) == 1,
                        calendarName = it.getString(calendarNameIndex).orEmpty()
                    )
                )
            }
        }

        return CalendarEventReminderSupport.filterEventsForRange(
            events = events,
            startMillis = startMillis,
            endMillisExclusive = endMillisExclusive
        )
    }

    private fun todayRangeMillis(): Pair<Long, Long> {
        val start = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        val end = (start.clone() as Calendar).apply {
            add(Calendar.DAY_OF_MONTH, 1)
        }
        return start.timeInMillis to end.timeInMillis
    }

    private fun eventToDictionary(event: CalendarEventRecord, cleanedTitle: String? = null): VDictionary {
        val values = linkedMapOf<String, VObject>(
            "event_id" to VNumber(event.eventId.toDouble()),
            "title" to VString(event.title),
            "description" to VString(event.description),
            "start_millis" to VNumber(event.startMillis.toDouble()),
            "end_millis" to VNumber(event.endMillis.toDouble()),
            "all_day" to VBoolean(event.allDay),
            "calendar_name" to VString(event.calendarName)
        )
        if (cleanedTitle != null) {
            values["cleaned_title"] = VString(cleanedTitle)
        }
        return VDictionary(values)
    }
}
