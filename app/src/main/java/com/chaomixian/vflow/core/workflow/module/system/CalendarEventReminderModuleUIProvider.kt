package com.chaomixian.vflow.core.workflow.module.system

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.core.widget.doAfterTextChanged
import com.chaomixian.vflow.R
import com.chaomixian.vflow.core.module.CustomEditorViewHolder
import com.chaomixian.vflow.core.module.ModuleUIProvider
import com.chaomixian.vflow.core.workflow.model.ActionStep
import com.chaomixian.vflow.ui.workflow_editor.StandardControlFactory
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup
import com.google.android.material.textfield.TextInputEditText

class CalendarEventReminderModuleUIProvider : ModuleUIProvider {
    private class ViewHolder(view: View) : CustomEditorViewHolder(view) {
        lateinit var keywordRow: View
        lateinit var includeDescriptionRow: View
        lateinit var reminderTemplateRow: View
        lateinit var advancedContainer: LinearLayout
        lateinit var expandArrow: ImageView
        lateinit var previewText: TextView
    }

    override fun getHandledInputIds(): Set<String> = setOf(
        "keyword",
        "includeDescription",
        "reminderTemplate"
    )

    override fun createEditor(
        context: Context,
        parent: ViewGroup,
        currentParameters: Map<String, Any?>,
        onParametersChanged: () -> Unit,
        onMagicVariableRequested: ((inputId: String) -> Unit)?,
        allSteps: List<ActionStep>?,
        onStartActivityForResult: ((Intent, (resultCode: Int, data: Intent?) -> Unit) -> Unit)?
    ): CustomEditorViewHolder {
        val holder = ViewHolder(createRoot(context))
        val module = CalendarEventReminderModule()
        val inputs = module.getInputs().associateBy { it.id }
        val keywordInput = inputs.getValue("keyword")
        val includeDescriptionInput = inputs.getValue("includeDescription")
        val reminderTemplateInput = inputs.getValue("reminderTemplate")

        val root = holder.view as LinearLayout
        holder.keywordRow = StandardControlFactory.createParameterInputRow(
            context = context,
            inputDef = keywordInput,
            currentValue = currentParameters["keyword"] ?: keywordInput.defaultValue,
            allSteps = allSteps,
            onMagicVariableRequested = onMagicVariableRequested
        )
        root.addView(holder.keywordRow)

        val advancedSection = createAdvancedSection(context, holder)
        holder.advancedContainer.addView(
            StandardControlFactory.createParameterInputRow(
                context = context,
                inputDef = includeDescriptionInput,
                currentValue = currentParameters["includeDescription"] ?: includeDescriptionInput.defaultValue,
                allSteps = allSteps,
                onMagicVariableRequested = onMagicVariableRequested
            ).also { holder.includeDescriptionRow = it }
        )
        holder.advancedContainer.addView(
            StandardControlFactory.createParameterInputRow(
                context = context,
                inputDef = reminderTemplateInput,
                currentValue = currentParameters["reminderTemplate"] ?: reminderTemplateInput.defaultValue,
                allSteps = allSteps,
                onMagicVariableRequested = onMagicVariableRequested
            ).also { holder.reminderTemplateRow = it }
        )
        holder.advancedContainer.addView(createTemplateHelp(context, holder))
        root.addView(advancedSection)

        val shouldExpand = (currentParameters["includeDescription"] as? Boolean == true) ||
            ((currentParameters["reminderTemplate"] as? String)?.isNotBlank() == true)
        holder.advancedContainer.isVisible = shouldExpand
        holder.expandArrow.rotation = if (shouldExpand) 180f else 0f

        bindPreviewUpdates(holder, onParametersChanged)
        updatePreview(holder)
        return holder
    }

