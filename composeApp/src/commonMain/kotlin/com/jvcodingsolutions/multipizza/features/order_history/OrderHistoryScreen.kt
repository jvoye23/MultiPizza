@file:OptIn(ExperimentalUuidApi::class)

package com.jvcodingsolutions.multipizza.features.order_history

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.jvcodingsolutions.multipizza.core.domain.model.MenuCardItem
import com.jvcodingsolutions.multipizza.core.domain.model.OrderStatus
import com.jvcodingsolutions.multipizza.core.domain.model.PizzaTopping
import com.jvcodingsolutions.multipizza.core.domain.model.ProductCategory
import com.jvcodingsolutions.multipizza.core.presentation.design_system.buttons.GradientButton
import com.jvcodingsolutions.multipizza.core.presentation.design_system.model.OrderUi
import com.jvcodingsolutions.multipizza.core.presentation.design_system.model.ProductUi
import com.jvcodingsolutions.multipizza.core.presentation.design_system.model.ToppingUi
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.LazyPizzaTheme
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.bg
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.body1Medium
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.body3Regular
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.textPrimary
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.textSecondary
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.title1Medium
import com.jvcodingsolutions.multipizza.core.presentation.design_system.util.UiText
import com.jvcodingsolutions.multipizza.features.order_cart.components.OrderHistoryCard
import multipizza.composeapp.generated.resources.Res
import multipizza.composeapp.generated.resources.go_to_menu
import multipizza.composeapp.generated.resources.no_orders_yet
import multipizza.composeapp.generated.resources.order_history
import multipizza.composeapp.generated.resources.your_orders_will_appear
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel
import kotlin.uuid.ExperimentalUuidApi

@Composable
fun OrderHistoryScreenRoot(
    onGoToMenuClick: () -> Unit,
    viewModel: OrderHistoryViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    OrderHistoryScreen(
        state = state,
        onAction = { action ->
            when (action) {
                is OrderHistoryAction.OnGoToMenuClick -> onGoToMenuClick()
            }
        }
    )
}

@Composable
fun OrderHistoryScreen(
    modifier: Modifier = Modifier,
    onAction: (OrderHistoryAction) -> Unit,
    state: OrderHistoryState,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.bg),
        verticalArrangement = Arrangement.Top,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                modifier = Modifier,
                text = stringResource(Res.string.order_history),
                style = MaterialTheme.typography.body1Medium,
                color = MaterialTheme.colorScheme.textPrimary
            )
        }
        if (state.orderHistoryItems.isNullOrEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 120.dp)
                    .padding(horizontal = 16.dp),

                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    modifier = Modifier,
                    text = stringResource(Res.string.no_orders_yet),
                    style = MaterialTheme.typography.title1Medium,
                    color = MaterialTheme.colorScheme.textPrimary
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    modifier = Modifier,
                    text = stringResource(Res.string.your_orders_will_appear),
                    style = MaterialTheme.typography.body3Regular,
                    color = MaterialTheme.colorScheme.textSecondary
                )
                Spacer(modifier = Modifier.height(20.dp))
                GradientButton(
                    onClick = { onAction(OrderHistoryAction.OnGoToMenuClick) },
                    modifier = Modifier,
                    buttonText = stringResource(Res.string.go_to_menu),
                    colors = listOf(Color(0xFFF36B50), Color(0xFFF9966F)),
                    shadowColor = Color(0xFFF36B50),
                    enabled = true
                )
            }
        }
        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
                .background(MaterialTheme.colorScheme.bg),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(items = state.orderHistoryItems) { orderUi ->
                if (orderUi != null) {
                    OrderHistoryCard(
                        orderUi = orderUi
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun OrderHistoryScreenPreview() {
    LazyPizzaTheme {
        OrderHistoryScreen(
            onAction = {},
            state = OrderHistoryState(
                orderHistoryItems = listOf(
                    OrderUi(
                        orderId = "12346",
                        totalAmount = "$25.49",
                        menuCardItems = listOf(
                            MenuCardItem(
                                productUi = ProductUi(
                                    id = "123",
                                    name = "Pizza",
                                    price = 123,
                                    productCategory = ProductCategory.PIZZA,
                                    imageUrl = "",
                                    ingredients = "ingredients",
                                    pizzaToppings = listOf(
                                        PizzaTopping(
                                            toppingUi = ToppingUi(
                                                id = "123",
                                                name = "Extra Cheese",
                                                price = 50,
                                                imageUrl = ""
                                            ),
                                            isSelected = true,
                                            quantity = 1

                                        )
                                    )
                                ),
                                quantity = 1
                            ),
                            MenuCardItem(
                                productUi = ProductUi(
                                    id = "123",
                                    name = "Pepsi",
                                    price = 123,
                                    productCategory = ProductCategory.PIZZA,
                                    imageUrl = "",
                                    ingredients = "ingredients",
                                    pizzaToppings = emptyList()
                                ),
                                quantity = 2
                            ),
                        ),
                        orderStatus = OrderStatus.IN_PROGRESS,
                        formattedOrderCreatedAtTime = UiText.DynamicString("September 25, 12:15"),
                        earliestPickUpTime = UiText.DynamicString("12:15"),
                        scheduledPickUpTime = UiText.DynamicString("13:00"),
                        comment = "Please remove tomatoes",
                    ),
                    OrderUi(
                        orderId = "12345",
                        totalAmount = "$25.49",
                        menuCardItems = listOf(
                            MenuCardItem(
                                productUi = ProductUi(
                                    id = "123",
                                    name = "Pepsi",
                                    price = 123,
                                    productCategory = ProductCategory.PIZZA,
                                    imageUrl = "",
                                    ingredients = "ingredients",
                                    pizzaToppings = emptyList()
                                ),
                                quantity = 2
                            ),
                            MenuCardItem(
                                productUi = ProductUi(
                                    id = "123",
                                    name = "Cookies Ice cream",
                                    price = 123,
                                    productCategory = ProductCategory.PIZZA,
                                    imageUrl = "",
                                    ingredients = "ingredients",
                                    pizzaToppings = emptyList()
                                ),
                                quantity = 2
                            ),
                        ),
                        orderStatus = OrderStatus.COMPLETED,
                        formattedOrderCreatedAtTime = UiText.DynamicString("September 20, 19:15"),
                        earliestPickUpTime = UiText.DynamicString("12:15"),
                        scheduledPickUpTime = UiText.DynamicString("13:00"),
                        comment = "Please remove tomatoes"
                    )
                )
            )
        )
    }
}