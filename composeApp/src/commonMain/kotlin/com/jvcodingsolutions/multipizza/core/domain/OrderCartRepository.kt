package com.jvcodingsolutions.multipizza.core.domain

import com.jvcodingsolutions.multipizza.core.domain.model.OrderCart
import com.jvcodingsolutions.multipizza.core.domain.util.DataError
import com.jvcodingsolutions.multipizza.core.domain.util.Result
import kotlinx.coroutines.flow.Flow

typealias OrderCartItemId =  String

interface OrderCartRepository {

    fun getOrderCart(): Flow<OrderCart?>
    suspend fun upsertOrderCart(orderCart: OrderCart): Result<OrderCartItemId, DataError.Local>
    suspend fun deleteOrderCart()
}