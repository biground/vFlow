// 文件: main/java/com/chaomixian/vflow/core/workflow/module/system/TextToSpeechModule.kt
// 描述: TTS文本转语音模块，使用Android系统自带的TextToSpeech API朗读文本
package com.chaomixian.vflow.core.workflow.module.system

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.provider.Settings
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import com.chaomixian.vflow.R
import com.chaomixian.vflow.core.execution.ExecutionContext
import com.chaomixian.vflow.core.execution.VariableResolver
import com.chaomixian.vflow.core.logging.DebugLogger
import com.chaomixian.vflow.core.module.*
import com.chaomixian.vflow.core.types.VTypeRegistry
import com.chaomixian.vflow.core.types.basic.VBoolean
import com.chaomixian.vflow.core.workflow.model.ActionStep
import com.chaomixian.vflow.ui.workflow_editor.PillUtil
import kotlinx.coroutines.CancellableContinuation
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withTimeout
import kotlinx.coroutines.withTimeoutOrNull
import java.util.*
import kotlin.coroutines.resume
import kotlin.math.max

/**
 * TTS文本转语音模块
 * 使用Android系统自带的TextToSpeech API将文本转换为语音并朗读
 */
class TextToSpeechModule : BaseModule() {
    companion object {
        private const val LANGUAGE_AUTO = "auto"
        private const val LANGUAGE_ZH_CN = "zh-CN"
        private const val LANGUAGE_EN_US = "en-US"
        private const val LANGUAGE_EN_GB = "en-GB"
        private const val LANGUAGE_JA_JP = "ja-JP"
        private const val LANGUAGE_KO_KR = "ko-KR"
        private const val LANGUAGE_FR_FR = "fr-FR"
        private const val LANGUAGE_DE_DE = "de-DE"
        private const val LANGUAGE_ES_ES = "es-ES"
        private const val LANGUAGE_IT_IT = "it-IT"
        private const val LANGUAGE_RU_RU = "ru-RU"
        private const val LANGUAGE_TH_TH = "th-TH"
        private const val LANGUAGE_AR_SA = "ar-SA"

        private const val QUEUE_FLUSH = "flush"
        private const val QUEUE_ADD = "add"

        internal const val EXECUTION_MODE_BLOCKING = "blocking"
        internal const val EXECUTION_MODE_NON_BLOCKING = "non_blocking"

        private val LANGUAGE_OPTIONS = listOf(
            LANGUAGE_AUTO,
            LANGUAGE_ZH_CN,
            LANGUAGE_EN_US,
            LANGUAGE_EN_GB,
            LANGUAGE_JA_JP,
            LANGUAGE_KO_KR,
            LANGUAGE_FR_FR,
            LANGUAGE_DE_DE,
            LANGUAGE_ES_ES,
            LANGUAGE_IT_IT,
            LANGUAGE_RU_RU,
            LANGUAGE_TH_TH,
            LANGUAGE_AR_SA
        )

        private val QUEUE_OPTIONS = listOf(QUEUE_FLUSH, QUEUE_ADD)
        private val EXECUTION_MODE_OPTIONS = listOf(EXECUTION_MODE_BLOCKING, EXECUTION_MODE_NON_BLOCKING)

        private val LANGUAGE_LEGACY_MAP = mapOf(
            "自动" to LANGUAGE_AUTO,
            "中文（中国）" to LANGUAGE_ZH_CN,
            "英语（美国）" to LANGUAGE_EN_US,
            "英语（英国）" to LANGUAGE_EN_GB,
            "日语" to LANGUAGE_JA_JP,
            "韩语" to LANGUAGE_KO_KR,
            "法语" to LANGUAGE_FR_FR,
            "德语" to LANGUAGE_DE_DE,
            "西班牙语" to LANGUAGE_ES_ES,
            "意大利语" to LANGUAGE_IT_IT,
            "俄语" to LANGUAGE_RU_RU,
            "泰语" to LANGUAGE_TH_TH,
            "阿拉伯语" to LANGUAGE_AR_SA
        )

        private val QUEUE_LEGACY_MAP = mapOf(
            "替换" to QUEUE_FLUSH,
            "追加" to QUEUE_ADD
        )

        private val EXECUTION_MODE_LEGACY_MAP = mapOf(
            "阻塞" to EXECUTION_MODE_BLOCKING,
            "Blocking" to EXECUTION_MODE_BLOCKING,
            "等待朗读完成" to EXECUTION_MODE_BLOCKING,
            "Wait for Completion" to EXECUTION_MODE_BLOCKING,
            "非阻塞" to EXECUTION_MODE_NON_BLOCKING,
            "Non-blocking" to EXECUTION_MODE_NON_BLOCKING,
            "Non-blocking Mode" to EXECUTION_MODE_NON_BLOCKING
        )

        internal val EXECUTION_MODE_INPUT_DEFINITION = InputDefinition(
            id = "executionMode",
            name = "执行模式",
            staticType = ParameterType.ENUM,
            defaultValue = EXECUTION_MODE_BLOCKING,
            options = EXECUTION_MODE_OPTIONS,
            inputStyle = InputStyle.CHIP_GROUP,
            isFolded = true,
            acceptsMagicVariable = false,
            nameStringRes = R.string.param_vflow_device_text_to_speech_execution_mode_name,
            optionsStringRes = listOf(
                R.string.option_vflow_device_text_to_speech_execution_blocking,
                R.string.option_vflow_device_text_to_speech_execution_non_blocking
            ),
            legacyValueMap = EXECUTION_MODE_LEGACY_MAP
        )

        private const val TTS_INIT_TIMEOUT_MS = 5_000L
        private const val SETTING_TTS_DEFAULT_SYNTH = "tts_default_synth"

        internal fun shouldAwaitCompletion(
            rawExecutionMode: String?,
            legacyAwaitCompletion: Boolean?
        ): Boolean {
            return when (EXECUTION_MODE_INPUT_DEFINITION.normalizeEnumValueOrNull(rawExecutionMode)) {
                EXECUTION_MODE_BLOCKING -> true
                EXECUTION_MODE_NON_BLOCKING -> false
                else -> legacyAwaitCompletion ?: true
            }
        }
    }

