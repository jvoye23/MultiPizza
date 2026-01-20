package com.jvcodingsolutions.multipizza.core.database

import androidx.room.RoomDatabaseConstructor

@Suppress("NO_ACTUAL_FOR_EXPECT")
expect object LazyPizzaDatabaseConstructor: RoomDatabaseConstructor<LazyPizzaDatabase> {
    override fun initialize(): LazyPizzaDatabase
}