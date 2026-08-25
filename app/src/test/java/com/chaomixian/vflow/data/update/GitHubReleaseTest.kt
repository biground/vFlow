package com.chaomixian.vflow.data.update

import org.junit.Assert.assertEquals
import org.junit.Test
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

class GitHubReleaseTest {

    @Test
    fun formattedDateConvertsUtcTimestampToDeviceDate() = withDefaultTimeZone("Asia/Shanghai") {
        val release = releaseAt("2026-01-01T20:00:00Z")

        assertEquals("2026年01月02日", release.getFormattedDate())
    }

    @Test
    fun relativeTimeUsesUtcTimestampInstant() = withDefaultTimeZone("Asia/Shanghai") {
        val utcFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US).apply {
            timeZone = TimeZone.getTimeZone("UTC")
        }
        val twentyHoursAgo = Date(System.currentTimeMillis() - 20L * 60 * 60 * 1_000)
        val release = releaseAt(utcFormat.format(twentyHoursAgo))

        assertEquals("今天", release.getRelativeTime())
    }

    private fun releaseAt(publishedAt: String) = GitHubRelease(
        tagName = "v1.0.0",
        name = "Release",
        body = "",
        isPrerelease = false,
        publishedAt = publishedAt,
        htmlUrl = "https://example.com"
    )

    private inline fun withDefaultTimeZone(id: String, block: () -> Unit) {
        val original = TimeZone.getDefault()
        try {
            TimeZone.setDefault(TimeZone.getTimeZone(id))
            block()
        } finally {
            TimeZone.setDefault(original)
        }
    }
}
