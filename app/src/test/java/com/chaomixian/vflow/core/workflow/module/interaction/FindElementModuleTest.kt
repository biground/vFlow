package com.chaomixian.vflow.core.workflow.module.interaction

import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.regex.PatternSyntaxException

class FindElementModuleTest {
    @Test
    fun `regular filtering keeps a match with matching descendants`() {
        assertTrue(shouldEmitFindElementMatch(onlyLeafNodes = false, hasMatchingDescendant = true))
    }

    @Test
    fun `leaf filtering emits only matches without matching descendants`() {
        assertTrue(shouldEmitFindElementMatch(onlyLeafNodes = true, hasMatchingDescendant = false))
        assertFalse(shouldEmitFindElementMatch(onlyLeafNodes = true, hasMatchingDescendant = true))
    }

    @Test
    fun `non-regex matching does not compile a pattern`() {
        assertNull(compileFindElementRegex("target", FindElementModule.MATCH_CONTAINS))
    }

    @Test
    fun `compiled regex keeps case-insensitive find semantics across matches`() {
        val regex = compileFindElementRegex("target-[0-9]+", FindElementModule.MATCH_REGEX)!!

        assertTrue(regex.matcher("prefix TARGET-12 suffix").find())
        assertTrue(regex.matcher("target-34").find())
        assertFalse(regex.matcher("target-x").find())
    }

    @Test
    fun `invalid regex fails at the compilation boundary`() {
        assertThrows(PatternSyntaxException::class.java) {
            compileFindElementRegex("[", FindElementModule.MATCH_REGEX)
        }
    }
}
