package com.jvcodingsolutions.multipizza.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.jvcodingsolutions.multipizza.core.domain.model.MenuCardItem
import com.jvcodingsolutions.multipizza.core.domain.model.OrderStatus

@Entity(tableName = "orders")
data class OrderEntity(
    @PrimaryKey(autoGenerate = false)
    val orderId: String,
    val menuCardItems: List<MenuCardItem>,
    val totalAmount: Int,
    val orderStatus: OrderStatus,
    val orderCreatedAt: Long,
    val earliestPickUpTime: Long,
    val scheduledPickUpTime: Long,
    val comment: String,
)
