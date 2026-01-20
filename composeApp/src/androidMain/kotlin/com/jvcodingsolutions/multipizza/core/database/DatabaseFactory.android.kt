package com.jvcodingsolutions.multipizza.core.database

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase

actual class DatabaseFactory(
    private val context: Context
) {
    actual fun create(): RoomDatabase.Builder<LazyPizzaDatabase> {
        val dbFile = context.applicationContext.getDatabasePath(LazyPizzaDatabase.DB_NAME)

        return Room.databaseBuilder(
            context.applicationContext,
            dbFile.absolutePath
        )
    }
}