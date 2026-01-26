package com.jvcodingsolutions.multipizza.features.order_cart.presentation.cart_checkout

import androidx.compose.foundation.text.input.TextFieldState
import com.jvcodingsolutions.multipizza.core.domain.model.MenuCardItem
import com.jvcodingsolutions.multipizza.core.presentation.design_system.model.OrderUi

data class CartCheckoutState(
    val orderUi: OrderUi? = null,
    val isEarliestAvailableTimeSelected: Boolean = true,
    val isScheduleTimeSelected: Boolean = false,
    val isOrderDetailsListExpanded: Boolean = false,
    val addOnItems: List<MenuCardItem> = emptyList(),
    val commentTextState: TextFieldState = TextFieldState(),
    val selectedDateMillis: Long? = null,
    val isDatePickerDialogVisible: Boolean = false,
    val isTimePickerDialogVisible: Boolean = false,
)
