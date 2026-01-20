package com.jvcodingsolutions.multipizza.core.database.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.jvcodingsolutions.multipizza.core.database.entity.OrderEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface OrderDao {
    @Upsert
    suspend fun upsertOrders(orders: List<OrderEntity>)

    @Query("SELECT * FROM orders ORDER BY orderId ASC")
    fun getOrders(): Flow<List<OrderEntity>>

    @Query("SELECT * FROM orders WHERE orderId = :orderId")
    suspend fun getOrderById(orderId: String): OrderEntity?

    @Query("DELETE FROM orders")
    suspend fun deleteAllOrders()
}