package org.app.rewheel.utils

import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

private val spanish = Locale("es", "MX")

/** The API sends dates in UTC, like 2025-06-10T19:00:00.000+00:00. */
fun formatEventDate(value: String): String {
    val parser = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US).apply { timeZone = TimeZone.getTimeZone("UTC") }
    val formatter = SimpleDateFormat("d 'de' MMMM, HH:mm 'h'", spanish).apply { timeZone = TimeZone.getTimeZone("UTC") }
    return try {
        formatter.format(parser.parse(value)!!)
    } catch (e: ParseException) {
        value
    }
}

fun formatToday(): String = SimpleDateFormat("d 'de' MMMM 'del' yyyy", spanish).format(Date())

fun formatKm(kilometers: Double): String = String.format(spanish, "%.1f km", kilometers)

fun formatMinutes(minutes: Double): String =
    if (minutes < 1) "< 1 min" else "${minutes.toInt()} min"

fun formatTimer(seconds: Long): String {
    val hours = seconds / 3600
    val rest = String.format(Locale.US, "%02d:%02d", seconds % 3600 / 60, seconds % 60)
    return if (hours > 0) "$hours:$rest" else rest
}

fun formatPoints(points: Long): String = String.format(spanish, "%,d", points)

fun formatPrice(price: String): String = "$" + String.format(spanish, "%,.2f", price.toDoubleOrNull() ?: 0.0)
