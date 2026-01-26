package com.jvcodingsolutions.multipizza.features.order_cart.di

import com.jvcodingsolutions.multipizza.features.order_cart.OrderCartSharedViewModel
import com.jvcodingsolutions.multipizza.features.order_cart.presentation.order_confirmation.OrderConfirmationViewModel
import com.jvcodingsolutions.multipizza.features.order_menu.product_detail.ProductDetailViewModel
import io.ktor.http.parameters
import org.koin.core.module.dsl.viewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val orderCartModule = module {
    viewModelOf(::OrderCartSharedViewModel)

    viewModel { (orderId: String, pickupTime: String) ->
        OrderConfirmationViewModel(
            orderId = orderId,
            pickupTime = pickupTime
        )
    }
}