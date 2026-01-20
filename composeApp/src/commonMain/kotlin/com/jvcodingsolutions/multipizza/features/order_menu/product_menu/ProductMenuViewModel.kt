@file:OptIn(ExperimentalUuidApi::class)

package com.jvcodingsolutions.multipizza.features.order_menu.product_menu

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jvcodingsolutions.multipizza.core.domain.OrderCartRepository
import com.jvcodingsolutions.multipizza.core.domain.ProductRepository
import com.jvcodingsolutions.multipizza.core.domain.model.MenuCardItem
import com.jvcodingsolutions.multipizza.core.presentation.design_system.mapper.toProductUi
import com.jvcodingsolutions.multipizza.core.presentation.design_system.util.textAsFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.uuid.ExperimentalUuidApi

class ProductMenuViewModel(
    private val productRepository: ProductRepository,
    private val cartRepository: OrderCartRepository
): ViewModel() {

    private val _state = MutableStateFlow(ProductMenuState())
    private var hasLoadedInitialData = false

    val state = _state
        .onStart {

            if (!hasLoadedInitialData) {
                productRepository.fetchProductCatalog()
                getProducts()
                searchProduct()
                //deleteCart()
                hasLoadedInitialData = true
            }
        }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5_000L),
            _state.value
        )

    private fun deleteCart() {
        viewModelScope.launch {
            cartRepository.deleteOrderCart()
        }
    }

    private fun getProducts() {
        viewModelScope.launch {
            productRepository.getProductItems()
                .collect { products ->
                    /*_state.update { it ->
                        it.copy(
                            products = products.map { it.toProductUi() }
                        )
                    }*/
                    _state.update { it ->
                        it.copy(
                            menuCardItems = products.map {
                                MenuCardItem(
                                    productUi = it.toProductUi(),
                                    quantity = 0,
                                )
                            },
                            dataSource = products.map {
                                MenuCardItem(
                                    productUi = it.toProductUi(),
                                    quantity = 0,
                                )
                            }
                        )
                    }
                }
        }
    }


    fun onAction(action: ProductMenuAction) {
        when(action) {
            is ProductMenuAction.OnMenuItemCardClick -> {}
            is ProductMenuAction.OnChangeProductCategoryFilter -> {
                _state.update { it.copy(
                    categoryFilter = action.categoryFilter
                ) }
            }

            is ProductMenuAction.OnAddToCartClick -> { onAddToCart(action.menuCardItem) }
            is ProductMenuAction.OnTrashBinClick -> { onTrashBinClick(action.menuCardItem) }
            is ProductMenuAction.OnMinusClick -> { decreaseQuantity(action.menuCardItem) }
            is ProductMenuAction.OnPlusClick -> { addQuantity(action.menuCardItem) }
        }
    }



    private fun onAddToCart(menuCardItem: MenuCardItem) {
        _state.update { currentState ->
            val updatedMenuCartItems = currentState.menuCardItems.map { item ->
                if (item.productUi.id == menuCardItem.productUi.id) {
                    item.copy(
                        quantity = 1
                    )
                } else {
                    item
                }
            }
            currentState.copy(
                menuCardItems = updatedMenuCartItems,
            )
        }
    }



    private fun onTrashBinClick(menuCardItem: MenuCardItem) {
        _state.update { currentState ->
            val updatedMenuCartItems = currentState.menuCardItems.map { item ->
                if (item.productUi.id == menuCardItem.productUi.id) {
                    item.copy(
                        quantity = 0
                    )
                } else {
                    item
                }
            }
            currentState.copy(
                menuCardItems = updatedMenuCartItems
            )
        }
    }

    private fun addQuantity(menuCardItem: MenuCardItem) {
        val itemPrice = menuCardItem.productUi.price

        _state.update { currentState ->
            val updatedMenuCartItems = currentState.menuCardItems.map { item ->
                if (item.productUi.id == menuCardItem.productUi.id) {
                    val newQuantity = item.quantity + 1
                    item.copy(
                        quantity = newQuantity
                    )
                } else {
                    item
                }
            }
            currentState.copy(
                menuCardItems = updatedMenuCartItems,
            )
        }
    }

    private fun decreaseQuantity(menuCardItem: MenuCardItem) {
        val itemPrice = menuCardItem.productUi.price
        _state.update { currentState ->
            val updatedMenuCartItems = currentState.menuCardItems.map { item ->
                if (item.productUi.id == menuCardItem.productUi.id) {
                    val newQuantity = (item.quantity - 1).coerceAtLeast(0)
                    item.copy(
                        quantity = newQuantity
                    )
                } else {
                    item
                }
            }
            currentState.copy(
                menuCardItems = updatedMenuCartItems
            )
        }
    }

    fun searchProduct() {
        _state.value.searchInput.textAsFlow()
            .onEach { input ->
                val searchedItems = state.value.dataSource
                    .filter { it.productUi.name.contains(input, ignoreCase = true) }
                _state.update { it.copy(
                    menuCardItems = searchedItems
                )}
            }
            .launchIn(viewModelScope)
    }
}