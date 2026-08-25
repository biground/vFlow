package com.chaomixian.vflow.server.wrappers.shell

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class IActivityManagerWrapperTest {

    @Test
    fun `force stop reports successful reflection invocation`() {
        val service = FakeActivityManager()
        val method = service.javaClass.getDeclaredMethod(
            "forceStopPackage",
            String::class.java,
            Int::class.javaPrimitiveType
        )

        assertTrue(invokeForceStopPackage(service, method, "com.example.target"))
    }

    @Test
    fun `force stop reports failed reflection invocation`() {
        val service = FakeActivityManager()
        val method = service.javaClass.getDeclaredMethod(
            "failingForceStopPackage",
            String::class.java,
            Int::class.javaPrimitiveType
        )

        assertFalse(invokeForceStopPackage(service, method, "com.example.target"))
    }

    private class FakeActivityManager {
        @Suppress("UNUSED_PARAMETER")
        fun forceStopPackage(packageName: String, userId: Int) = Unit

        @Suppress("UNUSED_PARAMETER")
        fun failingForceStopPackage(packageName: String, userId: Int) {
            error("binder failure")
        }
    }
}
