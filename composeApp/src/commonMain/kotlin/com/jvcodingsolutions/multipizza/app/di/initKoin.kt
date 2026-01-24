package com.jvcodingsolutions.multipizza.app.di

import com.jvcodingsolutions.multipizza.core.di.coreDataModule
import com.jvcodingsolutions.multipizza.features.order_cart.di.orderCartModule
import com.jvcodingsolutions.multipizza.features.order_history.di.orderHistoryModule
import com.jvcodingsolutions.multipizza.features.order_menu.di.menuModule
import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration

fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        config?.invoke(this)
        modules(
            appModule,
            menuModule,
            coreDataModule,
            orderCartModule,
            orderHistoryModule
        )
    }
}