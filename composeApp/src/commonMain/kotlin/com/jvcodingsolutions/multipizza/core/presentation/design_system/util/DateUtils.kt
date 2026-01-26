package com.jvcodingsolutions.multipizza.core.presentation.design_system.util

import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.LocalTime
import kotlinx.datetime.Month
import kotlinx.datetime.TimeZone
import kotlinx.datetime.format
import kotlinx.datetime.format.MonthNames
import kotlinx.datetime.format.char
import kotlinx.datetime.toInstant
import kotlinx.datetime.toLocalDateTime
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@OptIn(ExperimentalTime::class)
fun formatOrderTime(instant: Instant): UiText {
    val timeZone = TimeZone.currentSystemDefault()
    val orderDateTime = instant.toLocalDateTime(timeZone)

    //September 25, 12:15
    val formattedDateTime = orderDateTime.format(
        LocalDateTime.Format {
            monthName(
                names = MonthNames.ENGLISH_FULL
            )
            char(' ')
            day()
            char(',')
            char(' ')
            hour()
            char(':')
            minute()
        }
    )
    return UiText.DynamicString(value = formattedDateTime)
}

fun formatPickUpTime(instant: Instant): String {
    val timeZone = TimeZone.currentSystemDefault()
    val pickUpTime = instant.toLocalDateTime(timeZone)

    val formattedPickUpTime = pickUpTime.format(
        LocalDateTime.Format {
            monthName(
                names = MonthNames.ENGLISH_FULL
            )
            char(' ')
            day()
            char(',')
            char(' ')
            hour()
            char(':')
            minute()
        }
    )
    return formattedPickUpTime
}

fun Instant.toLocalDate(timeZone: TimeZone = TimeZone.currentSystemDefault()): LocalDate {
    return this.toLocalDateTime(timeZone).date
}

fun Long.toMonthDay(): String {
    val instant = Instant.fromEpochMilliseconds(this)
    val date = instant.toLocalDateTime(TimeZone.UTC).date

    // Helper to turn "JANUARY" into "January"
    val monthName = date.month.name.lowercase().replaceFirstChar { it.uppercase() }

    return "$monthName ${date.day}" // Returns "January 26"
}

fun combineToInstant(
    date: LocalDate,
    time: LocalTime,
    timeZone: TimeZone = TimeZone.currentSystemDefault()
): Instant {
    val localDateTime = LocalDateTime(date, time)
    return localDateTime.toInstant(timeZone)
}