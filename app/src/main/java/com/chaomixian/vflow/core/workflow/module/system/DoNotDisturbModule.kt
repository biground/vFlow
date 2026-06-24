package com.chaomixian.vflow.core.workflow.module.system

import android.app.AutomaticZenRule
import android.app.NotificationManager
import android.content.ComponentName
import android.content.Context
import android.net.Uri
import android.os.Build
import android.service.notification.Condition
import android.service.notification.ZenPolicy
import com.chaomixian.vflow.R
import com.chaomixian.vflow.core.execution.ExecutionContext
import com.chaomixian.vflow.core.module.ActionMetadata
import com.chaomixian.vflow.core.module.AiModuleRiskLevel
import com.chaomixian.vflow.core.module.BaseModule
import com.chaomixian.vflow.core.module.ExecutionResult
import com.chaomixian.vflow.core.module.InputDefinition
import com.chaomixian.vflow.core.module.InputStyle
import com.chaomixian.vflow.core.module.OutputDefinition
import com.chaomixian.vflow.core.module.ParameterType
import com.chaomixian.vflow.core.module.ProgressUpdate
import com.chaomixian.vflow.core.module.directToolMetadata
import com.chaomixian.vflow.core.module.normalizeEnumValue
import com.chaomixian.vflow.core.types.VTypeRegistry
import com.chaomixian.vflow.core.types.basic.VBoolean
import com.chaomixian.vflow.core.workflow.model.ActionStep
import com.chaomixian.vflow.permissions.PermissionManager
import com.chaomixian.vflow.ui.main.MainActivity
import com.chaomixian.vflow.ui.workflow_editor.PillUtil

class DoNotDisturbModule : BaseModule() {

    internal data class ZenPolicyPlan(
        val allowMedia: Boolean,
        val allowAlarms: Boolean,
        val allowSystem: Boolean,
        val hideVisualEffects: Boolean
    )

    companion object {
        const val ACTION_TOGGLE = "toggle"
        const val ACTION_ON = "on"
        const val ACTION_OFF = "off"
        const val SCOPE_NOTIFICATIONS_AND_RINGER = "notifications_and_ringer"
        const val SCOPE_FULL_SILENCE = "full_silence"

        private val ACTION_LEGACY_MAP = mapOf(
            "切换" to ACTION_TOGGLE,
            "开启" to ACTION_ON,
            "打开" to ACTION_ON,
            "关闭" to ACTION_OFF
        )

        private val SCOPE_LEGACY_MAP = mapOf(
            "仅通知和铃声" to SCOPE_NOTIFICATIONS_AND_RINGER,
            "通知和铃声" to SCOPE_NOTIFICATIONS_AND_RINGER,
            "完全静音" to SCOPE_FULL_SILENCE
        )

        private const val PREFS_NAME = "vflow_do_not_disturb"
        private const val PREF_RULE_ID = "automatic_zen_rule_id"
        private const val CONDITION_SCHEME = "vflow"
        private const val CONDITION_HOST = "do_not_disturb"
    }

    override val id = "vflow.system.do_not_disturb"

    override val metadata = ActionMetadata(
        name = "免打扰模式",
        nameStringRes = R.string.module_vflow_system_do_not_disturb_name,
        description = "通过 vFlow 自动规则开启、关闭或切换免打扰模式。",
        descriptionStringRes = R.string.module_vflow_system_do_not_disturb_desc,
        iconRes = R.drawable.rounded_notifications_unread_24,
        category = "应用与系统",
        categoryId = "device"
    )

    override val aiMetadata = directToolMetadata(
        riskLevel = AiModuleRiskLevel.STANDARD,
        directToolDescription = "Turn vFlow's Android Do Not Disturb automatic rule on, off, or toggle it.",
        workflowStepDescription = "Change vFlow's Android Do Not Disturb automatic rule.",
        inputHints = mapOf(
            "action" to "Use canonical values: toggle, on, or off.",
            "scope" to "Use notifications_and_ringer to silence notifications and ringer while preserving media, or full_silence to block all interruptions."
        ),
        requiredInputIds = setOf("action")
    )

    override val requiredPermissions = listOf(PermissionManager.NOTIFICATION_POLICY)

