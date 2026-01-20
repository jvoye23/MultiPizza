package com.jvcodingsolutions.multipizza.features.order_menu.product_menu

import com.jvcodingsolutions.multipizza.core.domain.model.MenuCardItem
import com.jvcodingsolutions.multipizza.core.domain.model.ProductCategory

sealed interface ProductMenuAction {
    data class OnMenuItemCardClick(val menuCardItem: MenuCardItem): ProductMenuAction
    data class OnChangeProductCategoryFilter(val categoryFilter: ProductCategory): ProductMenuAction
    data class OnAddToCartClick(val menuCardItem: MenuCardItem): ProductMenuAction
    data class OnTrashBinClick(val menuCardItem: MenuCardItem): ProductMenuAction
    data class OnMinusClick(val menuCardItem: MenuCardItem) : ProductMenuAction
    data class OnPlusClick(val menuCardItem: MenuCardItem) : ProductMenuAction

}