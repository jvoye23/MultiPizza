@file:OptIn(ExperimentalUuidApi::class, ExperimentalMaterial3Api::class)

package com.jvcodingsolutions.multipizza.features.order_cart.presentation.cart_checkout

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.jvcodingsolutions.multipizza.core.domain.model.MenuCardItem
import com.jvcodingsolutions.multipizza.core.domain.model.OrderStatus
import com.jvcodingsolutions.multipizza.core.domain.model.ProductCategory
import com.jvcodingsolutions.multipizza.core.presentation.design_system.buttons.GradientButton
import com.jvcodingsolutions.multipizza.core.presentation.design_system.buttons.LazyPizzaRadioButton
import com.jvcodingsolutions.multipizza.core.presentation.design_system.model.OrderUi
import com.jvcodingsolutions.multipizza.core.presentation.design_system.model.ProductUi
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.Icon_ArrowLeft
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.Icon_ChevronDown
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.Icon_ChevronLeft
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.Icon_ChevronUp
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.LazyPizzaTheme
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.bg
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.body1Medium
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.label2Medium
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.label2SemiBold
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.lazyPizzaOutline
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.surfaceHigher
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.surfaceHighest
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.textPrimary
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.textSecondary
import com.jvcodingsolutions.multipizza.core.presentation.design_system.util.ObserveAsEvents
import com.jvcodingsolutions.multipizza.core.presentation.design_system.util.UiText
import com.jvcodingsolutions.multipizza.core.presentation.design_system.util.combineToInstant
import com.jvcodingsolutions.multipizza.core.presentation.design_system.util.formatPickUpTime
import com.jvcodingsolutions.multipizza.core.presentation.design_system.util.toCurrencyString
import com.jvcodingsolutions.multipizza.core.presentation.design_system.util.toLocalDate
import com.jvcodingsolutions.multipizza.features.order_cart.OrderCartAction
import com.jvcodingsolutions.multipizza.features.order_cart.OrderCartEvent
import com.jvcodingsolutions.multipizza.features.order_cart.OrderCartSharedViewModel
import com.jvcodingsolutions.multipizza.features.order_cart.OrderCartState
import com.jvcodingsolutions.multipizza.features.order_cart.components.AddCommentTextField
import com.jvcodingsolutions.multipizza.features.order_cart.components.AddOnCard
import com.jvcodingsolutions.multipizza.features.order_cart.components.LazyPizzaDatePicker
import com.jvcodingsolutions.multipizza.features.order_cart.components.LazyPizzaTimePicker
import com.jvcodingsolutions.multipizza.features.order_cart.components.OrderProductCard
import com.jvcodingsolutions.multipizza.features.order_menu.product_detail.ProductDetailEvent
import multipizza.composeapp.generated.resources.Res
import multipizza.composeapp.generated.resources.add_comment
import multipizza.composeapp.generated.resources.comments
import multipizza.composeapp.generated.resources.earliest_available_time
import multipizza.composeapp.generated.resources.earliest_pickup_time
import multipizza.composeapp.generated.resources.order_checkout
import multipizza.composeapp.generated.resources.order_details
import multipizza.composeapp.generated.resources.order_total
import multipizza.composeapp.generated.resources.pickup_time
import multipizza.composeapp.generated.resources.place_order
import multipizza.composeapp.generated.resources.recommended_add_ons
import multipizza.composeapp.generated.resources.schedule_time
import multipizza.composeapp.generated.resources.scheduled_pickup_time
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel
import kotlin.time.Clock
import kotlin.time.ExperimentalTime
import kotlin.uuid.ExperimentalUuidApi

@Composable
fun CartCheckoutScreenRoot(
    onNavigateBackClick: () -> Unit,
    onNavigateToOrderConfirmation: (orderId: String, pickupTime: String) -> Unit,
    viewModel: OrderCartSharedViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    ObserveAsEvents(viewModel.events) { event ->
        when(event) {
            is OrderCartEvent.Error -> {
                /* Toast.makeText(
                     context,
                     event.error.asString(context),
                     Toast.LENGTH_LONG
                 ).show()*/
            }
            is OrderCartEvent.OrderIsPlaced -> {
                /*Toast.makeText(
                    context,
                    R.string.tasky_item_saved,
                    Toast.LENGTH_LONG
                ).show()*/
                onNavigateToOrderConfirmation(event.order.orderId, formatPickUpTime(event.order.scheduledPickUpTime))
            }
        }
    }

    CartCheckoutScreen(
        state = state,
        onAction = { action ->
            when(action) {
                is OrderCartAction.OnNavigateBackClick -> onNavigateBackClick()
                else -> Unit
            }
            viewModel.onAction(action)
        }
    )
}

