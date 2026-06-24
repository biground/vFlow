package com.chaomixian.vflow.core.workflow.module.system

import android.speech.tts.TextToSpeech
import org.junit.Assert.assertEquals
import org.junit.Test

class TextToSpeechSupportTest {
    @Test
    fun `speak error codes are converted to actionable messages`() {
        assertEquals(
            "TTS请求无效",
            TextToSpeechSupport.describeSpeakError(TextToSpeech.ERROR_INVALID_REQUEST)
        )
        assertEquals(
            "TTS服务不可用",
            TextToSpeechSupport.describeSpeakError(TextToSpeech.ERROR_SERVICE)
        )
        assertEquals(
            "TTS引擎错误码: -99",
            TextToSpeechSupport.describeSpeakError(-99)
        )
    }

    @Test
    fun `init failures distinguish timeout from engine failure`() {
        assertEquals(
            "TTS初始化超时。请手动打开系统文字转语音设置，选择可用引擎并测试后重试。",
            TextToSpeechSupport.describeInitFailure(null)
        )
        assertEquals(
            "TTS引擎初始化失败，状态码: -1。请手动打开系统文字转语音设置，选择可用引擎并测试后重试。",
            TextToSpeechSupport.describeInitFailure(TextToSpeech.ERROR)
        )
        assertEquals(
            "TTS引擎初始化失败，状态码: -1。已打开系统文字转语音设置，请选择可用引擎并测试后重试。",
            TextToSpeechSupport.describeInitFailure(TextToSpeech.ERROR, settingsOpened = true)
        )
    }

    @Test
    fun `engine selection falls back to installed engine when default is missing`() {
        assertEquals(
            "com.xiaomi.mibrain.speech",
            TextToSpeechSupport.selectEnginePackage(
                defaultEngine = null,
                availableEngines = listOf("com.xiaomi.mibrain.speech")
            )
        )
        assertEquals(
            "com.google.android.tts",
            TextToSpeechSupport.selectEnginePackage(
                defaultEngine = "com.google.android.tts",
                availableEngines = listOf("com.xiaomi.mibrain.speech", "com.google.android.tts")
            )
        )
        assertEquals(
            "com.xiaomi.mibrain.speech",
            TextToSpeechSupport.selectEnginePackage(
                defaultEngine = "missing.engine",
                availableEngines = listOf("com.xiaomi.mibrain.speech")
            )
        )
    }

    @Test
    fun `engine candidates keep default first then try remaining installed engines`() {
        assertEquals(
            listOf("com.xiaomi.mibrain.speech", "com.google.android.tts"),
            TextToSpeechSupport.orderEngineCandidates(
                defaultEngine = "com.xiaomi.mibrain.speech",
                availableEngines = listOf("com.xiaomi.mibrain.speech", "com.google.android.tts")
            )
        )
        assertEquals(
            listOf("com.xiaomi.mibrain.speech", "com.google.android.tts"),
            TextToSpeechSupport.orderEngineCandidates(
                defaultEngine = null,
                availableEngines = listOf("com.xiaomi.mibrain.speech", "com.google.android.tts")
            )
        )
    }

    @Test
    fun `tts settings recovery actions prefer tts settings then general fallbacks`() {
        assertEquals(
            listOf(
                "com.android.settings.TTS_SETTINGS",
                android.provider.Settings.ACTION_VOICE_INPUT_SETTINGS,
                android.provider.Settings.ACTION_SETTINGS
            ),
            TextToSpeechSupport.settingsRecoveryActions()
        )
    }
}
