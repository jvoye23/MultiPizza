@file:OptIn(ExperimentalUuidApi::class)

package com.jvcodingsolutions.multipizza.features.order_menu.product_detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jvcodingsolutions.multipizza.core.domain.OrderCartRepository
import com.jvcodingsolutions.multipizza.core.domain.ProductRepository
import com.jvcodingsolutions.multipizza.core.domain.model.MenuCardItem
import com.jvcodingsolutions.multipizza.core.domain.model.OrderCart
import com.jvcodingsolutions.multipizza.core.domain.model.PizzaTopping
import com.jvcodingsolutions.multipizza.core.presentation.design_system.mapper.toToppingUi
import com.jvcodingsolutions.multipizza.core.presentation.design_system.util.asUiText
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.time.Clock
import kotlin.uuid.ExperimentalUuidApi

class ProductDetailViewModel(
    private val productRepository: ProductRepository,
    private val cartRepository: OrderCartRepository,
    private val productId: String
): ViewModel() {

    private val eventChannel = Channel<ProductDetailEvent>()
    val events = eventChannel.receiveAsFlow()

    private val _state = MutableStateFlow(ProductDetailState())
    private var hasLoadedInitialData = false

    val state = _state
        .onStart {

            if (!hasLoadedInitialData) {
                getProductFromRepo(productId)
                getToppingsFromRepo()
                getCurrentOrder()
                hasLoadedInitialData = true
            }

        }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5_000L),
            _state.value
        )

    fun onAction(action: ProductDetailAction) {
        when(action) {
            is ProductDetailAction.OnClickAddToCart -> {addToCart(action.menuCardItem)}
            is ProductDetailAction.OnMinusClick -> {decreaseQuantity(action.pizzaToppingItem)}
            is ProductDetailAction.OnPlusClick -> {addQuantity(action.pizzaToppingItem)}
            is ProductDetailAction.OnPizzaToppingCardClick -> { onPizzaToppingCardClick(action.pizzaToppingItem) }
            else -> Unit

        }
    }

    private fun getCurrentOrder() {
        viewModelScope.launch {
            cartRepository.getOrderCart()
                .collect { orderCart ->
                    _state.update {
                        it.copy(
                            currentOrderCart = orderCart,
                            currentOrderCartId = orderCart?.orderCartId

                        )
                    }
                }
        }
    }


    private fun addToCart(menuCardItem: MenuCardItem) {
        viewModelScope.launch {

            val updatedPizzaToppings = _state.value.pizzaToppings
            val updatedMenuCardItem = menuCardItem.copy(
                productUi = menuCardItem.productUi.copy(
                    pizzaToppings = updatedPizzaToppings
                ),
                quantity = 1
            )

            val currentItems = _state.value.currentOrderCart?.items ?: emptyList()
            val updatedItems = currentItems + updatedMenuCardItem

            val orderCart = OrderCart(
                orderCartId = _state.value.currentOrderCartId ?: Clock.System.now().toString().takeLast(5),
                items = updatedItems
            )

            when(val result = cartRepository.upsertOrderCart(orderCart)) {
                is com.jvcodingsolutions.multipizza.core.domain.util.Result.Error -> {
                    eventChannel.send(ProductDetailEvent.Error(result.error.asUiText()))
            }
                is com.jvcodingsolutions.multipizza.core.domain.util.Result.Success -> {
                    eventChannel.send(ProductDetailEvent.ProductAddedToCart)
                }
            }
        }
    }

    private fun addQuantity(pizzaToppingItem: PizzaTopping) {
        val itemPrice = pizzaToppingItem.toppingUi.price

        _state.update { currentState ->
            val updatedToppings = currentState.pizzaToppings.map { item ->
                if (item.toppingUi.id == pizzaToppingItem.toppingUi.id) {
                    val newQuantity = item.quantity + 1
                    item.copy(
                        quantity = newQuantity
                    )
                } else {
                    item
                }
            }
            currentState.copy(
                pizzaToppings = updatedToppings,
                totalCartValue = currentState.totalCartValue + itemPrice
            )
        }
    }

    private fun decreaseQuantity(pizzaToppingItem: PizzaTopping) {
        val itemPrice = pizzaToppingItem.toppingUi.price
        _state.update { currentState ->
            val updatedToppings = currentState.pizzaToppings.map { item ->
                if (item.toppingUi.id == pizzaToppingItem.toppingUi.id) {
                    val newQuantity = (item.quantity - 1).coerceAtLeast(0)
                    item.copy(
                        quantity = newQuantity,
                        isSelected = newQuantity > 0
                    )
                } else {
                    item
                }
            }
            currentState.copy(
                pizzaToppings = updatedToppings,
                totalCartValue = currentState.totalCartValue - itemPrice
            )
        }
    }

    private fun onPizzaToppingCardClick(pizzaToppingItem: PizzaTopping) {
        val itemPrice = pizzaToppingItem.toppingUi.price
        _state.update { currentState ->
            // 1. Iterate efficiently over the list
            val updatedToppings = currentState.pizzaToppings.map { item ->
                // 2. Find the item to change
                if (item.toppingUi.id == pizzaToppingItem.toppingUi.id) {
                    // 3. Create a COPY with the new value (Immutability)
                    // If it was selected, unselect it. If unselected, select it.
                    item.copy(
                        isSelected = !item.isSelected,
                        quantity = if (item.quantity == 0) 1 else item.quantity
                    )
                } else {
                    // 4. Important: Return the EXACT SAME instance for unchanged items.
                    // This ensures Compose knows these items didn't change and skips recomposition for them.
                    item
                }
            }
            currentState.copy(
                pizzaToppings = updatedToppings,
                totalCartValue = currentState.totalCartValue + itemPrice
            )
        }
    }

    private suspend fun getProductFromRepo(productId: String) {
        val productItem = productRepository.getProductById(productId)
        val price = productItem?.price



        _state.update { it.copy(
            menuCardItem = productItem?.let { productUi ->
                MenuCardItem(
                    productUi = productUi,
                    quantity = 1,
                )
            }
        ) }

        _state.update { it.copy(
            productUi = productItem,
            totalCartValue = price ?: 0
        ) }
    }

    private fun getToppingsFromRepo() {
        viewModelScope.launch {
            productRepository.getToppingItems()
                .collect { toppings ->
                    _state.update {
                        it.copy(
                            pizzaToppings = toppings.map { topping ->
                                PizzaTopping(
                                    toppingUi = topping.toToppingUi(),
                                    isSelected = false,
                                    quantity = 0
                                )
                            }
                        )
                    }
                }
        }
    }
}