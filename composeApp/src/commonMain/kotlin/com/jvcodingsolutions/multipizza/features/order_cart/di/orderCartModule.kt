package com.jvcodingsolutions.multipizza.features.order_cart.di

import com.jvcodingsolutions.multipizza.features.order_cart.OrderCartSharedViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val orderCartModule = module {
    viewModelOf(::OrderCartSharedViewModel)
}