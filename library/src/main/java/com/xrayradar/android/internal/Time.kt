package com.xrayradar.android.internal

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

// java.time needs API 26 (or desugaring in the host app); minSdk is 24.
internal fun nowIsoUtc(): String = formatIsoUtc(System.currentTimeMillis())

internal fun formatIsoUtc(epochMillis: Long): String =
    SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US)
        .apply { timeZone = TimeZone.getTimeZone("UTC") }
        .format(Date(epochMillis))