@Composable
fun CartCheckoutScreen(
    modifier: Modifier = Modifier,
    onAction: (OrderCartAction) -> Unit,
    state: OrderCartState
) {
    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = state.selectedDateMillis
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
            .background(MaterialTheme.colorScheme.bg),
    ) {
        LazyColumn (
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 16.dp),
        ) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(64.dp),
                    contentAlignment = Alignment.Center
                ) {
                    IconButton(
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .padding(horizontal = 16.dp)
                            .background(
                                shape = RoundedCornerShape(50.dp),
                                color = MaterialTheme.colorScheme.textSecondary.copy(alpha = 0.08f)
                            )
                            .size(32.dp),

                        onClick = { onAction(OrderCartAction.OnNavigateBackClick) }
                    ) {
                        Icon(
                            modifier = Modifier
                                .size(16.dp),
                            imageVector = Icon_ArrowLeft,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.textSecondary
                        )
                    }
                    Text(
                        modifier = Modifier,
                        text = stringResource(Res.string.order_checkout),
                        style = MaterialTheme.typography.body1Medium,
                        color = MaterialTheme.colorScheme.textPrimary
                    )
                }
            }
            item {
                // PICKUP Section
                PickUpTimeSection(
                    modifier = Modifier
                        .padding(horizontal = 16.dp),
                    state = state,
                    onAction = onAction
                )
                Spacer(modifier = Modifier.height(16.dp))
            }
            item {
                HorizontalDivider(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    thickness = 1.dp,
                    color = MaterialTheme.colorScheme.lazyPizzaOutline
                )
                Spacer(modifier = Modifier.height(20.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically

                ) {
                    Text(
                        modifier = Modifier,
                        text = stringResource(Res.string.order_details),
                        style = MaterialTheme.typography.label2SemiBold,
                        color = MaterialTheme.colorScheme.textSecondary
                    )
                    Box(
                        modifier = Modifier
                            .clickable { onAction(OrderCartAction.OnToggleOrderDetailsList) }
                            .size(24.dp)
                            .background(
                                color = MaterialTheme.colorScheme.surfaceHigher,
                                shape = RoundedCornerShape(8.dp) // Apply shape here
                            )
                            .border(
                                width = 1.dp,
                                color = MaterialTheme.colorScheme.lazyPizzaOutline,
                                shape = RoundedCornerShape(8.dp)
                            )
                            .clip(RoundedCornerShape(8.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            modifier = Modifier
                                .size(14.dp),
                            tint = MaterialTheme.colorScheme.textSecondary,
                            contentDescription = null,
                            imageVector = if(state.isOrderDetailsListExpanded) Icon_ChevronUp else
                                Icon_ChevronDown
                        )
                    }
                }
            }
            if (state.isOrderDetailsListExpanded){
                items(
                    items = state.orderCart?.items ?: emptyList(),
                    key = { it.productUi.id }
                ) { item ->
                    OrderProductCard(
                        modifier = Modifier
                            .padding(horizontal = 16.dp)
                            .padding(vertical = 8.dp),
                        onAction = onAction,
                        state = state,
                        menuCardItem = item
                    )
                }

            }
            item {
                Spacer(modifier = Modifier.height(20.dp))
                HorizontalDivider(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    thickness = 1.dp,
                    color = MaterialTheme.colorScheme.lazyPizzaOutline
                )
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    modifier = Modifier
                        .padding(start = 16.dp),
                    text = stringResource(Res.string.recommended_add_ons),
                    style = MaterialTheme.typography.label2SemiBold,
                    color = MaterialTheme.colorScheme.textSecondary
                )
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp)
                        .padding(top = 8.dp)
                        .padding(bottom = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(
                        items = state.recommendedAddOns
                    ) { addOnItem ->
                        AddOnCard(
                            menuCardItem = addOnItem,
                            onAddItemClick = { onAction(OrderCartAction.OnAddOnClick(menuCardItem = addOnItem))}
                        )
                    }
                }
                HorizontalDivider(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    thickness = 1.dp,
                    color = MaterialTheme.colorScheme.lazyPizzaOutline
                )
            }
            item {
                CommentSection(
                    modifier = Modifier
                        .padding(all = 16.dp),
                    state = state
                )
            }
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween

                ) {
                    Text(
                        modifier = Modifier,
                        text = stringResource(Res.string.order_total),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.textSecondary
                    )
                    state.orderCart?.totalPrice?.let {
                        Text(
                            modifier = Modifier,
                            text = it.toCurrencyString(),
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.textPrimary
                        )
                    }
                }
                GradientButton(
                    onClick = {
                        onAction(OrderCartAction.OnPlaceOrderClick) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, top = 12.dp, end = 16.dp, bottom = 32.dp),
                    buttonText = stringResource(Res.string.place_order),
                    colors = listOf(Color(0xFFF36B50), Color(0xFFF9966F)),
                    shadowColor = Color(0xFFF36B50),
                    enabled = true
                )
            }
        }
        if (state.isDatePickerDialogVisible){
            LazyPizzaDatePicker(
                onConfirm = { dateMillis ->
                    onAction(OrderCartAction.OnConfirmDate(dateMillis))
                },
                onDismiss = {
                    onAction(OrderCartAction.OnToggleDatePickerDialog)
                },
                datePickerState = datePickerState
            )
        }
        if (state.isTimePickerDialogVisible){
            LazyPizzaTimePicker(
                onConfirm = { timeMillis ->
                    onAction(OrderCartAction.OnConfirmTime(timeMillis))
                },
                onDismiss = { onAction(OrderCartAction.OnToggleTimePickerDialog) }
            )
        }

    }
}