    override fun getInputs(): List<InputDefinition> = listOf(
        InputDefinition(
            id = "action",
            name = "操作",
            nameStringRes = R.string.param_vflow_system_do_not_disturb_action_name,
            staticType = ParameterType.ENUM,
            defaultValue = ACTION_TOGGLE,
            options = listOf(ACTION_TOGGLE, ACTION_ON, ACTION_OFF),
            optionsStringRes = listOf(
                R.string.option_vflow_system_do_not_disturb_toggle,
                R.string.option_vflow_system_do_not_disturb_on,
                R.string.option_vflow_system_do_not_disturb_off
            ),
            legacyValueMap = ACTION_LEGACY_MAP,
            inputStyle = InputStyle.CHIP_GROUP
        ),
        InputDefinition(
            id = "scope",
            name = "勿扰范围",
            nameStringRes = R.string.param_vflow_system_do_not_disturb_scope_name,
            staticType = ParameterType.ENUM,
            defaultValue = SCOPE_NOTIFICATIONS_AND_RINGER,
            options = listOf(SCOPE_NOTIFICATIONS_AND_RINGER, SCOPE_FULL_SILENCE),
            optionsStringRes = listOf(
                R.string.option_vflow_system_do_not_disturb_scope_notifications_and_ringer,
                R.string.option_vflow_system_do_not_disturb_scope_full_silence
            ),
            legacyValueMap = SCOPE_LEGACY_MAP,
            inputStyle = InputStyle.CHIP_GROUP
        )
    )

    override fun getOutputs(step: ActionStep?): List<OutputDefinition> = listOf(
        OutputDefinition(
            id = "success",
            name = "是否成功",
            typeName = VTypeRegistry.BOOLEAN.id,
            nameStringRes = R.string.output_vflow_system_do_not_disturb_success_name
        ),
        OutputDefinition(
            id = "enabled",
            name = "vFlow 勿扰规则已开启",
            typeName = VTypeRegistry.BOOLEAN.id,
            nameStringRes = R.string.output_vflow_system_do_not_disturb_enabled_name
        )
    )

    override fun getSummary(context: Context, step: ActionStep): CharSequence {
        val action = getInputs().normalizeEnumValue(
            "action",
            step.parameters["action"] as? String,
            ACTION_TOGGLE
        ) ?: ACTION_TOGGLE
        val scope = resolveScope(step.parameters["scope"] as? String)
        val displayText = getActionDisplayName(context, action)
        val actionPill = PillUtil.Pill(displayText, "action", isModuleOption = true)
        val scopePill = PillUtil.Pill(getScopeDisplayName(context, scope), "scope", isModuleOption = true)
        return PillUtil.buildSpannable(context, "${metadata.getLocalizedName(context)}: ", actionPill, ", ", scopePill)
    }

