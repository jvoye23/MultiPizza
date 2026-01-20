package com.jvcodingsolutions.multipizza.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "toppings")
data class ToppingEntity(
    @PrimaryKey(autoGenerate = false)
    val id: String,
    val name: String,
    val price: Int,
    val imageUrl: String
)
