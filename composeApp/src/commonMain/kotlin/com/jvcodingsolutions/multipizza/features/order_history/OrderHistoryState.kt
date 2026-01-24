package com.jvcodingsolutions.multipizza.features.order_history

import com.jvcodingsolutions.multipizza.core.presentation.design_system.model.OrderUi

data class OrderHistoryState(
    val orderHistoryItems: List<OrderUi?> = emptyList(),
    val isLoading: Boolean = false
)
