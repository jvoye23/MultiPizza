package com.jvcodingsolutions.multipizza.features.order_cart

import com.jvcodingsolutions.multipizza.core.domain.model.Order
import com.jvcodingsolutions.multipizza.core.presentation.design_system.util.UiText

interface OrderCartEvent {

    data class OrderIsPlaced(val order: Order): OrderCartEvent
    data class Error(val error: UiText): OrderCartEvent
}