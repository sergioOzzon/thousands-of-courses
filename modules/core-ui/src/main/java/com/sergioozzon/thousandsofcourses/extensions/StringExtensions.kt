package com.sergioozzon.thousandsofcourses.extensions

import android.annotation.SuppressLint
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
import java.util.Locale

private val sourceDateFormatter = DateTimeFormatter.ISO_LOCAL_DATE

@SuppressLint("ConstantLocale")
private val courseDateFormatter = DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.getDefault())

fun String.toCourseDateFormat(): String {
    return try {
        LocalDate.parse(this, sourceDateFormatter)
            .format(courseDateFormatter)
            .replaceFirstChar { it.titlecase(Locale.getDefault()) }
    } catch (_: DateTimeParseException) {
        this
    }
}

fun String.toTimestampMillis(): Long? {
    return try {
        LocalDate.parse(this, sourceDateFormatter)
            .atStartOfDay(ZoneId.systemDefault())
            .toInstant()
            .toEpochMilli()
    } catch (_: DateTimeParseException) {
        null
    }
}
