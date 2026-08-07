package com.chaomixian.vflow.core.workflow.module.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class RandomVariableModuleTest {

    @Test
    fun calculateRandomStepCount_preservesRangesLargerThanInt() {
        assertEquals(
            4_294_967_294L,
            calculateRandomStepCount(min = 0.0, max = 4_294_967_294.0, step = 1.0)
        )
    }

    @Test
    fun calculateRandomStepCount_preservesFractionalStepSemantics() {
        assertEquals(4L, calculateRandomStepCount(min = 1.0, max = 2.0, step = 0.25))
    }

    @Test
    fun calculateRandomStepCount_rejectsUnrepresentableRanges() {
        assertNull(calculateRandomStepCount(min = Double.NaN, max = 1.0, step = 1.0))
        assertNull(calculateRandomStepCount(min = 0.0, max = Double.MAX_VALUE, step = 1.0))
    }
}
