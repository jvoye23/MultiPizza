package com.jvcodingsolutions.multipizza.core.database.mapper

import com.jvcodingsolutions.multipizza.core.database.entity.OrderCartEntity
import com.jvcodingsolutions.multipizza.core.database.entity.OrderEntity
import com.jvcodingsolutions.multipizza.core.database.entity.ProductEntity
import com.jvcodingsolutions.multipizza.core.database.entity.ToppingEntity
import com.jvcodingsolutions.multipizza.core.domain.model.Order
import com.jvcodingsolutions.multipizza.core.domain.model.OrderCart
import com.jvcodingsolutions.multipizza.core.domain.model.Product
import com.jvcodingsolutions.multipizza.core.domain.model.Topping
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

fun ProductEntity.toProduct(): Product {
    return Product(
        id = id,
        name = name,
        price = price,
        productCategory = productCategory,
        imageUrl = imageUrl,
        ingredients = ingredients,
        toppings = toppings
    )
}

fun Product.toProductEntity(): ProductEntity {
    return ProductEntity(
        id = id,
        name = name,
        price = price,
        productCategory = productCategory,
        imageUrl = imageUrl,
        ingredients = ingredients,
        toppings = toppings
    )
}

fun Topping.toToppingEntity(): ToppingEntity {
    return ToppingEntity(
        id = id,
        name = name,
        price = price,
        imageUrl = imageUrl
    )
}

fun ToppingEntity.toTopping(): Topping {
    return Topping(
        id = id,
        name = name,
        price = price,
        imageUrl = imageUrl
    )
}

@OptIn(ExperimentalTime::class)
fun OrderEntity.toOrder(): Order {
    return Order(
        orderId = orderId,
        menuCardItems = menuCardItems,
        totalAmount = totalAmount,
        orderStatus = orderStatus,
        orderCreatedAt = Instant.fromEpochMilliseconds(orderCreatedAt),
        earliestPickUpTime = Instant.fromEpochMilliseconds(earliestPickUpTime),
        scheduledPickUpTime = Instant.fromEpochMilliseconds(scheduledPickUpTime),
        comment = comment
    )
}

@OptIn(ExperimentalTime::class)
fun Order.toOrderEntity(): OrderEntity {
    return OrderEntity(
        orderId = orderId,
        menuCardItems = menuCardItems,
        totalAmount = totalAmount,
        orderStatus = orderStatus,
        orderCreatedAt = orderCreatedAt.toEpochMilliseconds(),
        earliestPickUpTime = earliestPickUpTime.toEpochMilliseconds(),
        scheduledPickUpTime = scheduledPickUpTime.toEpochMilliseconds(),
        comment = comment
    )
}

fun OrderCart.toOrderCartEntity(): OrderCartEntity {
    return OrderCartEntity(
        orderCartId = orderCartId,
        menuCardItems = items
    )
}

fun OrderCartEntity.toOrderCart(): OrderCart {
     return OrderCart(
        items = menuCardItems,
        orderCartId = orderCartId
    )
}