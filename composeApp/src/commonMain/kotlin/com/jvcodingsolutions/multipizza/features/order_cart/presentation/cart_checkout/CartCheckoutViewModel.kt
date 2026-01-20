package com.jvcodingsolutions.multipizza.features.order_cart.presentation.cart_checkout

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CartCheckoutViewModel: ViewModel() {

    private val _state = MutableStateFlow(CartCheckoutState())
    val state = _state.asStateFlow()

    fun onAction(action: CartCheckoutAction) {
        when(action) {
            is CartCheckoutAction.OnSelectEarliestAvailableTime -> {}
            is CartCheckoutAction.OnToggleOrderDetailsList -> { toggleOrderDetailsList() }
            is CartCheckoutAction.OnAddOnClick -> {}

            else -> Unit
        }
    }

    private fun toggleOrderDetailsList() {
        _state.update {
            it.copy(
                isOrderDetailsListExpanded = !it.isOrderDetailsListExpanded
            )
        }
    }
}