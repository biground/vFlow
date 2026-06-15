package com.chaomixian.vflow.ui.workflow_editor

import com.chaomixian.vflow.core.types.VObject

internal data class GlobalVariablePickerItem(
    val name: String,
    val label: String
)

internal object GlobalVariablePickerItems {
    fun fromVariables(variables: Map<String, VObject>): List<GlobalVariablePickerItem> {
        return variables.entries
            .sortedBy { (name, _) -> name.lowercase() }
            .map { (name, value) ->
                val valueText = value.asString().takeIf { it.isNotBlank() }
                GlobalVariablePickerItem(
                    name = name,
                    label = if (valueText == null) name else "$name = $valueText"
                )
            }
    }
}
