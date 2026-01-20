package com.jvcodingsolutions.multipizza.core.database.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.jvcodingsolutions.multipizza.core.database.entity.OrderCartEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface OrderCartDao {
    @Upsert
    suspend fun upsertOrderCart(cart: OrderCartEntity)

    @Query("SELECT * FROM order_cart ORDER BY orderCartId ASC")
    fun getOrderCart(): Flow<OrderCartEntity?>

    @Query("SELECT * FROM order_cart WHERE orderCartId = :orderCartId")
    suspend fun getOrderCartById(orderCartId: String): OrderCartEntity?

    @Query("DELETE FROM order_cart")
    suspend fun deleteOrderCart()

}