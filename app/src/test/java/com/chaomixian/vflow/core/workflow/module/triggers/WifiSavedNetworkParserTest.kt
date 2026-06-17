package com.chaomixian.vflow.core.workflow.module.triggers

import org.junit.Assert.assertEquals
import org.junit.Test

class WifiSavedNetworkParserTest {

    @Test
    fun parseListNetworksOutput_returnsDeduplicatedSsidsWithSpacesAndChineseText() {
        val output = """
            Network Id      SSID                         Security type
            0            ChinaNet-888_5G                  wpa2-psk
            0            ChinaNet-888_5G                  wpa3-sae^
            1            OPPO Find X8s 049C               wpa2-psk
            1            OPPO Find X8s 049C               wpa3-sae^
            2            男神窝点plus                         wpa2-psk
            2            男神窝点plus                         wpa3-sae^
            3            电动拖拉机                            wpa2-psk
        """.trimIndent()

        val ssids = WifiSavedNetworkParser.parseListNetworksOutput(output)

        assertEquals(
            listOf(
                "ChinaNet-888_5G",
                "OPPO Find X8s 049C",
                "男神窝点plus",
                "电动拖拉机"
            ),
            ssids
        )
    }

    @Test
    fun parseListNetworksOutput_ignoresErrorsAndMalformedRows() {
        val output = """
            Error: Shizuku unavailable
            Network Id      SSID                         Security type
            malformed row
            5            Cafe WiFi                        open
        """.trimIndent()

        val ssids = WifiSavedNetworkParser.parseListNetworksOutput(output)

        assertEquals(listOf("Cafe WiFi"), ssids)
    }
}
