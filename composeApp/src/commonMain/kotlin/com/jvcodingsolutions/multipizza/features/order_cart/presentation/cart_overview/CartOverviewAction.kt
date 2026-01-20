package com.jvcodingsolutions.multipizza.features.order_cart.presentation.cart_overview

import com.jvcodingsolutions.multipizza.core.domain.model.MenuCardItem

sealed interface CartOverviewAction {
    data object OnProceedToCheckoutButtonClick: CartOverviewAction
    data class OnPlusClick(val menuCardItem: MenuCardItem) : CartOverviewAction
    data class OnMinusClick(val menuCardItem: MenuCardItem) : CartOverviewAction
    data class OnTrashBinClick(val menuCardItem: MenuCardItem) : CartOverviewAction

    data class OnAddOnItemClick(val menuCardItem: MenuCardItem) : CartOverviewAction
}