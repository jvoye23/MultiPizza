package com.jvcodingsolutions.multipizza.core.presentation.design_system.util

import platform.Foundation.NSNumber
import platform.Foundation.NSNumberFormatter
import platform.Foundation.NSNumberFormatterCurrencyStyle

actual fun Int.toCurrencyString(): String {
    val formatter = NSNumberFormatter()
    formatter.numberStyle = NSNumberFormatterCurrencyStyle

    // Convert to Double (cents -> dollars) and wrap in NSNumber
    val number = NSNumber(double = this / 100.0)

    // Return formatted string or fallback
    return formatter.stringFromNumber(number) ?: ""
}