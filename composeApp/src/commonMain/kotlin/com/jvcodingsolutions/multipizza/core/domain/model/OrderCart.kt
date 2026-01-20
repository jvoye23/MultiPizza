package com.jvcodingsolutions.multipizza.core.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class OrderCart(
    val orderCartId: String,
    val items: List<MenuCardItem> = emptyList()
) {
    val totalPrice: Int
        get() = items.sumOf { it.productUi.price * it.quantity }
    val totalQuantity: Int
        get() = items.sumOf { it.quantity }
}
