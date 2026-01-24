@file:OptIn(ExperimentalUuidApi::class)

package com.jvcodingsolutions.multipizza.features.order_cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jvcodingsolutions.multipizza.core.domain.OrderCartRepository
import com.jvcodingsolutions.multipizza.core.domain.OrderRepository
import com.jvcodingsolutions.multipizza.core.domain.ProductRepository
import com.jvcodingsolutions.multipizza.core.domain.model.MenuCardItem
import com.jvcodingsolutions.multipizza.core.domain.model.Order
import com.jvcodingsolutions.multipizza.core.domain.model.OrderStatus
import com.jvcodingsolutions.multipizza.core.domain.model.ProductCategory
import com.jvcodingsolutions.multipizza.core.presentation.design_system.mapper.toProductUi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.time.Clock
import kotlin.time.Duration.Companion.minutes
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

class OrderCartSharedViewModel(
    private val orderCartRepository: OrderCartRepository,
    private val orderRepository: OrderRepository,
    private val productRepository: ProductRepository
): ViewModel() {

    private val _state = MutableStateFlow(OrderCartState())
    private var hasLoadedInitialData = false

    val state = _state
        .onStart {

            if (!hasLoadedInitialData) {
                getCartItems()
                getRecommendedAddOns()

                hasLoadedInitialData = true
            }
        }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5_000L),
            _state.value

        )
    fun onAction(action: OrderCartAction) {
        when(action) {
            is OrderCartAction.OnSelectEarliestAvailableTime -> {}
            is OrderCartAction.OnToggleOrderDetailsList -> { toggleOrderDetailsList() }
            is OrderCartAction.OnAddOnClick -> {}
            is OrderCartAction.OnTrashBinClick -> {deleteItemFromOrderCart(action.menuCardItemId)}
            is OrderCartAction.OnPlusClick -> {increaseQuantity(action.menuCardItemId)}
            is OrderCartAction.OnMinusClick -> {decreaseQuantity(action.menuCardItemId)}
            is OrderCartAction.OnPlaceOrderClick -> {placeOrder()}

            else -> Unit
        }
    }

    private fun placeOrder() {
        val newOrder = Order(
            orderId = Clock.System.now().toString().takeLast(5),
            menuCardItems = _state.value.orderCart?.items ?: emptyList(),
            totalAmount = _state.value.orderCart?.totalPrice ?: 0,
            orderStatus = OrderStatus.COMPLETED,
            orderCreatedAt = Clock.System.now(),
            earliestPickUpTime = Clock.System.now().plus(duration = 60.minutes),
            scheduledPickUpTime = Clock.System.now().plus(duration = 95.minutes),
            comment = _state.value.commentTextState.text as String
        )
        _state.update { it.copy(
            newOrder = newOrder
        ) }
        println("NEW ORDER: ${_state.value.newOrder}")

        viewModelScope.launch {
            orderRepository.upsertOrder(newOrder)
        }
    }


    private fun getCartItems() {
        viewModelScope.launch {
            orderCartRepository.getOrderCart()
                .collect { orderCart ->
                    _state.update {
                        it.copy(
                            orderCart = orderCart
                        )
                    }
                }
        }
    }

    private fun getRecommendedAddOns() {
        viewModelScope.launch {
            val addOns = productRepository.getProductItems()
                .map { productItems ->
                    productItems.filter {
                        it.productCategory == ProductCategory.SAUCES ||
                                it.productCategory == ProductCategory.ICE_CREAM
                    }
                }
                .collect { addOns ->
                    _state.update {
                        it.copy(
                            recommendedAddOns = addOns.map { productItem ->
                                MenuCardItem(
                                    productUi = productItem.toProductUi(),
                                    quantity = 0
                                )
                            }
                        )
                    }
                }
        }
    }

    private fun increaseQuantity(menuCardItemId: Uuid) {
        _state.update { currentState ->
            val updatedItems = currentState.orderCart?.items?.map { item ->
                if(item.id == menuCardItemId) {
                    item.copy(quantity = item.quantity + 1)
                } else {
                    item
                }
            } ?: emptyList()
            currentState.copy(
                orderCart = currentState.orderCart?.copy(items = updatedItems)
            )
        }

        viewModelScope.launch {
            if (_state.value.orderCart != null) {
                orderCartRepository.upsertOrderCart(_state.value.orderCart!!)
            }

        }
    }

    private fun decreaseQuantity(menuCardItemId: Uuid) {
        _state.update { currentState ->
            val updatedItems = currentState.orderCart?.items?.map { item ->
                if(item.id == menuCardItemId) {
                    val newQuantity = (item.quantity - 1).coerceAtLeast(1)
                    item.copy(quantity = newQuantity)
                } else {
                    item
                }
            } ?: emptyList()
            currentState.copy(
                orderCart = currentState.orderCart?.copy(items = updatedItems)
            )
        }
        viewModelScope.launch {
            if (_state.value.orderCart != null) {
                orderCartRepository.upsertOrderCart(_state.value.orderCart!!)
            }

        }
    }

    private fun deleteItemFromOrderCart(menuCardItemId: Uuid) {
        _state.update { currentState ->
            val updatedItems = currentState.orderCart?.items?.filter { it.id != menuCardItemId } ?: emptyList()
            currentState.copy(
                orderCart = currentState.orderCart?.copy(items = updatedItems)
            )
        }
        viewModelScope.launch {
            if (_state.value.orderCart != null) {
                orderCartRepository.upsertOrderCart(_state.value.orderCart!!)
            }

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