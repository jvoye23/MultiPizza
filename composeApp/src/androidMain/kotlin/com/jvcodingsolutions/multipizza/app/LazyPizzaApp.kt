package com.jvcodingsolutions.multipizza.app

import android.app.Application
import com.jvcodingsolutions.multipizza.app.di.initKoin
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger

class LazyPizzaApp: Application() {

    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@LazyPizzaApp)
            androidLogger()
        }
    }
}