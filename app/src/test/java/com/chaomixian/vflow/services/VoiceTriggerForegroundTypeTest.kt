package com.chaomixian.vflow.services

import android.content.pm.ServiceInfo
import org.junit.Assert.assertEquals
import org.junit.Test

class VoiceTriggerForegroundTypeTest {

    @Test
    fun `api 29 uses no foreground service type`() {
        assertEquals(0, voiceTriggerForegroundServiceType(29))
    }

    @Test
    fun `api 30 and newer use microphone foreground service type`() {
        assertEquals(
            ServiceInfo.FOREGROUND_SERVICE_TYPE_MICROPHONE,
            voiceTriggerForegroundServiceType(30)
        )
    }
}
