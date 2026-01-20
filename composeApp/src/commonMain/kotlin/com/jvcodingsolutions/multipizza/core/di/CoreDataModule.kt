package com.jvcodingsolutions.multipizza.core.di

import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.jvcodingsolutions.multipizza.core.RemoteFirebaseProductDataSource
import com.jvcodingsolutions.multipizza.core.data.local.OfflineFirstProductRepository
import com.jvcodingsolutions.multipizza.core.data.local.RoomLocalOrderCartDataSource
import com.jvcodingsolutions.multipizza.core.data.local.RoomLocalOrderDataSource
import com.jvcodingsolutions.multipizza.core.data.local.RoomLocalProductDataSource
import com.jvcodingsolutions.multipizza.core.data.local.networking.RemoteFirebaseProductDataSourceImpl
import com.jvcodingsolutions.multipizza.core.database.DatabaseFactory
import com.jvcodingsolutions.multipizza.core.database.LazyPizzaDatabase
import com.jvcodingsolutions.multipizza.core.domain.LocalOrderDataSource
import com.jvcodingsolutions.multipizza.core.domain.LocalProductDataSource
import com.jvcodingsolutions.multipizza.core.domain.OrderCartRepository
import com.jvcodingsolutions.multipizza.core.domain.ProductRepository
import kotlinx.serialization.json.Json
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

expect val platformCoreDataModule: Module

val coreDataModule = module {
    includes(platformCoreDataModule)

    single { get<LazyPizzaDatabase>().productDao }
    single { get<LazyPizzaDatabase>().toppingDao }
    single { get<LazyPizzaDatabase>().orderDao }
    single { get<LazyPizzaDatabase>().orderCartDao }


    singleOf(::OfflineFirstProductRepository) bind ProductRepository::class
    singleOf(::RoomLocalProductDataSource) bind LocalProductDataSource::class
    singleOf(::RoomLocalOrderDataSource) bind LocalOrderDataSource::class
    singleOf(::RemoteFirebaseProductDataSourceImpl) bind RemoteFirebaseProductDataSource::class
    singleOf(::RoomLocalOrderCartDataSource) bind OrderCartRepository::class


    single {
        Json {
            ignoreUnknownKeys = true
        }
    }
    single {
        get<DatabaseFactory>()
            .create()
            .setDriver(BundledSQLiteDriver())
            .build()
    }
}