    override val id = "vflow.device.text_to_speech"

    override val metadata = ActionMetadata(
        name = "朗读文本",
        nameStringRes = R.string.module_vflow_device_text_to_speech_name,
        description = "使用Android系统自带的TTS引擎将文本转换为语音并朗读",
        descriptionStringRes = R.string.module_vflow_device_text_to_speech_desc,
        iconRes = R.drawable.rounded_text_to_speech_24,
        category = "应用与系统",
        categoryId = "device"
    )

    override val aiMetadata = directToolMetadata(
        riskLevel = AiModuleRiskLevel.STANDARD,
        directToolDescription = "Speak text aloud with Android text-to-speech.",
        workflowStepDescription = "Speak text aloud with Android text-to-speech, with optional language, rate, pitch, and queue settings.",
        inputHints = mapOf(
            "text" to "Text content to read aloud.",
            "language" to "Optional canonical language code such as auto, zh-CN, or en-US.",
            "speechRate" to "Optional speaking speed multiplier, usually around 1.0.",
            "pitch" to "Optional voice pitch multiplier, usually around 1.0.",
            "queueMode" to "Use flush to replace current speech or add to queue.",
            "executionMode" to "Use blocking if later steps should wait for speech to finish, or non_blocking to continue immediately."
        ),
        requiredInputIds = setOf("text")
    )

