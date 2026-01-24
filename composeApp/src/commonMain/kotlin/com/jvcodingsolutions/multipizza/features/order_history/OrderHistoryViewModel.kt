package com.jvcodingsolutions.multipizza.features.order_history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jvcodingsolutions.multipizza.core.domain.OrderRepository
import com.jvcodingsolutions.multipizza.features.order_history.mappers.toOrderUi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class OrderHistoryViewModel(
    private val orderRepository: OrderRepository
): ViewModel() {
    private val _state = MutableStateFlow(OrderHistoryState())

    private var hasLoadedInitialData = false

    val state = _state
        .onStart {

            if (!hasLoadedInitialData) {
                getOrderItems()


                hasLoadedInitialData = true
            }
        }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5_000L),
            _state.value

        )

    private fun getOrderItems() {
        viewModelScope.launch {
            orderRepository.getOrders()
                .collect { orders ->
                    _state.value = _state.value.copy(
                        orderHistoryItems = orders.map { it?.toOrderUi()}
                    )
                }
        }
    }
}