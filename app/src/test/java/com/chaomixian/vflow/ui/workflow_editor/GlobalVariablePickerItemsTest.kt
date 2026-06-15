package com.chaomixian.vflow.ui.workflow_editor

import com.chaomixian.vflow.core.types.basic.VNumber
import com.chaomixian.vflow.core.types.basic.VString
import org.junit.Assert.assertEquals
import org.junit.Test

class GlobalVariablePickerItemsTest {
    @Test
    fun `items are sorted and keep raw variable name for selection`() {
        val items = GlobalVariablePickerItems.fromVariables(
            mapOf(
                "mode" to VString("工作"),
                "Count" to VNumber(3)
            )
        )

        assertEquals(listOf("Count", "mode"), items.map { it.name })
        assertEquals(listOf("Count = 3", "mode = 工作"), items.map { it.label })
    }
}
