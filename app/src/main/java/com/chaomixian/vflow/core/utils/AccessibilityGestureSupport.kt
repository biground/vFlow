package com.chaomixian.vflow.core.utils

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.GestureDescription
import kotlinx.coroutines.CompletableDeferred

internal suspend fun awaitGestureDispatch(
    dispatch: ((Boolean) -> Unit) -> Boolean
): Boolean {
    val result = CompletableDeferred<Boolean>()
    if (!dispatch { result.complete(it) }) return false
    return result.await()
}

internal suspend fun AccessibilityService.dispatchGestureAndAwait(
    gesture: GestureDescription
): Boolean = awaitGestureDispatch { complete ->
    dispatchGesture(gesture, object : AccessibilityService.GestureResultCallback() {
        override fun onCompleted(gestureDescription: GestureDescription?) {
            complete(true)
        }

        override fun onCancelled(gestureDescription: GestureDescription?) {
            complete(false)
        }
    }, null)
}
