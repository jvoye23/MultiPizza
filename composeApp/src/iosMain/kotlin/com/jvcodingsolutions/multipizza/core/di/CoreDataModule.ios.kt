package com.jvcodingsolutions.multipizza.core.di

import com.jvcodingsolutions.multipizza.core.database.DatabaseFactory
import org.koin.dsl.module

actual val platformCoreDataModule = module {
    single { DatabaseFactory() }
}