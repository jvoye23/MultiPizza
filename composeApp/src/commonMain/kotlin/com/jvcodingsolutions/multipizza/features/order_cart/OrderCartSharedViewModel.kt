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
import com.jvcodingsolutions.multipizza.core.presentation.design_system.util.asUiText
import com.jvcodingsolutions.multipizza.core.presentation.design_system.util.combineToInstant
import com.jvcodingsolutions.multipizza.core.presentation.design_system.util.toLocalDate
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Clock
import kotlin.time.Duration.Companion.minutes
import kotlin.time.Instant
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

class OrderCartSharedViewModel(
    private val orderCartRepository: OrderCartRepository,
    private val orderRepository: OrderRepository,
    private val productRepository: ProductRepository
): ViewModel() {

    private val _state = MutableStateFlow(OrderCartState())

    private val eventChannel = Channel<OrderCartEvent>()
    val events = eventChannel.receiveAsFlow()
    private var hasLoadedInitialData = false

    val state = _state
        .onStart {

            if (!hasLoadedInitialData) {
                getCartItems()
                getRecommendedAddOns()
                deleteAllOrders()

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
            OrderCartAction.OnSelectEarliestAvailableTime -> {selectEarliestAvailableTime()}
            is OrderCartAction.OnToggleOrderDetailsList -> { toggleOrderDetailsList() }
            is OrderCartAction.OnAddOnClick -> {}
            is OrderCartAction.OnTrashBinClick -> {deleteItemFromOrderCart(action.menuCardItemId)}
            is OrderCartAction.OnPlusClick -> {increaseQuantity(action.menuCardItemId)}
            is OrderCartAction.OnMinusClick -> {decreaseQuantity(action.menuCardItemId)}
            is OrderCartAction.OnPlaceOrderClick -> {placeOrder()}
            OrderCartAction.OnToggleDatePickerDialog -> {toggleDatePickerDialog()}
            OrderCartAction.OnToggleTimePickerDialog -> {toggleTimePickerDialog()}
            is OrderCartAction.OnConfirmDate -> {confirmDate(action.selectedDateMillis)}
            is OrderCartAction.OnConfirmTime -> {confirmTime(action.selectedTime)}

            else -> Unit
        }
    }

    private fun deleteAllOrders() {
        viewModelScope.launch {
            orderRepository.deleteOrders()
        }
    }

    private fun placeOrder() {
        viewModelScope.launch {
            val newOrder = Order(
                orderId = Clock.System.now().toString().takeLast(6).dropLast(1),
                menuCardItems = _state.value.orderCart?.items ?: emptyList(),
                totalAmount = _state.value.orderCart?.totalPrice ?: 0,
                orderStatus = OrderStatus.IN_PROGRESS,
                orderCreatedAt = Clock.System.now(),
                earliestPickUpTime = Clock.System.now().plus(duration = 60.minutes),
                scheduledPickUpTime = combineToInstant(_state.value.selectedDate, _state.value.selectedTime),
                comment = _state.value.commentTextState.text as String
            )

            when(val result = orderRepository.upsertOrder(newOrder)) {
                is com.jvcodingsolutions.multipizza.core.domain.util.Result.Error -> {
                    eventChannel.send(OrderCartEvent.Error(result.error.asUiText()))
                }

                is com.jvcodingsolutions.multipizza.core.domain.util.Result.Success -> {

                    eventChannel.send(OrderCartEvent.OrderIsPlaced(order = newOrder))
                    orderCartRepository.deleteOrderCart()

                }
            }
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

    private fun toggleDatePickerDialog() {
        _state.update {
            it.copy(
                isDatePickerDialogVisible = !it.isDatePickerDialogVisible,
                isScheduleTimeSelected = !it.isScheduleTimeSelected,
                isEarliestAvailableTimeSelected = !it.isEarliestAvailableTimeSelected
            )
        }
    }

    private fun confirmDate(selectedDateMillis: Long) {
        val newDate = Instant.fromEpochMilliseconds(selectedDateMillis).toLocalDate()

        _state.update {
            it.copy(
                selectedDate = newDate,
                isDatePickerDialogVisible = false,
                isTimePickerDialogVisible = true
            )
        }
    }

    private fun toggleTimePickerDialog() {
        _state.update {
            it.copy(
                isTimePickerDialogVisible = !it.isTimePickerDialogVisible
            )
        }
    }

    private fun confirmTime(selectedTime: Long) {
        val newTime = Instant.fromEpochMilliseconds(selectedTime).toLocalDateTime(TimeZone.UTC).time
        _state.update { it.copy(
            selectedTime = newTime,
            isTimePickerDialogVisible = false
        ) }
    }

    private fun selectEarliestAvailableTime() {
        _state.update { it.copy(
            isEarliestAvailableTimeSelected = !it.isEarliestAvailableTimeSelected,
            isScheduleTimeSelected = !it.isScheduleTimeSelected
        ) }
    }

}