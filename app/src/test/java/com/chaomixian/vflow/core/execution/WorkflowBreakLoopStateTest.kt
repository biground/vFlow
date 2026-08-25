package com.chaomixian.vflow.core.execution

import com.chaomixian.vflow.core.workflow.module.logic.DO_WHILE_PAIRING_ID
import com.chaomixian.vflow.core.workflow.module.logic.FOREACH_PAIRING_ID
import com.chaomixian.vflow.core.workflow.module.logic.LOOP_PAIRING_ID
import com.chaomixian.vflow.core.workflow.module.logic.WHILE_PAIRING_ID
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Test
import java.util.Stack

class WorkflowBreakLoopStateTest {

    @Test
    fun breakFromCountLoopPopsOnlyItsState() {
        val outerState = LoopState.CountLoopState(totalIterations = 5)
        val states = Stack<LoopState>().apply {
            push(outerState)
            push(LoopState.CountLoopState(totalIterations = 3))
        }

        discardLoopStateForBreak(states, LOOP_PAIRING_ID)

        assertEquals(1, states.size)
        assertSame(outerState, states.peek())
    }

    @Test
    fun breakFromForEachLoopPopsOnlyItsState() {
        val outerState = LoopState.ForEachLoopState(emptyList())
        val states = Stack<LoopState>().apply {
            push(outerState)
            push(LoopState.ForEachLoopState(emptyList()))
        }

        discardLoopStateForBreak(states, FOREACH_PAIRING_ID)

        assertEquals(1, states.size)
        assertSame(outerState, states.peek())
    }

    @Test
    fun breakFromConditionLoopsKeepsStatefulOuterLoop() {
        val outerState = LoopState.CountLoopState(totalIterations = 3)
        val states = Stack<LoopState>().apply { push(outerState) }

        discardLoopStateForBreak(states, WHILE_PAIRING_ID)
        discardLoopStateForBreak(states, DO_WHILE_PAIRING_ID)

        assertEquals(1, states.size)
        assertSame(outerState, states.peek())
    }

    @Test
    fun breakDoesNotPopMismatchedLoopState() {
        val outerState = LoopState.CountLoopState(totalIterations = 3)
        val states = Stack<LoopState>().apply { push(outerState) }

        discardLoopStateForBreak(states, FOREACH_PAIRING_ID)

        assertEquals(1, states.size)
        assertSame(outerState, states.peek())
    }
}
