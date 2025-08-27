package com.angslhn.comparedate.helpers

import android.content.Context
import java.time.LocalDate
import java.time.temporal.ChronoUnit
import kotlin.math.floor
import kotlin.math.abs
import com.angslhn.comparedate.R

fun getDifference(context: Context, first: String, second: String): String {
    val difference = StringBuilder()

    val firstDate = LocalDate.of(first.substring(4).toInt(), first.substring(2, 4).toInt(), first.substring(0, 2).toInt())
    val secondDate = LocalDate.of(second.substring(4).toInt(), second.substring(2, 4).toInt(), second.substring(0, 2).toInt())

    val days = abs(ChronoUnit.DAYS.between(firstDate, secondDate))

    val year = floor(days / 365.2425).toInt()
    val month = floor(days % 365.2425 / 30.436875).toInt()
    val day = floor(days % 365.2425 % 30.436875).toInt()

    difference.append(if (year > 1) "$year ${context.getString(R.string.text_difference).split(",")[0]} " else "")
    difference.append(if (month > 1) "$month ${context.getString(R.string.text_difference).split(",")[1]} " else "")
    difference.append("$day ${context.getString(R.string.text_difference).split(",")[2]}")

    return difference.toString()
}