@Composable
private fun CommentSection(
    modifier: Modifier = Modifier,
    state: OrderCartState
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .height(160.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            modifier = Modifier,
            text = stringResource(Res.string.comments),
            style = MaterialTheme.typography.label2SemiBold,
            color = MaterialTheme.colorScheme.textSecondary
        )
        AddCommentTextField(
            modifier = Modifier,
            state = state.commentTextState,
            hint = stringResource(Res.string.add_comment),
            containerColor = MaterialTheme.colorScheme.surfaceHigher
        )
    }
}


@OptIn(ExperimentalTime::class)
@Composable
private fun PickUpTimeSection(
    modifier: Modifier = Modifier,
    state: OrderCartState,
    onAction: (OrderCartAction) -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
    ) {
        Text(
            modifier = Modifier,
            text = stringResource(Res.string.pickup_time),
            style = MaterialTheme.typography.label2SemiBold,
            color = MaterialTheme.colorScheme.textSecondary
        )
        Spacer(modifier = Modifier.height(12.dp))
        LazyPizzaRadioButton(
            text = stringResource(Res.string.earliest_available_time),
            onClick = {},
            selected = state.isEarliestAvailableTimeSelected,
            containerColor = MaterialTheme.colorScheme.bg,
            borderColor = MaterialTheme.colorScheme.lazyPizzaOutline,
            selectedTextColor = MaterialTheme.colorScheme.textPrimary,
            unselectedTextColor = MaterialTheme.colorScheme.textSecondary,
            radioButtonSelectedColor = MaterialTheme.colorScheme.primary,
            radioButtonUnselectedColor = MaterialTheme.colorScheme.textSecondary,
        )
        Spacer(modifier = Modifier.height(8.dp))
        LazyPizzaRadioButton(
            text = stringResource(Res.string.schedule_time),
            onClick = {onAction(OrderCartAction.OnToggleDatePickerDialog)},
            selected = state.isScheduleTimeSelected,
            containerColor = MaterialTheme.colorScheme.bg,
            borderColor = MaterialTheme.colorScheme.lazyPizzaOutline,
            selectedTextColor = MaterialTheme.colorScheme.textPrimary,
            unselectedTextColor = MaterialTheme.colorScheme.textSecondary,
            radioButtonSelectedColor = MaterialTheme.colorScheme.primary,
            radioButtonUnselectedColor = MaterialTheme.colorScheme.textSecondary
        )
        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween

        ) {
            Text(
                modifier = Modifier,
                text = if (state.isScheduleTimeSelected) {
                     stringResource(Res.string.scheduled_pickup_time)
                } else {
                    stringResource(Res.string.earliest_pickup_time)
                },
                style = MaterialTheme.typography.label2Medium,
                color = MaterialTheme.colorScheme.textSecondary
            )
            Text(
                modifier = Modifier,
                text = if (state.isScheduleTimeSelected) {
                    formatPickUpTime(combineToInstant(state.selectedDate, state.selectedTime))
                } else {
                    state.orderUi?.earliestPickUpTime?.asString() ?: "19:15"
                },
                style = MaterialTheme.typography.label2SemiBold,
                color = MaterialTheme.colorScheme.textPrimary
            )
        }
    }
}

@Preview
@Composable
private fun CartCheckoutScreenPreview() {
    LazyPizzaTheme {
        CartCheckoutScreen(
            state = OrderCartState(
                isDatePickerDialogVisible = false,
                isTimePickerDialogVisible = false,
                recommendedAddOns = listOf(
                    MenuCardItem(
                        productUi = ProductUi(
                            id = "123",
                            name = "BBQ Sauce",
                            ingredients = "",
                            price = 59,
                            productCategory = ProductCategory.SAUCES,
                            imageUrl = "",
                            pizzaToppings = emptyList()
                        ),
                        quantity = 1,
                    ),
                    MenuCardItem(
                        productUi = ProductUi(
                            id = "123",
                            name = "Garlic Sauce",
                            ingredients = "",
                            price = 59,
                            productCategory = ProductCategory.SAUCES,
                            imageUrl = "",
                            pizzaToppings = emptyList()
                        ),
                        quantity = 1,
                    ),
                    MenuCardItem(
                        productUi = ProductUi(
                            id = "123",
                            name = "Garlic Sauce",
                            ingredients = "",
                            price = 59,
                            productCategory = ProductCategory.SAUCES,
                            imageUrl = "",
                            pizzaToppings = emptyList()
                        ),
                        quantity = 1,
                    )
                ),
                orderUi = OrderUi(
                    orderId = "123",
                    menuCardItems = emptyList(),
                    totalAmount = "$25.45",
                    orderStatus = OrderStatus.IN_PROGRESS,
                    formattedOrderCreatedAtTime = UiText.DynamicString("123"),
                    earliestPickUpTime = UiText.DynamicString("123"),
                    scheduledPickUpTime = UiText.DynamicString("123"),
                    comment = ""
                ),
                selectedDate = Clock.System.now().toLocalDate()

            ),
            onAction = {}
        )
    }
}