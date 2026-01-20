package com.jvcodingsolutions.multipizza.core.database

import androidx.room.RoomDatabase

expect class DatabaseFactory {
    fun create(): RoomDatabase.Builder<LazyPizzaDatabase>
}