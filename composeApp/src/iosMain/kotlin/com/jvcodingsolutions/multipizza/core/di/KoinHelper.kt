package com.jvcodingsolutions.multipizza.core.di

import com.jvcodingsolutions.multipizza.app.di.appModule
import com.jvcodingsolutions.multipizza.app.di.initKoin
import com.jvcodingsolutions.multipizza.features.order_menu.di.menuModule

fun startKoinIos() {
    initKoin {
        modules(
            appModule,
            menuModule,
            coreDataModule
        )
    }
}