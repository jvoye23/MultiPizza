package com.jvcodingsolutions.multipizza.core.presentation.design_system.model

import com.jvcodingsolutions.multipizza.core.domain.model.MenuCardItem
import com.jvcodingsolutions.multipizza.core.domain.model.OrderStatus
import com.jvcodingsolutions.multipizza.core.presentation.design_system.util.UiText

data class OrderUi(
    val orderId: String,
    val menuCardItems: List<MenuCardItem>,
    val totalAmount: String,
    val orderStatus: OrderStatus,
    val formattedOrderCreatedAtTime: UiText,
    val earliestPickUpTime: UiText,
    val scheduledPickUpTime: UiText,
    val comment: String
)
