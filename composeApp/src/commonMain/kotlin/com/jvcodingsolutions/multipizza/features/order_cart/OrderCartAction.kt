@file:OptIn(ExperimentalUuidApi::class, ExperimentalMaterial3Api::class)

package com.jvcodingsolutions.multipizza.features.order_cart

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.TimePickerState
import com.jvcodingsolutions.multipizza.core.domain.model.MenuCardItem
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

interface OrderCartAction {
    data object OnProceedToCheckoutButtonClick: OrderCartAction
    data class OnPlusClick(val menuCardItemId: Uuid) : OrderCartAction
    data class OnMinusClick(val menuCardItemId: Uuid) : OrderCartAction
    data class OnTrashBinClick(val menuCardItemId: Uuid) : OrderCartAction
    data class OnAddOnItemClick(val menuCardItem: MenuCardItem) : OrderCartAction
    data object OnSelectEarliestAvailableTime: OrderCartAction
    data object OnNavigateBackClick: OrderCartAction
    data object OnNavigateBackToMenu: OrderCartAction
    data object OnToggleOrderDetailsList: OrderCartAction
    data class OnAddOnClick(val menuCardItem: MenuCardItem): OrderCartAction
    data object OnPlaceOrderClick: OrderCartAction
    data object OnToggleTimePickerDialog: OrderCartAction
    data object OnToggleDatePickerDialog: OrderCartAction

    data class OnConfirmDate(val selectedDateMillis: Long): OrderCartAction
    data class OnConfirmTime(val selectedTime: Long): OrderCartAction
}