    override fun getInputs(): List<InputDefinition> = listOf(
        // 基础参数：要朗读的文本
        InputDefinition(
            id = "text",
            name = "要朗读的文本",
            staticType = ParameterType.STRING,
            defaultValue = "",
            hint = "输入要朗读的文本内容",
            supportsRichText = true,
            acceptsMagicVariable = true,
            acceptsNamedVariable = true,
            acceptedMagicVariableTypes = setOf(VTypeRegistry.STRING.id),
            nameStringRes = R.string.param_vflow_device_text_to_speech_text_name
        ),

        // 高级设置：语言
        InputDefinition(
            id = "language",
            name = "语言",
            staticType = ParameterType.ENUM,
            defaultValue = LANGUAGE_AUTO,
            options = LANGUAGE_OPTIONS,
            inputStyle = InputStyle.CHIP_GROUP,
            isFolded = true,
            nameStringRes = R.string.param_vflow_device_text_to_speech_language_name,
            optionsStringRes = listOf(
                R.string.option_vflow_device_text_to_speech_language_auto,
                R.string.option_vflow_device_text_to_speech_language_zh_cn,
                R.string.option_vflow_device_text_to_speech_language_en_us,
                R.string.option_vflow_device_text_to_speech_language_en_gb,
                R.string.option_vflow_device_text_to_speech_language_ja_jp,
                R.string.option_vflow_device_text_to_speech_language_ko_kr,
                R.string.option_vflow_device_text_to_speech_language_fr_fr,
                R.string.option_vflow_device_text_to_speech_language_de_de,
                R.string.option_vflow_device_text_to_speech_language_es_es,
                R.string.option_vflow_device_text_to_speech_language_it_it,
                R.string.option_vflow_device_text_to_speech_language_ru_ru,
                R.string.option_vflow_device_text_to_speech_language_th_th,
                R.string.option_vflow_device_text_to_speech_language_ar_sa
            ),
            legacyValueMap = LANGUAGE_LEGACY_MAP
        ),

        // 高级设置：语速
        InputDefinition(
            id = "speechRate",
            name = "语速",
            staticType = ParameterType.NUMBER,
            defaultValue = 1.0,
            inputStyle = InputStyle.SLIDER,
            sliderConfig = InputDefinition.Companion.slider(0.5f, 2.0f, 0.1f),
            isFolded = true,
            nameStringRes = R.string.param_vflow_device_text_to_speech_speech_rate_name
        ),

        // 高级设置：语调
        InputDefinition(
            id = "pitch",
            name = "语调",
            staticType = ParameterType.NUMBER,
            defaultValue = 1.0,
            inputStyle = InputStyle.SLIDER,
            sliderConfig = InputDefinition.Companion.slider(0.5f, 2.0f, 0.1f),
            isFolded = true,
            nameStringRes = R.string.param_vflow_device_text_to_speech_pitch_name
        ),

        // 高级设置：排队模式
        InputDefinition(
            id = "queueMode",
            name = "排队模式",
            staticType = ParameterType.ENUM,
            defaultValue = QUEUE_FLUSH,
            options = QUEUE_OPTIONS,
            inputStyle = InputStyle.CHIP_GROUP,
            isFolded = true,
            nameStringRes = R.string.param_vflow_device_text_to_speech_queue_mode_name,
            optionsStringRes = listOf(
                R.string.option_vflow_device_text_to_speech_queue_flush,
                R.string.option_vflow_device_text_to_speech_queue_add
            ),
            legacyValueMap = QUEUE_LEGACY_MAP
        ),

        // 高级设置：执行模式
        EXECUTION_MODE_INPUT_DEFINITION
    )

    override fun getOutputs(step: ActionStep?): List<OutputDefinition> = listOf(
        OutputDefinition(
            id = "success",
            name = "是否成功",
            typeName = VTypeRegistry.BOOLEAN.id,
            nameStringRes = R.string.output_vflow_device_text_to_speech_success_name
        )
    )

    override fun getSummary(context: Context, step: ActionStep): CharSequence {
        val textPill = PillUtil.createPillFromParam(
            step.parameters["text"],
            getInputs().find { it.id == "text" }
        )

        return PillUtil.buildSpannable(
            context,
            context.getString(R.string.summary_vflow_device_text_to_speech_prefix),
            textPill
        )
    }

