package com.jvcodingsolutions.multipizza.navigation

import androidx.navigation3.runtime.NavKey
import com.jvcodingsolutions.multipizza.core.domain.model.OrderCart
import kotlinx.serialization.Serializable

@Serializable
sealed interface Route: NavKey {

    @Serializable
    data object Auth: Route, NavKey {
        @Serializable
        data object Login: Route, NavKey

        @Serializable
        data object Register: Route, NavKey
    }

    @Serializable
    data object Order: Route, NavKey {
        @Serializable
        data object Menu: Route, NavKey

        @Serializable
        data class PizzaDetail(val productId: String): Route, NavKey

        @Serializable
        data object CartOverview: Route, NavKey

        @Serializable
        data object CartCheckout: Route, NavKey

        @Serializable
        data class OrderConfirmation(val orderId: String, val pickupTime: String): Route, NavKey

        @Serializable
        data object History: Route, NavKey
    }
}