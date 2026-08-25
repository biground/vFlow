package com.chaomixian.vflow.core.workflow.module.network

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.suspendCancellableCoroutine
import okhttp3.Call
import okhttp3.Callback
import okhttp3.Headers
import okhttp3.Response
import java.io.IOException
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

internal data class HttpResponseSnapshot(
    val code: Int,
    val message: String,
    val isSuccessful: Boolean,
    val headers: Headers,
    val body: String?
)

internal suspend fun Call.awaitResponseSnapshot(): HttpResponseSnapshot =
    suspendCancellableCoroutine { continuation ->
        continuation.invokeOnCancellation { cancel() }
        enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                if (continuation.isActive) continuation.resumeWithException(e)
            }

            override fun onResponse(call: Call, response: Response) {
                try {
                    val snapshot = response.use {
                        HttpResponseSnapshot(
                            code = response.code,
                            message = response.message,
                            isSuccessful = response.isSuccessful,
                            headers = response.headers,
                            body = response.body?.string()
                        )
                    }
                    if (continuation.isActive) continuation.resume(snapshot)
                } catch (error: Throwable) {
                    if (continuation.isActive) continuation.resumeWithException(error)
                }
            }
        })
    }

internal fun rethrowNetworkCancellation(error: Exception) {
    if (error is CancellationException) throw error
}
