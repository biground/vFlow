package com.chaomixian.vflow.core.workflow.module.system

import android.content.ContentUris
import android.content.Context
import android.provider.CalendarContract
import com.chaomixian.vflow.R
import com.chaomixian.vflow.core.execution.ExecutionContext
import com.chaomixian.vflow.core.execution.VariableResolver
import com.chaomixian.vflow.core.logging.DebugLogger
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
import java.time.Instant
import java.time.ZoneId
import java.time.ZoneOffset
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
    val searchTerms: List<String>,
    val matchedEvents: List<CalendarEventRecord>,
    val matchedSearchTerms: List<String>,
    val matchedSearchIndices: List<Int>,
    val cleanedTitles: List<String>,
    val matchedText: String,
    val rawText: String
)

data class CalendarEventReminderTemplateContext(
    val count: Int,
    val searchTerms: List<String>,
    val cleanedTitles: List<String>
)

private data class CalendarEventReminderEventMatch(
    val event: CalendarEventRecord,
    val searchTerm: String,
    val searchIndex: Int
)

object CalendarEventReminderSupport {
    private val placeholderRegex = Regex("""\{([A-Za-z_][A-Za-z0-9_]*)(?:\[(\d+)\])?\}""")
    private val unresolvedPlaceholderRegex = Regex("""\{[^}]+\}""")
    private val splitRegex = Regex("""[，,、]""")

    fun filterEventsForRange(
        events: List<CalendarEventRecord>,
        startMillis: Long,
        endMillisExclusive: Long,
        onlyStartingToday: Boolean = true
    ): List<CalendarEventRecord> {
        if (endMillisExclusive <= startMillis) return emptyList()
        val targetDate = if (onlyStartingToday) {
            Instant.ofEpochMilli(startMillis).atZone(ZoneId.systemDefault()).toLocalDate()
        } else {
            null
        }

        return events
            .filter { event ->
                if (onlyStartingToday) {
                    if (event.allDay) {
                        val eventDate = Instant.ofEpochMilli(event.startMillis)
                            .atZone(ZoneOffset.UTC)
                            .toLocalDate()
                        eventDate == targetDate
                    } else {
                        event.startMillis >= startMillis && event.startMillis < endMillisExclusive
                    }
                } else {
                    val eventEndExclusive = if (event.endMillis > event.startMillis) {
                        event.endMillis
                    } else {
                        event.startMillis + 1L
                    }
                    event.startMillis < endMillisExclusive && eventEndExclusive > startMillis
                }
            }
            .sortedBy { it.startMillis }
    }

    fun parseSearchTerms(value: Any?): List<String> {
        return when (value) {
            is VList -> value.raw.map { it.asString().trim() }.filter { it.isNotEmpty() }
            is VString -> parseSearchTerms(value.raw)
            is VObject -> parseSearchTerms(value.asString())
            is String -> parseSearchTermsFromString(value)
            null -> emptyList()
            else -> parseSearchTerms(value.toString())
        }
    }

    private fun parseSearchTermsFromString(value: String): List<String> {
        val source = value.trim()
        if (source.isEmpty()) return emptyList()
        val parts = if (source.contains('\n') || source.contains('\r')) {
            source.lineSequence()
        } else {
            splitRegex.splitToSequence(source)
        }
        return parts
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .distinct()
            .toList()
    }

    fun matchEvents(
        events: List<CalendarEventRecord>,
        keyword: String,
        includeDescription: Boolean
    ): CalendarEventReminderMatch = matchEvents(
        events = events,
        searchTerms = listOf(keyword),
        includeDescription = includeDescription,
        reminderTemplate = ""
    ).getOrThrow()

    fun matchEvents(
        events: List<CalendarEventRecord>,
        searchTerms: List<String>,
        includeDescription: Boolean,
        reminderTemplate: String
    ): Result<CalendarEventReminderMatch> {
        val normalizedSearchTerms = searchTerms.map { it.trim() }.filter { it.isNotEmpty() }.distinct()
        if (normalizedSearchTerms.isEmpty()) {
            return CalendarEventReminderMatch(
                found = false,
                searchTerms = emptyList(),
                matchedEvents = emptyList(),
                matchedSearchTerms = emptyList(),
                matchedSearchIndices = emptyList(),
                cleanedTitles = emptyList(),
                matchedText = "",
                rawText = ""
            ).let { Result.success(it) }
        }

        val matched = events
            .sortedBy { it.startMillis }
            .mapNotNull { event ->
                normalizedSearchTerms.firstIndexedMatch { searchTerm ->
                    event.title.contains(searchTerm, ignoreCase = true) ||
                        (includeDescription && event.description.contains(searchTerm, ignoreCase = true))
                }?.let { (index, searchTerm) ->
                    CalendarEventReminderEventMatch(event, searchTerm, index)
                }
            }
        val cleanedTitles = matched.map { cleanTitle(it.event.title, it.searchTerm) }
        val rawTitles = matched.map { it.event.title.ifBlank { it.event.description.ifBlank { it.searchTerm } } }
        val matchedText = renderReminderText(
            template = reminderTemplate,
            context = CalendarEventReminderTemplateContext(
                count = matched.size,
                searchTerms = normalizedSearchTerms,
                cleanedTitles = cleanedTitles
            )
        ).getOrElse { return Result.failure(it) }
        val rawText = renderReminderText(
            template = reminderTemplate,
            context = CalendarEventReminderTemplateContext(
                count = matched.size,
                searchTerms = normalizedSearchTerms,
                cleanedTitles = rawTitles
            )
        ).getOrElse { return Result.failure(it) }

        return Result.success(CalendarEventReminderMatch(
            found = matched.isNotEmpty(),
            searchTerms = normalizedSearchTerms,
            matchedEvents = matched.map { it.event },
            matchedSearchTerms = matched.map { it.searchTerm },
            matchedSearchIndices = matched.map { it.searchIndex },
            cleanedTitles = cleanedTitles,
            matchedText = matchedText,
            rawText = rawText
        ))
    }

