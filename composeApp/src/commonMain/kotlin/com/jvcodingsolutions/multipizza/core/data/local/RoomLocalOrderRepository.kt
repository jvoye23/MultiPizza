package com.jvcodingsolutions.multipizza.core.data.local

import androidx.sqlite.SQLiteException
import com.jvcodingsolutions.multipizza.core.database.dao.OrderDao
import com.jvcodingsolutions.multipizza.core.database.mapper.toOrder
import com.jvcodingsolutions.multipizza.core.database.mapper.toOrderEntity
import com.jvcodingsolutions.multipizza.core.domain.OrderItemId
import com.jvcodingsolutions.multipizza.core.domain.OrderRepository
import com.jvcodingsolutions.multipizza.core.domain.model.Order
import com.jvcodingsolutions.multipizza.core.domain.util.DataError
import com.jvcodingsolutions.multipizza.core.domain.util.Result
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class RoomLocalOrderRepository(
    private val orderDao: OrderDao
): OrderRepository {
    override fun getOrders(): Flow<List<Order?>> {
        val orders = orderDao.getOrders()
            .map { orderEntities ->
                orderEntities.map { it.toOrder() }
            }
        return orders
    }

    override suspend fun upsertOrder(order: Order): Result<OrderItemId, DataError.Local> {
        return try {
            val orderEntity = order.toOrderEntity()
            orderDao.upsertOrder(orderEntity)

            Result.Success(data = orderEntity.orderId)

        } catch (e: SQLiteException) {
            Result.Error(error = DataError.Local.DISK_FULL)

        }
    }

    override suspend fun deleteOrders() {
        orderDao.deleteAllOrders()
    }
}