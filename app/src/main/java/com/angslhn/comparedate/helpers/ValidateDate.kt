package com.angslhn.comparedate.helpers

import java.time.YearMonth

fun validateDateInput(input: String): String {
    val raw = input.filter { it.isDigit() }.take(n = 8)

    val sb = StringBuilder()

    // --- Day ---
    if (raw.length >= 2) {
        val day = raw.take(n = 2).toIntOrNull()?.coerceIn(1, 31) ?: 1
        sb.append(day.toString().padStart(length = 2, padChar = '0'))
    } else {
        sb.append(raw)
        return sb.toString()
    }

    // --- Month ---
    if (raw.length >= 4) {
        val month = raw.drop(n = 2).take(n = 2).toIntOrNull()?.coerceIn(1, 12) ?: 1
        sb.append(month.toString().padStart(length = 2, padChar = '0'))
    } else {
        sb.append(raw.drop(n = 2))
        return sb.toString()
    }

    // --- Year ---
    if (raw.length >= 8) {
        val year = raw.drop(n = 4).take(n = 4).toIntOrNull()?.coerceIn(1900, 2100) ?: 1900
        val month = sb.substring(2, 4).toInt()
        val day = sb.substring(0, 2).toInt()

        val maxDay = YearMonth.of(year, month).lengthOfMonth()
        val fixedDay = day.coerceAtMost(maximumValue = maxDay)

        return "%02d%02d%04d".format(fixedDay, month, year)
    } else {
        sb.append(raw.drop(n = 4))
    }

    return sb.toString()
}