    override suspend fun execute(
        context: ExecutionContext,
        onProgress: suspend (ProgressUpdate) -> Unit
    ): ExecutionResult {
        val textObj = context.getVariable("text")
        val text = textObj.asString()

        if (text.isNullOrBlank()) {
            return ExecutionResult.Failure(
                appContext.getString(R.string.error_vflow_device_text_to_speech_no_text),
                appContext.getString(R.string.error_vflow_device_text_to_speech_text_required)
            )
        }

        // 解析变量
        val resolvedText = VariableResolver.resolve(text, context)

        // 获取高级设置参数
        val inputsById = getInputs().associateBy { it.id }
        val rawLanguage = context.getVariableAsString("language", LANGUAGE_AUTO)
        val language = inputsById["language"]?.normalizeEnumValue(rawLanguage) ?: rawLanguage
        val speechRate = context.getVariableAsNumber("speechRate") ?: 1.0
        val pitch = context.getVariableAsNumber("pitch") ?: 1.0
        val rawQueueMode = context.getVariableAsString("queueMode", QUEUE_FLUSH)
        val queueMode = inputsById["queueMode"]?.normalizeEnumValue(rawQueueMode) ?: rawQueueMode
        val rawExecutionMode = context.getVariableAsString("executionMode", "").ifBlank { null }
        val awaitCompletion = shouldAwaitCompletion(
            rawExecutionMode = rawExecutionMode,
            legacyAwaitCompletion = context.getVariableAsBoolean("awaitCompletion")
        )

        // 验证参数范围
        if (speechRate < 0.5 || speechRate > 2.0) {
            return ExecutionResult.Failure(
                appContext.getString(R.string.error_vflow_device_text_to_speech_invalid_speech_rate),
                appContext.getString(R.string.error_vflow_device_text_to_speech_speech_rate_range)
            )
        }

        if (pitch < 0.5 || pitch > 2.0) {
            return ExecutionResult.Failure(
                appContext.getString(R.string.error_vflow_device_text_to_speech_invalid_pitch),
                appContext.getString(R.string.error_vflow_device_text_to_speech_pitch_range)
            )
        }

        onProgress(ProgressUpdate(appContext.getString(R.string.msg_vflow_device_text_to_speech_initializing)))

        val initResult = initializeTextToSpeech()
        if (initResult !is TextToSpeechInitResult.Ready) {
            val failedResult = initResult as TextToSpeechInitResult.Failed
            val openedSettings = openTextToSpeechSettings()
            return ExecutionResult.Failure(
                appContext.getString(R.string.error_vflow_device_text_to_speech_init_failed),
                TextToSpeechSupport.describeInitFailure(failedResult.status, openedSettings)
            )
        }

        val tts = initResult.tts

        return try {
            // 设置语言
            if (language != LANGUAGE_AUTO) {
                val locale = when (language) {
                    LANGUAGE_ZH_CN -> Locale.CHINA
                    LANGUAGE_EN_US -> Locale.US
                    LANGUAGE_EN_GB -> Locale.UK
                    LANGUAGE_JA_JP -> Locale.JAPAN
                    LANGUAGE_KO_KR -> Locale.KOREA
                    LANGUAGE_FR_FR -> Locale.FRANCE
                    LANGUAGE_DE_DE -> Locale.GERMANY
                    LANGUAGE_ES_ES -> Locale("es", "ES")
                    LANGUAGE_IT_IT -> Locale.ITALY
                    LANGUAGE_RU_RU -> Locale("ru", "RU")
                    LANGUAGE_TH_TH -> Locale("th", "TH")
                    LANGUAGE_AR_SA -> Locale("ar", "SA")
                    else -> Locale.getDefault()
                }

                val langResult = tts.setLanguage(locale)
                if (langResult == TextToSpeech.LANG_MISSING_DATA || langResult == TextToSpeech.LANG_NOT_SUPPORTED) {
                    // 语言不支持，使用默认语言
                    tts.language = Locale.getDefault()
                }
            }

            // 设置语速和语调
            tts.setSpeechRate(speechRate.toFloat())
            tts.setPitch(pitch.toFloat())

            onProgress(ProgressUpdate(appContext.getString(R.string.msg_vflow_device_text_to_speech_speaking)))

            // 执行朗读
            if (awaitCompletion) {
                // 等待朗读完成
                val utteranceId = "vflow_tts_${System.currentTimeMillis()}"

                // 动态计算超时时间：根据文本长度和语速估算
                // 假设平均语速为每分钟150字（正常语速1.0）
                val estimatedDurationMs = ((resolvedText.length / 150.0) * 60000 / speechRate).toLong()
                val timeoutMs = max(estimatedDurationMs + 5000, 10000) // 至少等待10秒，加上5秒缓冲

                try {
                    val speakResult = withTimeout(timeoutMs) {
                        suspendCancellableCoroutine<TextToSpeechSpeakResult> { continuation ->
                            tts.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                                override fun onStart(utteranceId: String?) {}
                                override fun onStop(utteranceId: String?, interrupted: Boolean) {
                                    if (interrupted) {
                                        // 被中断时也视为完成
                                        continuation.resumeIfActive(TextToSpeechSpeakResult.Success)
                                    }
                                }
                                override fun onDone(utteranceId: String?) {
                                    continuation.resumeIfActive(TextToSpeechSpeakResult.Success)
                                }
                                override fun onError(utteranceId: String?) {
                                    continuation.resumeIfActive(
                                        TextToSpeechSpeakResult.Failed(
                                            TextToSpeechSupport.describeSpeakError(null)
                                        )
                                    )
                                }

                                override fun onError(utteranceId: String?, errorCode: Int) {
                                    continuation.resumeIfActive(
                                        TextToSpeechSpeakResult.Failed(
                                            TextToSpeechSupport.describeSpeakError(errorCode)
                                        )
                                    )
                                }
                            })

                            val result = tts.speak(
                                resolvedText,
                                if (queueMode == QUEUE_FLUSH) TextToSpeech.QUEUE_FLUSH else TextToSpeech.QUEUE_ADD,
                                null,
                                utteranceId
                            )

                            if (result != TextToSpeech.SUCCESS) {
                                continuation.resumeIfActive(
                                    TextToSpeechSpeakResult.Failed(
                                        TextToSpeechSupport.describeSpeakError(result)
                                    )
                                )
                            }
                        }
                    }

                    tts.shutdown()

                    when (speakResult) {
                        TextToSpeechSpeakResult.Success -> {
                            onProgress(ProgressUpdate(appContext.getString(R.string.msg_vflow_device_text_to_speech_completed), 100))
                            ExecutionResult.Success(mapOf("success" to VBoolean(true)))
                        }
                        is TextToSpeechSpeakResult.Failed -> ExecutionResult.Failure(
                            appContext.getString(R.string.error_vflow_device_text_to_speech_failed),
                            speakResult.message
                        )
                    }
                } catch (e: kotlinx.coroutines.CancellationException) {
                    // 工作流被取消，停止TTS并释放资源
                    tts.stop()
                    tts.shutdown()
                    throw e
                }
            } else {
                // 不等待朗读完成，在后台播放
                tts.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {}
                    override fun onStop(utteranceId: String?, interrupted: Boolean) {
                        tts.shutdown()
                    }
                    override fun onDone(utteranceId: String?) {
                        tts.shutdown()
                    }
                    override fun onError(utteranceId: String?) {
                        tts.shutdown()
                    }
                    override fun onError(utteranceId: String?, errorCode: Int) {
                        tts.shutdown()
                    }
                })

                val speakResult = tts.speak(
                    resolvedText,
                    if (queueMode == QUEUE_FLUSH) TextToSpeech.QUEUE_FLUSH else TextToSpeech.QUEUE_ADD,
                    null,
                    "vflow_tts_${System.currentTimeMillis()}"
                )

                if (speakResult != TextToSpeech.SUCCESS) {
                    tts.shutdown()
                    return ExecutionResult.Failure(
                        appContext.getString(R.string.error_vflow_device_text_to_speech_failed),
                        TextToSpeechSupport.describeSpeakError(speakResult)
                    )
                }

                onProgress(ProgressUpdate(appContext.getString(R.string.msg_vflow_device_text_to_speech_started), 100))
                ExecutionResult.Success(mapOf("success" to VBoolean(true)))
            }
        } catch (e: kotlinx.coroutines.TimeoutCancellationException) {
            tts.shutdown()
            ExecutionResult.Failure(
                appContext.getString(R.string.error_vflow_device_text_to_speech_timeout),
                appContext.getString(R.string.error_vflow_device_text_to_speech_timeout_details)
            )
        } catch (e: kotlinx.coroutines.CancellationException) {
            // 工作流被取消，确保TTS资源被释放
            try {
                tts.stop()
                tts.shutdown()
            } catch (_: Exception) {
                // 忽略关闭错误
            }
            throw e // 重新抛出，让工作流引擎正确处理取消
        } catch (e: Exception) {
            tts.shutdown()
            ExecutionResult.Failure(
                appContext.getString(R.string.error_vflow_device_text_to_speech_failed),
                e.localizedMessage ?: appContext.getString(R.string.error_vflow_device_text_to_speech_unknown)
            )
        }
    }

    private suspend fun initializeTextToSpeech(): TextToSpeechInitResult {
        val engineCandidates = resolveTextToSpeechEnginePackages()
        DebugLogger.i("TextToSpeechModule", "TTS候选引擎: ${engineCandidates.joinToString().ifBlank { "系统默认" }}")
        val candidates = engineCandidates.ifEmpty { listOf(null) }
        var lastStatus: Int? = null

        for (enginePackage in candidates) {
            val result = initializeTextToSpeech(enginePackage)
            when (result) {
                is TextToSpeechInitResult.Ready -> {
                    DebugLogger.i("TextToSpeechModule", "TTS引擎初始化成功: ${enginePackage ?: "系统默认"}")
                    return result
                }
                is TextToSpeechInitResult.Failed -> {
                    DebugLogger.w("TextToSpeechModule", "TTS引擎初始化失败: ${enginePackage ?: "系统默认"}, status=${result.status}")
                    lastStatus = result.status
                }
            }
        }

        return TextToSpeechInitResult.Failed(lastStatus)
    }

    private suspend fun initializeTextToSpeech(enginePackage: String?): TextToSpeechInitResult {
        var tts: TextToSpeech? = null
        val status = withTimeoutOrNull(TTS_INIT_TIMEOUT_MS) {
            suspendCancellableCoroutine<Int> { continuation ->
                val created = TextToSpeech(appContext, { initStatus ->
                    continuation.resumeIfActive(initStatus)
                }, enginePackage)
                tts = created
                continuation.invokeOnCancellation {
                    created.shutdown()
                }
            }
        }

        val initializedTts = tts
        return if (status == TextToSpeech.SUCCESS && initializedTts != null) {
            TextToSpeechInitResult.Ready(initializedTts)
        } else {
            initializedTts?.shutdown()
            TextToSpeechInitResult.Failed(status)
        }
    }

    private fun <T> CancellableContinuation<T>.resumeIfActive(value: T) {
        if (isActive) {
            resume(value)
        }
    }

    private fun resolveTextToSpeechEnginePackages(): List<String> {
        val defaultEngine = Settings.Secure.getString(
            appContext.contentResolver,
            SETTING_TTS_DEFAULT_SYNTH
        )
        val availableEngines = queryTextToSpeechEnginePackages()
        return TextToSpeechSupport.orderEngineCandidates(defaultEngine, availableEngines)
    }

    private fun queryTextToSpeechEnginePackages(): List<String> {
        val intent = Intent(TextToSpeech.Engine.INTENT_ACTION_TTS_SERVICE)
        val services = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            appContext.packageManager.queryIntentServices(
                intent,
                PackageManager.ResolveInfoFlags.of(0)
            )
        } else {
            @Suppress("DEPRECATION")
            appContext.packageManager.queryIntentServices(intent, 0)
        }

        return services
            .mapNotNull { it.serviceInfo?.packageName }
            .distinct()
    }

    private fun openTextToSpeechSettings(): Boolean {
        for (intent in TextToSpeechSupport.createSettingsRecoveryIntents()) {
            try {
                appContext.startActivity(intent)
                DebugLogger.i("TextToSpeechModule", "已打开TTS恢复设置页: ${intent.action}")
                return true
            } catch (e: Exception) {
                DebugLogger.w("TextToSpeechModule", "打开TTS恢复设置页失败: ${intent.action}", e)
            }
        }
        return false
    }
}

