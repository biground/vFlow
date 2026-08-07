package com.chaomixian.vflow.core.workflow.module.file

import android.view.View
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import org.junit.Assert.assertTrue
import org.junit.Test
import sun.misc.Unsafe

class AdjustImageEditorViewHolderTest {

    @Test
    fun `destroy cancels an active preview load`() = runBlocking {
        val scope = CoroutineScope(SupervisorJob() + Dispatchers.Unconfined)
        val started = CompletableDeferred<Unit>()
        val cancelled = CompletableDeferred<Unit>()
        val holder = AdjustImageEditorViewHolder(
            view = allocate(View::class.java),
            sourceImageSelector = allocate(LinearLayout::class.java),
            sourceImagePillContainer = allocate(FrameLayout::class.java),
            previewImage = allocate(ImageView::class.java),
            sliders = emptyMap(),
            uiScope = scope
        )

        holder.launchPreviewLoad {
            started.complete(Unit)
            try {
                awaitCancellation()
            } finally {
                cancelled.complete(Unit)
            }
        }
        withTimeout(1_000) { started.await() }

        holder.onDestroy()

        withTimeout(1_000) { cancelled.await() }
        assertTrue(scope.coroutineContext[Job]?.isCancelled == true)
    }

    @Suppress("UNCHECKED_CAST")
    private fun <T> allocate(type: Class<T>): T = unsafe.allocateInstance(type) as T

    private companion object {
        val unsafe: Unsafe = Unsafe::class.java.getDeclaredField("theUnsafe").run {
            isAccessible = true
            get(null) as Unsafe
        }
    }
}
