package com.chaomixian.vflow.core.workflow.module.data

import com.chaomixian.vflow.R
import org.junit.Assert.assertEquals
import org.junit.Test

class LoadVariablesModuleUIProviderTest {

    @Test
    fun helpText_matchesRestoredMode() {
        assertEquals(R.string.help_load_variables_share, loadVariablesHelpTextRes(isCopyMode = false))
        assertEquals(R.string.help_load_variables_copy, loadVariablesHelpTextRes(isCopyMode = true))
    }
}
