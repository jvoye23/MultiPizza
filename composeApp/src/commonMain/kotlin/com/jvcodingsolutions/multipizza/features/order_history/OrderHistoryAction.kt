package com.jvcodingsolutions.multipizza.features.order_history

sealed interface OrderHistoryAction {
    data object OnGoToMenuClick: OrderHistoryAction
}