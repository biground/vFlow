package com.chaomixian.vflow.ui.workflow_editor

import com.chaomixian.vflow.core.types.VObject

internal data class GlobalVariablePickerItem(
    val name: String,
    val label: String,
    val selectedValue: String
)

internal object GlobalVariablePickerItems {
    fun fromVariables(variables: Map<String, VObject>): List<GlobalVariablePickerItem> {
        return variables.entries
            .sortedBy { it.key.lowercase() }
            .map { (name, value) ->
                val valueText = value.asString()
                GlobalVariablePickerItem(
                    name = name,
                    label = if (valueText.isBlank()) name else "$name · $valueText",
                    selectedValue = name
                )
            }
    }
}
