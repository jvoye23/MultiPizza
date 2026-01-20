package com.jvcodingsolutions.multipizza.features.order_menu.product_detail

import com.jvcodingsolutions.multipizza.core.domain.model.MenuCardItem
import com.jvcodingsolutions.multipizza.core.domain.model.OrderCart
import com.jvcodingsolutions.multipizza.core.domain.model.PizzaTopping
import com.jvcodingsolutions.multipizza.core.presentation.design_system.model.ProductUi

data class ProductDetailState(
    val menuCardItem: MenuCardItem? = null,
    val currentOrderCart: OrderCart? = null,
    val currentOrderCartId: String? = null,
    val productUi: ProductUi? = null,
    val totalCartValue: Int = 0,
    val pizzaToppings: List<PizzaTopping> = emptyList()
)
