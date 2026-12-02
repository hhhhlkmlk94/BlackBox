package com.vspace.data

import android.content.pm.ApplicationInfo
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AppsSortComparatorTest {

    private fun app(pkg: String): ApplicationInfo =
        ApplicationInfo().apply { packageName = pkg }

    @Test
    fun ordersPackagesAccordingToSavedList() {
        val comparator = AppsSortComparator(listOf("com.c", "com.a", "com.b"))
        val input = listOf(app("com.a"), app("com.b"), app("com.c"))

        val sorted = input.sortedWith(comparator).map { it.packageName }

        assertEquals(listOf("com.c", "com.a", "com.b"), sorted)
    }

    @Test
    fun handlesNullInputsSafely() {
        val comparator = AppsSortComparator(listOf("com.a"))

        assertEquals(0, comparator.compare(null, app("com.a")))
        assertEquals(0, comparator.compare(app("com.a"), null))
        assertEquals(0, comparator.compare(null, null))
    }

    @Test
    fun placesUnknownPackageBeforeKnownPackageByIndex() {
        val comparator = AppsSortComparator(listOf("com.known"))

        assertTrue(comparator.compare(app("com.unknown"), app("com.known")) < 0)
    }
}
