package com.jvcodingsolutions.multipizza.core.presentation.design_system.util

import androidx.compose.ui.text.intl.Locale

/**
 * Converts an Integer price in cents (e.g. 1849) to a formatted currency string (e.g. "$18.49")
 * automatically handling local symbols ($ or €) and formatting.
 */
/*fun Int.toCurrencyString(locale: Locale = Locale.current): String {
    // TODO: Convert this method to KMP
    //val formatter = NumberFormat.getCurrencyInstance(locale)

    // We simply divide by 100.0 to convert Cents -> Dollars/Euros
    return (this / 100).toString()
}*/

expect fun Int.toCurrencyString(): String