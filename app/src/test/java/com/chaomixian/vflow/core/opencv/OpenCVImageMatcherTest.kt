package com.chaomixian.vflow.core.opencv

import org.junit.Assert.assertEquals
import org.junit.Test
import org.opencv.core.Mat
import sun.misc.Unsafe

class OpenCVImageMatcherTest {

    @Test
    fun `partial acquisition releases only owned mats in reverse order`() {
        val source = allocateMat()
        val template = allocateMat()
        val sourceGray = allocateMat()
        val released = mutableListOf<Mat>()

        releaseOpenCvMatchMats(
            source,
            template,
            sourceGray,
            null,
            null,
            release = { mat: Mat -> released.add(mat) }
        )

        assertEquals(listOf(sourceGray, template, source), released)
    }

    @Test
    fun `complete acquisition releases all mats in reverse order`() {
        val source = allocateMat()
        val template = allocateMat()
        val sourceGray = allocateMat()
        val templateGray = allocateMat()
        val result = allocateMat()
        val released = mutableListOf<Mat>()

        releaseOpenCvMatchMats(
            source,
            template,
            sourceGray,
            templateGray,
            result,
            release = { mat: Mat -> released.add(mat) }
        )

        assertEquals(listOf(result, templateGray, sourceGray, template, source), released)
    }

    private fun allocateMat(): Mat = unsafe.allocateInstance(Mat::class.java) as Mat

    private companion object {
        val unsafe: Unsafe = Unsafe::class.java.getDeclaredField("theUnsafe").run {
            isAccessible = true
            get(null) as Unsafe
        }
    }
}
