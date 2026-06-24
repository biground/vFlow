package com.chaomixian.vflow.core.workflow.module.system

import org.junit.Assert.assertTrue
import org.junit.Test
import org.w3c.dom.Element
import java.io.File
import javax.xml.parsers.DocumentBuilderFactory

class TextToSpeechManifestSupportTest {
    @Test
    fun `manifest declares TTS service query for Android package visibility`() {
        val manifest = File("src/main/AndroidManifest.xml")
        val document = DocumentBuilderFactory.newInstance()
            .newDocumentBuilder()
            .parse(manifest)

        val actionNames = document
            .getElementsByTagName("action")
            .asSequence()
            .mapNotNull { node ->
                (node as? Element)?.getAttribute("android:name")
            }
            .toSet()

        assertTrue(
            "AndroidManifest.xml must query android.intent.action.TTS_SERVICE so TextToSpeechModule can discover installed engines.",
            "android.intent.action.TTS_SERVICE" in actionNames
        )
    }

    private fun org.w3c.dom.NodeList.asSequence(): Sequence<org.w3c.dom.Node> = sequence {
        for (index in 0 until length) {
            yield(item(index))
        }
    }
}
