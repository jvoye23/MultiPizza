package com.jvcodingsolutions.multipizza.features.order_cart

import androidx.compose.foundation.text.input.TextFieldState
import com.jvcodingsolutions.multipizza.core.domain.model.MenuCardItem
import com.jvcodingsolutions.multipizza.core.domain.model.Order
import com.jvcodingsolutions.multipizza.core.domain.model.OrderCart
import com.jvcodingsolutions.multipizza.core.presentation.design_system.model.OrderUi

data class OrderCartState(
    val orderCart: OrderCart? = null,
    val recommendedAddOns: List<MenuCardItem> = emptyList(),
    val orderUi: OrderUi? = null,
    val isEarliestAvailableTimeSelected: Boolean = true,
    val isScheduleTimeSelected: Boolean = false,
    val isOrderDetailsListExpanded: Boolean = false,
    //val addOnItems: List<MenuCardItem> = emptyList(),
    val commentTextState: TextFieldState = TextFieldState(),
    val newOrder: Order? = null
)