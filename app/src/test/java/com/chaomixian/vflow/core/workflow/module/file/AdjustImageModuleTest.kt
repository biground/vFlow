package com.chaomixian.vflow.core.workflow.module.file

import android.graphics.Bitmap
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Test
import sun.misc.Unsafe

class AdjustImageModuleTest {

    @Test
    fun `replacing an owned bitmap releases the previous instance`() {
        val previous = allocateBitmap()
        val replacement = allocateBitmap()
        val released = mutableListOf<Bitmap>()

        val result = replaceOwnedBitmap(previous, release = { bitmap: Bitmap -> released.add(bitmap) }) { replacement }

        assertSame(replacement, result)
        assertEquals(listOf(previous), released)
    }

    @Test
    fun `keeping the same bitmap does not release it`() {
        val bitmap = allocateBitmap()
        val released = mutableListOf<Bitmap>()

        val result = replaceOwnedBitmap(bitmap, release = { value: Bitmap -> released.add(value) }) { bitmap }

        assertSame(bitmap, result)
        assertEquals(emptyList<Bitmap>(), released)
    }

    private fun allocateBitmap(): Bitmap = unsafe.allocateInstance(Bitmap::class.java) as Bitmap

    private companion object {
        val unsafe: Unsafe = Unsafe::class.java.getDeclaredField("theUnsafe").run {
            isAccessible = true
            get(null) as Unsafe
        }
    }
}
