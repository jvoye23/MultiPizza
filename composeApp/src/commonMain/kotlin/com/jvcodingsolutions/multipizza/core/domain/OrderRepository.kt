package com.jvcodingsolutions.multipizza.core.domain

import com.jvcodingsolutions.multipizza.core.domain.model.Order
import com.jvcodingsolutions.multipizza.core.domain.util.DataError
import com.jvcodingsolutions.multipizza.core.domain.util.Result
import kotlinx.coroutines.flow.Flow

typealias OrderItemId = String
interface OrderRepository {
    fun getOrders(): Flow<List<Order?>>
    suspend fun upsertOrder(order: Order): Result<OrderItemId, DataError.Local>
    suspend fun deleteOrders()
}