    private fun createRoot(context: Context): LinearLayout {
        return LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        }
    }

    private fun createAdvancedSection(context: Context, holder: ViewHolder): LinearLayout {
        val density = context.resources.displayMetrics.density
        val root = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        }

        val header = LinearLayout(context).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding((16 * density).toInt(), (8 * density).toInt(), (16 * density).toInt(), (8 * density).toInt())
            gravity = android.view.Gravity.CENTER_VERTICAL
        }
        header.addView(TextView(context).apply {
            text = context.getString(R.string.editor_more_settings)
            setTextAppearance(com.google.android.material.R.style.TextAppearance_Material3_BodyMedium)
            layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
        })
        holder.expandArrow = ImageView(context).apply {
            setImageResource(R.drawable.rounded_keyboard_arrow_down_24)
        }
        header.addView(holder.expandArrow)

        holder.advancedContainer = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            visibility = View.GONE
        }
        header.setOnClickListener {
            val nextVisible = !holder.advancedContainer.isVisible
            holder.advancedContainer.isVisible = nextVisible
            holder.expandArrow.animate().rotation(if (nextVisible) 180f else 0f).setDuration(200).start()
        }

        root.addView(header)
        root.addView(holder.advancedContainer)
        return root
    }

    private fun createTemplateHelp(context: Context, holder: ViewHolder): View {
        val density = context.resources.displayMetrics.density
        return LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding((16 * density).toInt(), 0, (16 * density).toInt(), (8 * density).toInt())

            addView(TextView(context).apply {
                text = context.getString(R.string.label_vflow_system_find_calendar_events_template_variables)
                setTextAppearance(com.google.android.material.R.style.TextAppearance_Material3_BodySmall)
            })
            addView(ChipGroup(context).apply {
                setChipSpacingHorizontal((8 * density).toInt())
                listOf("{count}", "{search}", "{search[0]}", "{search[1]}", "{matched}").forEach { placeholder ->
                    addView(Chip(context).apply {
                        text = placeholder
                        isClickable = true
                        isCheckable = false
                        setOnClickListener { copyPlaceholder(context, placeholder) }
                    })
                }
            })
            addView(TextView(context).apply {
                text = context.getString(R.string.label_vflow_system_find_calendar_events_template_preview)
                setTextAppearance(com.google.android.material.R.style.TextAppearance_Material3_BodySmall)
                setPadding(0, (8 * density).toInt(), 0, 0)
            })
            holder.previewText = TextView(context).apply {
                setPadding((12 * density).toInt(), (8 * density).toInt(), (12 * density).toInt(), (8 * density).toInt())
            }
            addView(holder.previewText)
        }
    }

    private fun bindPreviewUpdates(holder: ViewHolder, onParametersChanged: () -> Unit) {
        findTextInputs(holder.keywordRow).forEach { input ->
            input.doAfterTextChanged {
                updatePreview(holder)
                onParametersChanged()
            }
        }
        findTextInputs(holder.reminderTemplateRow).forEach { input ->
            input.doAfterTextChanged {
                updatePreview(holder)
                onParametersChanged()
            }
        }
    }

    private fun updatePreview(holder: ViewHolder) {
        val keywordValue = StandardControlFactory.readValueFromInputRow(
            holder.keywordRow,
            CalendarEventReminderModule().getInputs().first { it.id == "keyword" }
        )
        val searchTerms = CalendarEventReminderSupport.parseSearchTerms(keywordValue)
            .ifEmpty { listOf("下班后", "晚上") }
        val templateValue = StandardControlFactory.readValueFromInputRow(
            holder.reminderTemplateRow,
            CalendarEventReminderModule().getInputs().first { it.id == "reminderTemplate" }
        )?.toString().orEmpty()
        val preview = CalendarEventReminderSupport.renderReminderText(
            template = templateValue,
            context = CalendarEventReminderTemplateContext(
                count = 1,
                searchTerms = searchTerms,
                cleanedTitles = listOf("拿快递")
            )
        )
        holder.previewText.text = preview.getOrElse { it.message.orEmpty() }
    }

    private fun copyPlaceholder(context: Context, placeholder: String) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        clipboard.setPrimaryClip(ClipData.newPlainText("vFlow calendar placeholder", placeholder))
        Toast.makeText(
            context,
            R.string.msg_vflow_system_find_calendar_events_placeholder_copied,
            Toast.LENGTH_SHORT
        ).show()
    }

    private fun findTextInputs(root: View): List<TextInputEditText> {
        val result = mutableListOf<TextInputEditText>()
        collectTextInputs(root, result)
        return result
    }

    private fun collectTextInputs(view: View, result: MutableList<TextInputEditText>) {
        if (view is TextInputEditText) {
            result.add(view)
        }
        if (view !is ViewGroup) return
        for (index in 0 until view.childCount) {
            collectTextInputs(view.getChildAt(index), result)
        }
    }

    override fun readFromEditor(holder: CustomEditorViewHolder): Map<String, Any?> {
        val h = holder as ViewHolder
        val inputs = CalendarEventReminderModule().getInputs().associateBy { it.id }
        return mapOf(
            "keyword" to StandardControlFactory.readValueFromInputRow(h.keywordRow, inputs.getValue("keyword")),
            "includeDescription" to StandardControlFactory.readValueFromInputRow(
                h.includeDescriptionRow,
                inputs.getValue("includeDescription")
            ),
            "reminderTemplate" to StandardControlFactory.readValueFromInputRow(
                h.reminderTemplateRow,
                inputs.getValue("reminderTemplate")
            )
        )
    }
}
