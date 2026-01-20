package com.jvcodingsolutions.multipizza.core.data.local

import com.jvcodingsolutions.multipizza.core.database.dao.OrderCartDao
import com.jvcodingsolutions.multipizza.core.database.mapper.toOrderCart
import com.jvcodingsolutions.multipizza.core.database.mapper.toOrderCartEntity
import com.jvcodingsolutions.multipizza.core.domain.OrderCartRepository
import com.jvcodingsolutions.multipizza.core.domain.OrderCartItemId
import com.jvcodingsolutions.multipizza.core.domain.model.OrderCart
import com.jvcodingsolutions.multipizza.core.domain.util.DataError
import com.jvcodingsolutions.multipizza.core.domain.util.EmptyResult
import com.jvcodingsolutions.multipizza.core.domain.util.Result
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class RoomLocalOrderCartDataSource(
    private val orderCartDao: OrderCartDao
): OrderCartRepository {
    override fun getOrderCart(): Flow<OrderCart?> {
        val orderCart = orderCartDao.getOrderCart()
            .map { it?.toOrderCart() }
        return orderCart
    }

    override suspend fun upsertOrderCart(orderCart: OrderCart): Result<OrderCartItemId, DataError.Local> {
        return try {
            val orderCartEntity = orderCart.toOrderCartEntity()
            orderCartDao.upsertOrderCart(orderCartEntity)

            Result.Success(data = orderCartEntity.orderCartId)
        } catch (e: Exception) {
            Result.Error(error = DataError.Local.DISK_FULL)
        }
    }

    override suspend fun deleteOrderCart() {
        orderCartDao.deleteOrderCart()
    }
}