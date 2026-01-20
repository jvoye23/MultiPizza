package com.jvcodingsolutions.multipizza.features.order_cart.presentation.cart_overview

import com.jvcodingsolutions.multipizza.core.domain.model.MenuCardItem

data class CartOverviewState(
    val orderCartItems: List<MenuCardItem> = emptyList(),
    val totalCartValue: Int = 0
)
