package com.jvcodingsolutions.multipizza.core.database

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.jvcodingsolutions.multipizza.core.database.dao.OrderCartDao
import com.jvcodingsolutions.multipizza.core.database.dao.OrderDao
import com.jvcodingsolutions.multipizza.core.database.dao.ProductDao
import com.jvcodingsolutions.multipizza.core.database.dao.ToppingDao
import com.jvcodingsolutions.multipizza.core.database.entity.OrderCartEntity
import com.jvcodingsolutions.multipizza.core.database.entity.OrderEntity
import com.jvcodingsolutions.multipizza.core.database.entity.ProductEntity
import com.jvcodingsolutions.multipizza.core.database.entity.ToppingEntity
import com.jvcodingsolutions.multipizza.core.database.mapper.RoomConverters

@Database(
    entities = [ProductEntity::class, ToppingEntity::class, OrderEntity::class, OrderCartEntity::class],
    version = 1
)
@TypeConverters(RoomConverters::class)
@ConstructedBy(LazyPizzaDatabaseConstructor::class)
abstract class LazyPizzaDatabase: RoomDatabase() {
    abstract val productDao: ProductDao
    abstract val toppingDao: ToppingDao
    abstract val orderDao: OrderDao

    abstract val orderCartDao: OrderCartDao

    companion object {
        const val DB_NAME = "multiPizza.db"
    }
}