private sealed class TextToSpeechInitResult {
    data class Ready(val tts: TextToSpeech) : TextToSpeechInitResult()
    data class Failed(val status: Int?) : TextToSpeechInitResult()
}

private sealed class TextToSpeechSpeakResult {
    data object Success : TextToSpeechSpeakResult()
    data class Failed(val message: String) : TextToSpeechSpeakResult()
}

internal object TextToSpeechSupport {
    private const val ACTION_TTS_SETTINGS = "com.android.settings.TTS_SETTINGS"

    fun selectEnginePackage(defaultEngine: String?, availableEngines: List<String>): String? {
        return orderEngineCandidates(defaultEngine, availableEngines).firstOrNull()
    }

    fun orderEngineCandidates(defaultEngine: String?, availableEngines: List<String>): List<String> {
        val installedEngines = availableEngines.filter { it.isNotBlank() }
        val normalizedDefault = defaultEngine?.takeIf { it.isNotBlank() }

        return buildList {
            if (normalizedDefault != null && normalizedDefault in installedEngines) {
                add(normalizedDefault)
            }
            installedEngines
                .filter { it != normalizedDefault }
                .forEach(::add)
        }
    }

    fun createSettingsRecoveryIntents(): List<Intent> {
        return settingsRecoveryActions().map { action ->
            Intent(action).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
    }

    fun settingsRecoveryActions(): List<String> {
        return listOf(
            ACTION_TTS_SETTINGS,
            Settings.ACTION_VOICE_INPUT_SETTINGS,
            Settings.ACTION_SETTINGS
        )
    }

    fun describeInitFailure(status: Int?, settingsOpened: Boolean = false): String {
        val reason = when (status) {
            null -> "TTS初始化超时"
            else -> "TTS引擎初始化失败，状态码: $status"
        }
        return if (settingsOpened) {
            "$reason。已打开系统文字转语音设置，请选择可用引擎并测试后重试。"
        } else {
            "$reason。请手动打开系统文字转语音设置，选择可用引擎并测试后重试。"
        }
    }

    fun describeSpeakError(errorCode: Int?): String {
        return when (errorCode) {
            null -> "TTS引擎未提供错误码"
            TextToSpeech.ERROR -> "TTS引擎返回通用错误"
            TextToSpeech.ERROR_INVALID_REQUEST -> "TTS请求无效"
            TextToSpeech.ERROR_NETWORK -> "TTS网络错误"
            TextToSpeech.ERROR_NETWORK_TIMEOUT -> "TTS网络超时"
            TextToSpeech.ERROR_NOT_INSTALLED_YET -> "TTS语音数据尚未安装"
            TextToSpeech.ERROR_OUTPUT -> "TTS音频输出失败"
            TextToSpeech.ERROR_SERVICE -> "TTS服务不可用"
            TextToSpeech.ERROR_SYNTHESIS -> "TTS语音合成失败"
            else -> "TTS引擎错误码: $errorCode"
        }
    }
}
