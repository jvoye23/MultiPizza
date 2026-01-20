package com.jvcodingsolutions.multipizza.features.order_menu.product_menu

import androidx.compose.foundation.text.input.TextFieldState
import com.jvcodingsolutions.multipizza.core.domain.model.MenuCardItem
import com.jvcodingsolutions.multipizza.core.domain.model.OrderCart
import com.jvcodingsolutions.multipizza.core.domain.model.ProductCategory
import com.jvcodingsolutions.multipizza.core.presentation.design_system.model.ProductUi

data class ProductMenuState(
    val isProductDataLoaded: Boolean = false,
    val selectedMenuCardItem: MenuCardItem? = null,
    val isSelected: Boolean = false,

    val selectedItems: List<MenuCardItem> = emptyList(),
    val selectedItemId: String? = null,

    val selectedItemTotalPrice: String? = getItemTotalPriceById(selectedItems = selectedItems, selectedItemId = selectedItemId),
    val selectedItemQuantity: Int? = getItemQuantityById(selectedItems = selectedItems, selectedItemId = selectedItemId),

    val categoryFilter: ProductCategory? = null,

    val products: List<ProductUi> = emptyList<ProductUi>(),
    val menuCardItems: List<MenuCardItem> = emptyList(),
    val dataSource: List<MenuCardItem> = emptyList(),


    val searchInput: TextFieldState = TextFieldState(),

    val orderCart: OrderCart? = null
)

private fun getItemTotalPriceById(selectedItems: List<MenuCardItem>, selectedItemId: String?) : String? {
    return if (selectedItemId != null) {
        val selectedItem = selectedItems.first { item ->
            item.productUi.id == selectedItemId
        }
        selectedItem.productUi.price.toString()

    } else {
        null
    }
}

private fun getItemQuantityById(selectedItems: List<MenuCardItem>, selectedItemId: String?): Int? {
    return if (selectedItemId != null) {
        val selectedItem = selectedItems.first { item ->
            item.productUi.id == selectedItemId
        }
        selectedItem.quantity
    } else {
        null
    }
}