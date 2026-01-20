package com.jvcodingsolutions.multipizza.core.presentation.design_system.util

import java.text.NumberFormat
import java.util.Locale

actual fun Int.toCurrencyString(): String {
    val formatter = NumberFormat.getCurrencyInstance(Locale.getDefault())
    return formatter.format(this / 100.0)
}