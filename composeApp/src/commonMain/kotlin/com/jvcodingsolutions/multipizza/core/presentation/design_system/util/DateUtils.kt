package com.jvcodingsolutions.multipizza.core.presentation.design_system.util

import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.format
import kotlinx.datetime.format.MonthNames
import kotlinx.datetime.format.char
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