package com.chaomixian.vflow.ui.workflow_editor

import com.chaomixian.vflow.core.types.VObjectFactory
import org.junit.Assert.assertEquals
import org.junit.Test

class GlobalVariablePickerItemsTest {

    @Test
    fun `fromVariables sorts names and keeps variable name as selected value`() {
        val items = GlobalVariablePickerItems.fromVariables(
            mapOf(
                "work_mode" to VObjectFactory.from("休息"),
                "battery" to VObjectFactory.from(80)
            )
        )

        assertEquals(listOf("battery", "work_mode"), items.map { it.name })
        assertEquals(listOf("battery", "work_mode"), items.map { it.selectedValue })
        assertEquals("battery · 80", items.first().label)
    }
}