    private inline fun List<String>.firstIndexedMatch(predicate: (String) -> Boolean): Pair<Int, String>? {
        forEachIndexed { index, value ->
            if (predicate(value)) return index to value
        }
        return null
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

    fun renderReminderText(
        template: String,
        context: CalendarEventReminderTemplateContext
    ): Result<String> {
        if (context.cleanedTitles.isEmpty()) return Result.success("")
        val prefixTemplate = template.ifBlank { "找到 {count} 条{search[0]}提醒：" }
        var templateError: IllegalArgumentException? = null
        val prefix = placeholderRegex.replace(prefixTemplate) { matchResult ->
            val key = matchResult.groupValues[1]
            val indexText = matchResult.groupValues.getOrNull(2).orEmpty()
            val replacement = when (key) {
                "count" -> context.count.toString()
                "search" -> {
                    if (indexText.isNotEmpty()) {
                        val index = indexText.toInt()
                        context.searchTerms.getOrNull(index)
                            ?: run {
                                templateError = IllegalArgumentException("search[$index] 超出范围，当前只有 ${context.searchTerms.size} 个搜索字符串")
                                ""
                            }
                    } else {
                        context.searchTerms.joinToString("、")
                    }
                }
                "matched" -> context.cleanedTitles.joinToString("、")
                else -> {
                    templateError = IllegalArgumentException("未知模板变量：{${matchResult.groupValues[1]}}")
                    ""
                }
            }
            replacement
        }.ifBlank {
            placeholderRegex.replace("找到 {count} 条{search[0]}提醒：") { matchResult ->
                when (val key = matchResult.groupValues[1]) {
                    "count" -> context.count.toString()
                    "search" -> context.searchTerms.firstOrNull().orEmpty()
                    else -> "{$key}"
                }
            }
        }
        if (templateError == null) {
            unresolvedPlaceholderRegex.find(prefix)?.let { unresolved ->
                templateError = IllegalArgumentException("未知模板变量：${unresolved.value}")
            }
        }
        templateError?.let { return Result.failure(it) }

        return buildString {
            append(prefix)
            context.cleanedTitles.forEachIndexed { index, title ->
                append('\n')
                append(index + 1)
                append(". ")
                append(title)
            }
        }.let { Result.success(it) }
    }
}

class CalendarEventReminderModule : BaseModule() {
    private companion object {
        const val TAG = "CalendarEventReminder"
        const val DEFAULT_ONLY_TODAY_EVENTS = true
    }

