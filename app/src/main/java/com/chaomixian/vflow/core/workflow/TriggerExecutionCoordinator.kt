package com.chaomixian.vflow.core.workflow

import android.content.Context
import android.os.Parcelable
import com.chaomixian.vflow.core.execution.WorkflowExecutor
import com.chaomixian.vflow.core.logging.DebugLogger
import com.chaomixian.vflow.core.logging.LogEntry
import com.chaomixian.vflow.core.logging.LogManager
import com.chaomixian.vflow.core.logging.LogMessageKey
import com.chaomixian.vflow.core.logging.LogStatus
import com.chaomixian.vflow.core.logging.WorkflowDiagnosticLogFormatter
import com.chaomixian.vflow.core.module.ModuleRegistry
import com.chaomixian.vflow.core.workflow.model.Workflow
import com.chaomixian.vflow.core.workflow.model.TriggerSpec
import com.chaomixian.vflow.core.workflow.constraints.ConstraintEvaluationContext
import com.chaomixian.vflow.core.workflow.constraints.TriggerConstraintEvaluator
import com.chaomixian.vflow.permissions.Permission
import com.chaomixian.vflow.permissions.PermissionManager

object TriggerExecutionCoordinator {
    private const val TAG = "TriggerExecutionCoordinator"

    suspend fun recoverMissingPermissions(
        context: Context,
        workflow: Workflow
    ): List<Permission> {
        val appContext = context.applicationContext
        val missingPermissions = PermissionManager.getMissingPermissions(appContext, workflow)
        return recoverPermissionsIfPossible(appContext, missingPermissions)
    }

    suspend fun executeTrigger(
        context: Context,
        trigger: TriggerSpec,
        triggerData: Parcelable? = null
    ): Boolean {
        val appContext = context.applicationContext
        DebugLogger.workflowDiagnostic(
            TAG,
            "trigger-execute-request " + describeTrigger(trigger) +
                " triggerData=${WorkflowDiagnosticLogFormatter.formatValue(triggerData)}"
        )
        val remainingPermissions = recoverMissingPermissions(appContext, trigger.workflow)

        if (remainingPermissions.isNotEmpty()) {
            val permissionNames = remainingPermissions.joinToString { it.getLocalizedName(appContext) }
            DebugLogger.workflowDiagnostic(
                TAG,
                "trigger-blocked-missing-permissions ${describeTrigger(trigger)} permissions=$permissionNames"
            )
            DebugLogger.w(
                TAG,
                "触发器已命中，但工作流 '${trigger.workflowName}' 仍缺少权限: $permissionNames"
            )
            LogManager.addLog(
                LogEntry(
                    workflowId = trigger.workflowId,
                    workflowName = trigger.workflowName,
                    timestamp = System.currentTimeMillis(),
                    status = LogStatus.CANCELLED,
                    messageKey = LogMessageKey.TRIGGER_SKIPPED_MISSING_PERMISSIONS,
                    messageArgs = listOf(permissionNames)
                )
            )
            return false
        }
        DebugLogger.workflowDiagnostic(
            TAG,
            "trigger-permissions-passed " + describeTrigger(trigger)
        )

        DebugLogger.workflowDiagnostic(
            TAG,
            "trigger-filter-evaluate-start " + describeTrigger(trigger)
        )
        val triggerFilterResult = TriggerConstraintEvaluator.evaluate(
            context = ConstraintEvaluationContext.from(appContext),
            trigger = trigger.step
        )
        if (!triggerFilterResult.allowed) {
            val reason = triggerFilterResult.reason ?: "过滤条件不满足"
            DebugLogger.workflowDiagnostic(
                TAG,
                "trigger-filter-blocked ${describeTrigger(trigger)} reason=${
                    WorkflowDiagnosticLogFormatter.formatValue(reason)
                }"
            )
            DebugLogger.i(
                TAG,
                "触发器已命中，但工作流 '${trigger.workflowName}' 的触发器过滤条件不满足: $reason"
            )
            LogManager.addLog(
                LogEntry(
                    workflowId = trigger.workflowId,
                    workflowName = trigger.workflowName,
                    timestamp = System.currentTimeMillis(),
                    status = LogStatus.CANCELLED,
                    message = "触发器过滤条件不满足：$reason"
                )
            )
            return false
        }
        DebugLogger.workflowDiagnostic(
            TAG,
            "trigger-filter-passed " + describeTrigger(trigger)
        )

