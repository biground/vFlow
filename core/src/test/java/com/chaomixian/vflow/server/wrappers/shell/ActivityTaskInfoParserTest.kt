package com.chaomixian.vflow.server.wrappers.shell

import org.junit.Assert.assertEquals
import org.junit.Test

class ActivityTaskInfoParserTest {

    @Test
    fun `task info is parsed from public fields`() {
        val parsed = parseTaskInfo(FakeTaskInfo())

        assertEquals(42, parsed.getInt("taskId"))
        assertEquals(7, parsed.getInt("stackId"))
        assertEquals("com.example.top/TopActivity", parsed.getString("topActivity"))
        assertEquals("com.example.base", parsed.getString("packageName"))
    }

    @Test
    fun `legacy id is used when taskId field is absent`() {
        val parsed = parseTaskInfo(LegacyTaskInfo())

        assertEquals(9, parsed.getInt("taskId"))
        assertEquals(-1, parsed.getInt("stackId"))
    }

    private class FakeTaskInfo {
        @JvmField val taskId = 42
        @JvmField val stackId = 7
        @JvmField val topActivity = FakeComponent("com.example.top", "TopActivity")
        @JvmField val baseActivity = FakeComponent("com.example.base", "BaseActivity")
    }

    private class LegacyTaskInfo {
        @JvmField val id = 9
        @JvmField val topActivity: FakeComponent? = null
        @JvmField val baseActivity: FakeComponent? = null
    }

    private class FakeComponent(
        private val packageName: String,
        private val className: String
    ) {
        fun getPackageName(): String = packageName
        fun getClassName(): String = className
    }
}
