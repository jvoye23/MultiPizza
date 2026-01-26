package com.jvcodingsolutions.multipizza.features.order_cart.presentation.order_confirmation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class OrderConfirmationViewModel(
    private val orderId: String,
    private val pickupTime: String
): ViewModel() {

    private val _state = MutableStateFlow(OrderConfirmationState(orderId = orderId, pickUpTime = pickupTime))
    val state = _state.asStateFlow()


}