    override val id = "vflow.system.find_calendar_events"
    override val uiProvider = CalendarEventReminderModuleUIProvider()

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
            "keyword" to "Keyword or newline-separated keywords to search in event titles, such as 下班后.",
            "includeDescription" to "Match event descriptions with the same keywords when true.",
            "reminderTemplate" to "Optional reminder text prefix template. Supports {count}, {search}, {search[0]}, and {matched}.",
            "onlyTodayEvents" to "Only include events whose start date is today when true."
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
            id = "reminderTemplate",
            name = "提醒文本模板",
            staticType = ParameterType.STRING,
            defaultValue = "",
            acceptsMagicVariable = true,
            acceptsNamedVariable = true,
            supportsRichText = true,
            isFolded = true,
            nameStringRes = R.string.param_vflow_system_find_calendar_events_reminder_template_name,
            hintStringRes = R.string.hint_vflow_system_find_calendar_events_reminder_template
        ),
        InputDefinition(
            id = "includeDescription",
            name = "匹配日程描述",
            staticType = ParameterType.BOOLEAN,
            defaultValue = false,
            inputStyle = InputStyle.SWITCH,
            isFolded = true,
            nameStringRes = R.string.param_vflow_system_find_calendar_events_include_description_name
        ),
        InputDefinition(
            id = "onlyTodayEvents",
            name = "仅查找今天开始的日程",
            staticType = ParameterType.BOOLEAN,
            defaultValue = DEFAULT_ONLY_TODAY_EVENTS,
            inputStyle = InputStyle.SWITCH,
            isFolded = true,
            nameStringRes = R.string.param_vflow_system_find_calendar_events_only_today_name
        )
    )

    override fun getOutputs(step: ActionStep?): List<OutputDefinition> = listOf(
        OutputDefinition("found", "是否找到", VTypeRegistry.BOOLEAN.id, nameStringRes = R.string.output_vflow_system_find_calendar_events_found_name),
        OutputDefinition("matched_count", "命中数量", VTypeRegistry.NUMBER.id, nameStringRes = R.string.output_vflow_system_find_calendar_events_matched_count_name),
        OutputDefinition("search_terms", "搜索字符串列表", VTypeRegistry.LIST.id, listElementType = VTypeRegistry.STRING.id, nameStringRes = R.string.output_vflow_system_find_calendar_events_search_terms_name),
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
        val rawKeywordValue = context.getVariable("keyword")
        val resolvedKeywordValue = when (rawKeywordValue) {
            is VList -> VList(rawKeywordValue.raw.map { VString(VariableResolver.resolve(it.asString(), context)) })
            else -> VString(VariableResolver.resolve(context.getVariableAsString("keyword", "下班后"), context))
        }
        val searchTerms = CalendarEventReminderSupport.parseSearchTerms(resolvedKeywordValue)
        if (searchTerms.isEmpty()) {
            return ExecutionResult.Failure(
                appContext.getString(R.string.error_vflow_system_find_calendar_events_keyword_empty),
                appContext.getString(R.string.error_vflow_system_find_calendar_events_keyword_empty_desc)
            )
        }

        val includeDescription = context.getVariableAsBoolean("includeDescription") ?: false
        val onlyTodayEvents = context.getVariableAsBoolean("onlyTodayEvents")
            ?: DEFAULT_ONLY_TODAY_EVENTS
        val reminderTemplate = VariableResolver.resolve(
            context.getVariableAsString("reminderTemplate", ""),
            context
        )
        onProgress(ProgressUpdate(appContext.getString(R.string.msg_vflow_system_find_calendar_events_scanning)))
        DebugLogger.workflowDiagnostic(
            TAG,
            "calendar-query-start stepIndex=${context.currentStepIndex} onlyTodayEvents=$onlyTodayEvents " +
                "searchTermCount=${searchTerms.size}"
        )

        val events = try {
            queryTodayEvents(onlyTodayEvents)
        } catch (e: SecurityException) {
            DebugLogger.workflowDiagnostic(
                TAG,
                "calendar-query-blocked stepIndex=${context.currentStepIndex} reason=permission-denied"
            )
            return ExecutionResult.Failure(
                appContext.getString(R.string.error_vflow_system_find_calendar_events_permission_denied),
                appContext.getString(R.string.error_vflow_system_find_calendar_events_permission_denied_desc)
            )
        }
        val match = CalendarEventReminderSupport.matchEvents(
            events = events,
            searchTerms = searchTerms,
            includeDescription = includeDescription,
            reminderTemplate = reminderTemplate
        ).getOrElse { error ->
            return ExecutionResult.Failure(
                appContext.getString(R.string.error_vflow_system_find_calendar_events_template_invalid),
                error.message ?: appContext.getString(R.string.error_vflow_system_find_calendar_events_template_invalid_desc)
            )
        }
        DebugLogger.workflowDiagnostic(
            TAG,
            "calendar-query-finished stepIndex=${context.currentStepIndex} onlyTodayEvents=$onlyTodayEvents " +
                "eventCount=${events.size} matchedCount=${match.matchedEvents.size}"
        )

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
                "search_terms" to VList(match.searchTerms.map { VString(it) }),
                "events" to VList(events.map { eventToDictionary(it) }),
                "matched_events" to VList(match.matchedEvents.mapIndexed { index, event ->
                    eventToDictionary(
                        event = event,
                        cleanedTitle = match.cleanedTitles.getOrNull(index).orEmpty(),
                        matchedSearch = match.matchedSearchTerms.getOrNull(index),
                        matchedSearchIndex = match.matchedSearchIndices.getOrNull(index)
                    )
                }),
                "matched_text" to VString(match.matchedText),
                "matched_raw_text" to VString(match.rawText)
            )
        )
    }

    private fun queryTodayEvents(onlyStartingToday: Boolean): List<CalendarEventRecord> {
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

        val filteredEvents = CalendarEventReminderSupport.filterEventsForRange(
            events = events,
            startMillis = startMillis,
            endMillisExclusive = endMillisExclusive,
            onlyStartingToday = onlyStartingToday
        )
        DebugLogger.workflowDiagnostic(
            TAG,
            "calendar-query-filtered onlyStartingToday=$onlyStartingToday providerCount=${events.size} " +
                "filteredCount=${filteredEvents.size} rangeStart=$startMillis rangeEndExclusive=$endMillisExclusive"
        )
        return filteredEvents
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

    private fun eventToDictionary(
        event: CalendarEventRecord,
        cleanedTitle: String? = null,
        matchedSearch: String? = null,
        matchedSearchIndex: Int? = null
    ): VDictionary {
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
        if (matchedSearch != null) {
            values["matched_search"] = VString(matchedSearch)
        }
        if (matchedSearchIndex != null) {
            values["matched_search_index"] = VNumber(matchedSearchIndex.toDouble())
        }
        return VDictionary(values)
    }
}
