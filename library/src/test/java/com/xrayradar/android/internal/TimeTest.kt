package com.xrayradar.android.internal

import java.time.Instant
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TimeTest {

    @Test
    fun `formatIsoUtc formats epoch millis as UTC ISO 8601`() {
        assertEquals("1970-01-01T00:00:00.000Z", formatIsoUtc(0L))
        assertEquals("2024-02-29T23:59:59.007Z", formatIsoUtc(1709251199007L))
    }

    @Test
    fun `nowIsoUtc returns the current time`() {
        val before = System.currentTimeMillis()
        val parsed = Instant.parse(nowIsoUtc()).toEpochMilli()
        assertTrue(parsed in before..System.currentTimeMillis())
    }
}
