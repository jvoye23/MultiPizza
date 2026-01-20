package com.jvcodingsolutions.multipizza.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.jvcodingsolutions.multipizza.core.domain.model.MenuCardItem

@Entity(tableName = "order_cart")
data class OrderCartEntity(
    @PrimaryKey(autoGenerate = false)
    val orderCartId: String,
    val menuCardItems: List<MenuCardItem>,
)
