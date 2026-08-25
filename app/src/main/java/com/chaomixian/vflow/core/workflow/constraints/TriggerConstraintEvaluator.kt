package com.chaomixian.vflow.core.workflow.constraints

import com.chaomixian.vflow.core.logging.DebugLogger
import com.chaomixian.vflow.core.logging.WorkflowDiagnosticLogFormatter
import com.chaomixian.vflow.core.module.ModuleRegistry
import com.chaomixian.vflow.core.workflow.model.ActionStep
import kotlinx.coroutines.CancellationException

object TriggerConstraintEvaluator {
    private const val TAG = "TriggerConstraintEvaluator"

    suspend fun evaluate(
        context: ConstraintEvaluationContext,
        trigger: ActionStep,
        allowedCosts: Set<ConstraintCost> = ConstraintCost.entries.toSet()
    ): TriggerConstraintEvaluationResult {
        return evaluateConstraints(
            context = context,
            constraints = trigger.constraints,
            allowedCosts = allowedCosts
        )
    }

    suspend fun evaluateConstraints(
        context: ConstraintEvaluationContext,
        constraints: List<ActionStep>,
        allowedCosts: Set<ConstraintCost> = ConstraintCost.entries.toSet()
    ): TriggerConstraintEvaluationResult {
        constraints.forEach { constraintStep ->
            if (constraintStep.isDisabled) {
                DebugLogger.workflowDiagnostic(
                    TAG,
                    "constraint-skipped-disabled " + describeConstraint(constraintStep)
                )
                return@forEach
            }

            val module = ModuleRegistry.getModule(constraintStep.moduleId) as? ConstraintModule
            if (module == null) {
                DebugLogger.workflowDiagnostic(
                    TAG,
                    "constraint-blocked-unknown " + describeConstraint(constraintStep)
                )
                return TriggerConstraintEvaluationResult.blocked(
                    constraintStep,
                    "未知约束：${constraintStep.moduleId}"
                )
            }

            if (module.constraintCost !in allowedCosts) {
                DebugLogger.workflowDiagnostic(
                    TAG,
                    "constraint-skipped-cost cost=${module.constraintCost} allowedCosts=$allowedCosts " +
                        describeConstraint(constraintStep)
                )
                return@forEach
            }

            DebugLogger.workflowDiagnostic(
                TAG,
                "constraint-evaluate-start cost=${module.constraintCost} " +
                    describeConstraint(constraintStep)
            )
            val result = try {
                module.evaluateConstraint(context, constraintStep)
            } catch (error: CancellationException) {
                throw error
            } catch (error: Throwable) {
                ConstraintResult.blocked("约束评估失败：${error.message ?: error::class.java.simpleName}")
            }

            if (!result.allowed) {
                DebugLogger.workflowDiagnostic(
                    TAG,
                    "constraint-blocked reason=${WorkflowDiagnosticLogFormatter.formatValue(result.reason)} " +
                        describeConstraint(constraintStep)
                )
                return TriggerConstraintEvaluationResult.blocked(
                    constraintStep,
                    result.reason ?: "约束不满足"
                )
            }

            DebugLogger.workflowDiagnostic(
                TAG,
                "constraint-allowed " + describeConstraint(constraintStep)
            )
        }

        return TriggerConstraintEvaluationResult.allowed()
    }

    suspend fun evaluateLowCost(
        context: ConstraintEvaluationContext,
        trigger: ActionStep
    ): TriggerConstraintEvaluationResult {
        return evaluate(
            context = context,
            trigger = trigger,
            allowedCosts = setOf(ConstraintCost.LOW, ConstraintCost.MEDIUM)
        )
    }

    private fun describeConstraint(step: ActionStep): String {
        return WorkflowDiagnosticLogFormatter.formatKeyValues(
            mapOf(
                "constraintId" to step.id,
                "moduleId" to step.moduleId,
                "parameters" to step.parameters
            )
        )
    }
}
