package com.jvcodingsolutions.multipizza.features.order_history.di

import com.jvcodingsolutions.multipizza.features.order_history.OrderHistoryViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val orderHistoryModule = module {
    viewModelOf(::OrderHistoryViewModel)
}