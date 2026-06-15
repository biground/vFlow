package com.chaomixian.vflow.core.workflow

object TriggerTestLogMessages {
    fun started(triggerName: String): String =
        "测试触发：开始检查「$triggerName」"

    fun permissionsPassed(): String =
        "测试触发：权限检查通过"

    fun permissionsFailed(permissionNames: String): String =
        "测试触发：权限检查失败：$permissionNames"

    fun triggerFiltersPassed(): String =
        "测试触发：触发器过滤条件检查通过"

    fun triggerFiltersBlocked(reason: String): String =
        "测试触发：触发器过滤条件不满足：$reason"

    fun workflowConstraintsPassed(): String =
        "测试触发：触发约束检查通过"

    fun workflowConstraintsBlocked(reason: String): String =
        "测试触发：触发约束不满足：$reason"

    fun workflowStarting(): String =
        "测试触发：触发器通过，开始执行工作流"
}
