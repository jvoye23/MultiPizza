package com.jvcodingsolutions.multipizza.features.order_cart.presentation.cart_checkout

import com.jvcodingsolutions.multipizza.core.domain.model.MenuCardItem

sealed interface CartCheckoutAction {
    data object OnSelectEarliestAvailableTime: CartCheckoutAction
    data object OnNavigateBackClick: CartCheckoutAction

    data object OnToggleOrderDetailsList: CartCheckoutAction

    data class OnAddOnClick(val menuCardItem: MenuCardItem): CartCheckoutAction

    data object OnPlaceOrderClick: CartCheckoutAction

}