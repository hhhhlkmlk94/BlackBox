package com.vspace.util

import org.junit.Assert.assertEquals
import org.junit.Test

class MathUtilTest {

    @Test
    fun getDistanceComputesPythagoreanDistance() {
        assertEquals(5, MathUtil.getDistance(0f, 0f, 3f, 4f))
        assertEquals(0, MathUtil.getDistance(10f, 20f, 10f, 20f))
        assertEquals(13, MathUtil.getDistance(-5f, 0f, 0f, 12f))
    }
}
