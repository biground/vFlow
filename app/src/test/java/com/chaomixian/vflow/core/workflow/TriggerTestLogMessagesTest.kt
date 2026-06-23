package com.chaomixian.vflow.core.workflow

import org.junit.Assert.assertEquals
import org.junit.Test

class TriggerTestLogMessagesTest {
    @Test
    fun `formats trigger test step messages`() {
        assertEquals(
            "测试触发：开始检查「全局变量触发器」",
            TriggerTestLogMessages.started("全局变量触发器")
        )
        assertEquals(
            "测试触发：权限检查通过",
            TriggerTestLogMessages.permissionsPassed()
        )
        assertEquals(
            "测试触发：权限检查失败：通知权限、定位权限",
            TriggerTestLogMessages.permissionsFailed("通知权限、定位权限")
        )
        assertEquals(
            "测试触发：触发器过滤条件检查通过",
            TriggerTestLogMessages.triggerFiltersPassed()
        )
        assertEquals(
            "测试触发：触发器过滤条件不满足：全局变量 mode 不满足约束",
            TriggerTestLogMessages.triggerFiltersBlocked("全局变量 mode 不满足约束")
        )
        assertEquals(
            "测试触发：触发约束检查通过",
            TriggerTestLogMessages.workflowConstraintsPassed()
        )
        assertEquals(
            "测试触发：触发约束不满足：全局变量 mode 不满足约束",
            TriggerTestLogMessages.workflowConstraintsBlocked("全局变量 mode 不满足约束")
        )
        assertEquals(
            "测试触发：触发器通过，开始执行工作流",
            TriggerTestLogMessages.workflowStarting()
        )
    }
}
