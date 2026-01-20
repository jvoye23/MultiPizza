package com.jvcodingsolutions.multipizza.features.order_menu.product_detail

import com.jvcodingsolutions.multipizza.core.domain.model.MenuCardItem
import com.jvcodingsolutions.multipizza.core.domain.model.PizzaTopping

sealed interface ProductDetailAction {
    data object OnNavigateBackClick: ProductDetailAction
    data class OnClickAddToCart(val menuCardItem: MenuCardItem) : ProductDetailAction
    data class OnMinusClick(val pizzaToppingItem: PizzaTopping) : ProductDetailAction
    data class OnPlusClick(val pizzaToppingItem: PizzaTopping) : ProductDetailAction
    data class OnPizzaToppingCardClick(val pizzaToppingItem: PizzaTopping): ProductDetailAction
}