    override suspend fun execute(
        context: ExecutionContext,
        onProgress: suspend (ProgressUpdate) -> Unit
    ): ExecutionResult {
        val action = getInputs().normalizeEnumValue(
            "action",
            context.getVariable("action").asString(),
            ACTION_TOGGLE
        ) ?: ACTION_TOGGLE
        val scope = resolveScope(context.getVariable("scope").asString())

        val notificationManager = context.applicationContext
            .getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (!notificationManager.isNotificationPolicyAccessGranted) {
            return ExecutionResult.Failure(
                appContext.getString(R.string.error_vflow_system_do_not_disturb_permission_missing),
                appContext.getString(R.string.error_vflow_system_do_not_disturb_permission_missing_desc)
            )
        }

        val actionName = getActionDisplayName(context.applicationContext, action)
        onProgress(ProgressUpdate(appContext.getString(R.string.msg_vflow_system_do_not_disturb_setting, actionName)))

        return try {
            val enabled = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.VANILLA_ICE_CREAM) {
                val ruleId = ensureRule(context.applicationContext, notificationManager, scope)
                    ?: return ExecutionResult.Failure(
                        appContext.getString(R.string.error_vflow_system_do_not_disturb_set_failed),
                        appContext.getString(R.string.error_vflow_system_do_not_disturb_rule_create_failed)
                    )
                val currentState = getRuleState(notificationManager, ruleId)
                val targetState = resolveTargetState(currentState, action)
                    ?: return ExecutionResult.Failure(
                        appContext.getString(R.string.error_vflow_system_do_not_disturb_invalid_action),
                        appContext.getString(R.string.error_vflow_system_do_not_disturb_invalid_action_detail, action)
                    )
                val enabled = targetState == Condition.STATE_TRUE
                notificationManager.setAutomaticZenRuleState(
                    ruleId,
                    Condition(
                        conditionId(context.applicationContext),
                        getConditionSummary(context.applicationContext, enabled),
                        targetState,
                        Condition.SOURCE_USER_ACTION
                    )
                )
                enabled
            } else {
                val targetFilter = resolveLegacyTargetFilter(
                    notificationManager.currentInterruptionFilter,
                    action,
                    scope
                ) ?: return ExecutionResult.Failure(
                    appContext.getString(R.string.error_vflow_system_do_not_disturb_invalid_action),
                    appContext.getString(R.string.error_vflow_system_do_not_disturb_invalid_action_detail, action)
                )
                if (targetFilter == NotificationManager.INTERRUPTION_FILTER_PRIORITY) {
                    resolveLegacyNotificationPolicy(scope)?.let(notificationManager::setNotificationPolicy)
                }
                notificationManager.setInterruptionFilter(targetFilter)
                targetFilter != NotificationManager.INTERRUPTION_FILTER_ALL
            }
            onProgress(ProgressUpdate(appContext.getString(R.string.msg_vflow_system_do_not_disturb_completed)))
            ExecutionResult.Success(
                mapOf(
                    "success" to VBoolean(true),
                    "enabled" to VBoolean(enabled)
                )
            )
        } catch (e: SecurityException) {
            ExecutionResult.Failure(
                appContext.getString(R.string.error_vflow_system_do_not_disturb_set_failed),
                e.localizedMessage ?: appContext.getString(R.string.error_vflow_system_do_not_disturb_unknown)
            )
        } catch (e: Exception) {
            ExecutionResult.Failure(
                appContext.getString(R.string.error_vflow_system_do_not_disturb_set_failed),
                e.localizedMessage ?: appContext.getString(R.string.error_vflow_system_do_not_disturb_unknown)
            )
        }
    }

    internal fun resolveScope(rawScope: String?): String {
        return getInputs().normalizeEnumValue(
            "scope",
            rawScope,
            SCOPE_NOTIFICATIONS_AND_RINGER
        ) ?: SCOPE_NOTIFICATIONS_AND_RINGER
    }

    internal fun resolveTargetState(currentState: Int, action: String): Int? {
        return when (action) {
            ACTION_ON -> Condition.STATE_TRUE
            ACTION_OFF -> Condition.STATE_FALSE
            ACTION_TOGGLE -> if (currentState == Condition.STATE_TRUE) {
                Condition.STATE_FALSE
            } else {
                Condition.STATE_TRUE
            }
            else -> null
        }
    }

    internal fun resolveLegacyTargetFilter(
        currentFilter: Int,
        action: String,
        scope: String = SCOPE_NOTIFICATIONS_AND_RINGER
    ): Int? {
        return when (action) {
            ACTION_ON -> interruptionFilterForScope(scope)
            ACTION_OFF -> NotificationManager.INTERRUPTION_FILTER_ALL
            ACTION_TOGGLE -> if (currentFilter == NotificationManager.INTERRUPTION_FILTER_ALL) {
                interruptionFilterForScope(scope)
            } else {
                NotificationManager.INTERRUPTION_FILTER_ALL
            }
            else -> null
        }
    }

    private fun ensureRule(context: Context, notificationManager: NotificationManager, scope: String): String? {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val existingRuleId = prefs.getString(PREF_RULE_ID, null)
        val existingRule = existingRuleId?.let(notificationManager::getAutomaticZenRule)
        if (existingRuleId != null && existingRule != null) {
            syncRule(context, notificationManager, existingRuleId, existingRule, scope)
            return existingRuleId
        }

        val rule = createAutomaticZenRule(context, scope)
        val ruleId = notificationManager.addAutomaticZenRule(rule)
        if (ruleId != null) {
            prefs.edit().putString(PREF_RULE_ID, ruleId).apply()
        }
        return ruleId
    }

    internal fun createAutomaticZenRule(
        context: Context,
        scope: String = SCOPE_NOTIFICATIONS_AND_RINGER
    ): AutomaticZenRule {
        return createAutomaticZenRule(
            context.getString(R.string.module_vflow_system_do_not_disturb_name),
            context.packageName,
            scope
        )
    }

    internal fun createAutomaticZenRule(
        ruleName: String,
        packageName: String,
        scope: String = SCOPE_NOTIFICATIONS_AND_RINGER
    ): AutomaticZenRule {
        return AutomaticZenRule(
            ruleName,
            null,
            createRuleConfigurationActivity(packageName),
            conditionId(packageName),
            createZenPolicy(scope),
            interruptionFilterForScope(scope),
            true
        )
    }

    private fun syncRule(
        context: Context,
        notificationManager: NotificationManager,
        ruleId: String,
        rule: AutomaticZenRule,
        scope: String
    ) {
        rule.setConditionId(conditionId(context))
        rule.setConfigurationActivity(createRuleConfigurationActivity(context.packageName))
        rule.setInterruptionFilter(interruptionFilterForScope(scope))
        rule.setZenPolicy(createZenPolicy(scope))
        rule.setEnabled(true)
        notificationManager.updateAutomaticZenRule(ruleId, rule)
    }

    internal fun createZenPolicy(scope: String): ZenPolicy {
        val plan = resolveZenPolicyPlan(scope)
        val builder = ZenPolicy.Builder().disallowAllSounds()
        if (plan.allowMedia) {
            builder.allowMedia(true)
        }
        if (plan.allowAlarms) {
            builder.allowAlarms(true)
        }
        if (plan.allowSystem) {
            builder.allowSystem(true)
        }
        if (plan.hideVisualEffects) {
            builder.hideAllVisualEffects()
        }
        return builder.build()
    }

    internal fun resolveZenPolicyPlan(scope: String): ZenPolicyPlan {
        return if (scope == SCOPE_FULL_SILENCE) {
            ZenPolicyPlan(
                allowMedia = false,
                allowAlarms = false,
                allowSystem = false,
                hideVisualEffects = true
            )
        } else {
            ZenPolicyPlan(
                allowMedia = true,
                allowAlarms = true,
                allowSystem = true,
                hideVisualEffects = true
            )
        }
    }

    internal fun resolveLegacyNotificationPolicy(scope: String): NotificationManager.Policy? {
        if (scope == SCOPE_FULL_SILENCE) return null
        val priorityCategories =
            NotificationManager.Policy.PRIORITY_CATEGORY_ALARMS or
                NotificationManager.Policy.PRIORITY_CATEGORY_MEDIA or
                NotificationManager.Policy.PRIORITY_CATEGORY_SYSTEM
        val suppressedVisualEffects =
            NotificationManager.Policy.SUPPRESSED_EFFECT_FULL_SCREEN_INTENT or
                NotificationManager.Policy.SUPPRESSED_EFFECT_LIGHTS or
                NotificationManager.Policy.SUPPRESSED_EFFECT_PEEK or
                NotificationManager.Policy.SUPPRESSED_EFFECT_STATUS_BAR or
                NotificationManager.Policy.SUPPRESSED_EFFECT_BADGE or
                NotificationManager.Policy.SUPPRESSED_EFFECT_AMBIENT or
                NotificationManager.Policy.SUPPRESSED_EFFECT_NOTIFICATION_LIST
        return NotificationManager.Policy(
            priorityCategories,
            NotificationManager.Policy.PRIORITY_SENDERS_STARRED,
            NotificationManager.Policy.PRIORITY_SENDERS_STARRED,
            suppressedVisualEffects
        )
    }

    internal fun interruptionFilterForScope(scope: String): Int {
        return if (scope == SCOPE_FULL_SILENCE) {
            NotificationManager.INTERRUPTION_FILTER_NONE
        } else {
            NotificationManager.INTERRUPTION_FILTER_PRIORITY
        }
    }

    internal fun createRuleConfigurationActivity(packageName: String): ComponentName {
        return ComponentName(packageName, ruleConfigurationActivityClassName())
    }

    internal fun ruleConfigurationActivityClassName(): String {
        return MainActivity::class.java.name
    }

    private fun getRuleState(notificationManager: NotificationManager, ruleId: String): Int {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.VANILLA_ICE_CREAM) {
            notificationManager.getAutomaticZenRuleState(ruleId)
        } else if (notificationManager.currentInterruptionFilter == NotificationManager.INTERRUPTION_FILTER_ALL) {
            Condition.STATE_FALSE
        } else {
            Condition.STATE_TRUE
        }
    }

    private fun conditionId(context: Context): Uri {
        return conditionId(context.packageName)
    }

    private fun conditionId(packageName: String): Uri {
        return Uri.Builder()
            .scheme(CONDITION_SCHEME)
            .authority(CONDITION_HOST)
            .appendPath(packageName)
            .build()
    }

    private fun getConditionSummary(context: Context, enabled: Boolean): String {
        return if (enabled) {
            context.getString(R.string.msg_vflow_system_do_not_disturb_rule_enabled)
        } else {
            context.getString(R.string.msg_vflow_system_do_not_disturb_rule_disabled)
        }
    }

    private fun getActionDisplayName(context: Context, action: String): String {
        return when (action) {
            ACTION_ON -> context.getString(R.string.option_vflow_system_do_not_disturb_on)
            ACTION_OFF -> context.getString(R.string.option_vflow_system_do_not_disturb_off)
            else -> context.getString(R.string.option_vflow_system_do_not_disturb_toggle)
        }
    }

    private fun getScopeDisplayName(context: Context, scope: String): String {
        return when (scope) {
            SCOPE_FULL_SILENCE -> context.getString(R.string.option_vflow_system_do_not_disturb_scope_full_silence)
            else -> context.getString(R.string.option_vflow_system_do_not_disturb_scope_notifications_and_ringer)
        }
    }
}