        DebugLogger.workflowDiagnostic(
            TAG,
            "workflow-constraints-evaluate-start ${describeTrigger(trigger)} " +
                "constraintCount=${trigger.workflow.triggerConstraints.size}"
        )
        val workflowConstraintResult = TriggerConstraintEvaluator.evaluateConstraints(
            context = ConstraintEvaluationContext.from(appContext),
            constraints = trigger.workflow.triggerConstraints
        )
        if (!workflowConstraintResult.allowed) {
            val reason = workflowConstraintResult.reason ?: "触发约束不满足"
            DebugLogger.workflowDiagnostic(
                TAG,
                "workflow-constraints-blocked ${describeTrigger(trigger)} reason=${
                    WorkflowDiagnosticLogFormatter.formatValue(reason)
                }"
            )
            DebugLogger.i(
                TAG,
                "触发器已命中，但工作流 '${trigger.workflowName}' 的触发约束不满足: $reason"
            )
            LogManager.addLog(
                LogEntry(
                    workflowId = trigger.workflowId,
                    workflowName = trigger.workflowName,
                    timestamp = System.currentTimeMillis(),
                    status = LogStatus.CANCELLED,
                    message = "触发约束不满足：$reason"
                )
            )
            return false
        }
        DebugLogger.workflowDiagnostic(
            TAG,
            "workflow-constraints-passed " + describeTrigger(trigger)
        )

        DebugLogger.workflowDiagnostic(
            TAG,
            "workflow-execution-dispatch " + describeTrigger(trigger)
        )
        WorkflowExecutor.execute(
            workflow = trigger.workflow,
            context = appContext,
            triggerData = triggerData,
            triggerStepId = trigger.stepId
        )
        return true
    }

    suspend fun executeTriggerTest(
        context: Context,
        trigger: TriggerSpec
    ): Boolean {
        val appContext = context.applicationContext
        val triggerName = ModuleRegistry.getModule(trigger.type)
            ?.metadata
            ?.getLocalizedName(appContext)
            ?: trigger.type

        addTriggerTestLog(
            trigger = trigger,
            status = LogStatus.SUCCESS,
            message = TriggerTestLogMessages.started(triggerName)
        )

        val remainingPermissions = recoverMissingPermissions(appContext, trigger.workflow)
        if (remainingPermissions.isNotEmpty()) {
            val permissionNames = remainingPermissions.joinToString("、") {
                it.getLocalizedName(appContext)
            }
            addTriggerTestLog(
                trigger = trigger,
                status = LogStatus.CANCELLED,
                message = TriggerTestLogMessages.permissionsFailed(permissionNames)
            )
            return false
        }
        addTriggerTestLog(
            trigger = trigger,
            status = LogStatus.SUCCESS,
            message = TriggerTestLogMessages.permissionsPassed()
        )

        val triggerFilterResult = TriggerConstraintEvaluator.evaluate(
            context = ConstraintEvaluationContext.from(appContext),
            trigger = trigger.step
        )
        if (!triggerFilterResult.allowed) {
            val reason = triggerFilterResult.reason ?: "过滤条件不满足"
            addTriggerTestLog(
                trigger = trigger,
                status = LogStatus.CANCELLED,
                message = TriggerTestLogMessages.triggerFiltersBlocked(reason)
            )
            return false
        }
        addTriggerTestLog(
            trigger = trigger,
            status = LogStatus.SUCCESS,
            message = TriggerTestLogMessages.triggerFiltersPassed()
        )

        val workflowConstraintResult = TriggerConstraintEvaluator.evaluateConstraints(
            context = ConstraintEvaluationContext.from(appContext),
            constraints = trigger.workflow.triggerConstraints
        )
        if (!workflowConstraintResult.allowed) {
            val reason = workflowConstraintResult.reason ?: "触发约束不满足"
            addTriggerTestLog(
                trigger = trigger,
                status = LogStatus.CANCELLED,
                message = TriggerTestLogMessages.workflowConstraintsBlocked(reason)
            )
            return false
        }
        addTriggerTestLog(
            trigger = trigger,
            status = LogStatus.SUCCESS,
            message = TriggerTestLogMessages.workflowConstraintsPassed()
        )
        addTriggerTestLog(
            trigger = trigger,
            status = LogStatus.SUCCESS,
            message = TriggerTestLogMessages.workflowStarting()
        )

        WorkflowExecutor.execute(
            workflow = trigger.workflow,
            context = appContext,
            triggerStepId = trigger.stepId
        )
        return true
    }

    private suspend fun recoverPermissionsIfPossible(
        context: Context,
        missingPermissions: List<Permission>
    ): List<Permission> {
        if (missingPermissions.isEmpty()) {
            return emptyList()
        }

        missingPermissions.forEach { permission ->
            runCatching {
                PermissionManager.autoGrantPermission(context, permission)
            }.onFailure { error ->
                DebugLogger.e(TAG, "自动恢复权限失败: ${permission.getLocalizedName(context)}", error)
            }
        }

        return missingPermissions.filterNot { PermissionManager.isGranted(context, it) }
    }

    private fun addTriggerTestLog(
        trigger: TriggerSpec,
        status: LogStatus,
        message: String
    ) {
        LogManager.addLog(
            LogEntry(
                workflowId = trigger.workflowId,
                workflowName = trigger.workflowName,
                timestamp = System.currentTimeMillis(),
                status = status,
                message = message
            )
        )
    }

    private fun describeTrigger(trigger: TriggerSpec): String {
        return WorkflowDiagnosticLogFormatter.formatKeyValues(
            mapOf(
                "workflowId" to trigger.workflowId,
                "workflow" to trigger.workflowName,
                "triggerId" to trigger.stepId,
                "triggerType" to trigger.type
            )
        )
    }
}
