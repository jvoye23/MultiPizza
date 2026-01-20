@file:OptIn(ExperimentalUuidApi::class)

package com.jvcodingsolutions.multipizza.features.order_cart.presentation.cart_overview

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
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
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.Icon_ArrowLeft
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.LazyPizzaTheme
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.bg
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.body1Medium
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.body3Regular
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.textPrimary
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.textSecondary
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.title1Medium
import com.jvcodingsolutions.multipizza.core.presentation.design_system.util.UiText
import com.jvcodingsolutions.multipizza.core.presentation.design_system.util.toCurrencyString
import com.jvcodingsolutions.multipizza.features.order_cart.OrderCartAction
import com.jvcodingsolutions.multipizza.features.order_cart.OrderCartSharedViewModel
import com.jvcodingsolutions.multipizza.features.order_cart.OrderCartState
import com.jvcodingsolutions.multipizza.features.order_cart.components.OrderProductCard
import multipizza.composeapp.generated.resources.Res
import multipizza.composeapp.generated.resources.back_to_menu
import multipizza.composeapp.generated.resources.head_back_to_the_menu
import multipizza.composeapp.generated.resources.order_checkout
import multipizza.composeapp.generated.resources.thank_you_for_your_order
import multipizza.composeapp.generated.resources.your_cart_is_empty
import multipizza.composeapp.generated.resources.your_order_has_been_placed
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel
import kotlin.uuid.ExperimentalUuidApi



@Composable
fun CartOverviewScreenRoot(
    onNavigateToCheckoutScreen: () -> Unit,
    onNavigateBackToMenu: () -> Unit,
    viewModel: OrderCartSharedViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    CartOverviewScreen(
        modifier = Modifier,
        state = state,
        onAction = { action ->
            when(action) {
                is OrderCartAction.OnProceedToCheckoutButtonClick-> onNavigateToCheckoutScreen()
                is OrderCartAction.OnNavigateBackToMenu -> onNavigateBackToMenu()
                else -> Unit
            }
            viewModel.onAction(action)
        }
    )

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartOverviewScreen(
    modifier: Modifier,
    state: OrderCartState,
    onAction: (OrderCartAction) -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
            .background(MaterialTheme.colorScheme.bg),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                modifier = Modifier,
                text = stringResource(Res.string.order_checkout),
                style = MaterialTheme.typography.body1Medium,
                color = MaterialTheme.colorScheme.textPrimary
            )
        }

        if(state.orderCart?.items == null || state.orderCart.items.isEmpty()) {
            Spacer(modifier = Modifier.height(120.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    modifier = Modifier,
                    text = stringResource(Res.string.your_cart_is_empty),
                    style = MaterialTheme.typography.title1Medium,
                    color = MaterialTheme.colorScheme.textPrimary
                )
                Text(
                    modifier = Modifier,
                    text = stringResource(Res.string.head_back_to_the_menu),
                    style = MaterialTheme.typography.body3Regular,
                    color = MaterialTheme.colorScheme.textSecondary,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(20.dp))
                GradientButton(
                    onClick = { onAction(OrderCartAction.OnNavigateBackToMenu) },
                    modifier = Modifier
                        .padding(start = 16.dp, top = 0.dp, end = 16.dp, bottom = 32.dp),
                    buttonText = stringResource(Res.string.back_to_menu),
                    colors = listOf(Color(0xFFF36B50), Color(0xFFF9966F)),
                    shadowColor = Color(0xFFF36B50),
                    enabled = true
                )
            }
        } else {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.bg)
            ) {

                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp)
                        .padding(bottom = 100.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(
                        items = state.orderCart?.items ?: emptyList(),
                        key = { state.orderCart?.items?.indexOf(it) ?: 1 }
                    ) { item ->
                        OrderProductCard(
                            modifier = Modifier,
                            onAction = onAction,
                            state = state,
                            menuCardItem = item
                        )
                    }
                }

                GradientButton(
                    onClick = {onAction(OrderCartAction.OnProceedToCheckoutButtonClick)},
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.BottomCenter)
                        .padding(start = 16.dp, top = 0.dp, end = 16.dp, bottom = 32.dp),
                    buttonText = "Proceed to Checkout ${state.orderCart?.totalPrice?.toCurrencyString()}",
                    colors = listOf(Color(0xFFF36B50), Color(0xFFF9966F)),
                    shadowColor = Color(0xFFF36B50),
                    enabled = true
                )
            }
        }


    }



}

@Preview
@Composable
private fun CartOverviewScreenPreview() {
    LazyPizzaTheme {
        CartOverviewScreen(
            modifier = Modifier,
            state = OrderCartState(
                orderUi = OrderUi(
                    orderId = "123",
                    menuCardItems = listOf(
                        MenuCardItem(
                            productUi = ProductUi(
                                id = "123",
                                name = "Margherita",
                                ingredients = "Tomato sauce, mozzarella, fresh basil, olive oil",
                                price = 1099,
                                productCategory = ProductCategory.DRINKS,
                                imageUrl = "",
                                pizzaToppings = listOf<PizzaTopping>(
                                    PizzaTopping(
                                        toppingUi = ToppingUi(
                                            id = "1",
                                            name = "Extra Cheese",
                                            price = 100,
                                            imageUrl = "",
                                        ),
                                        isSelected = true,
                                        quantity = 1
                                    ),
                                    PizzaTopping(
                                        toppingUi = ToppingUi(
                                            id = "2",
                                            name = "Pepperoni",
                                            price = 100,
                                            imageUrl = "",
                                        ),
                                        isSelected = true,
                                        quantity = 1
                                    )
                                ),
                            ),
                            quantity = 4,
                        )
                    ),
                    totalAmount = "$25.45",
                    orderStatus = OrderStatus.IN_PROGRESS,
                    formattedOrderCreatedAtTime = UiText.DynamicString("123"),
                    earliestPickUpTime = UiText.DynamicString("123"),
                    scheduledPickUpTime = UiText.DynamicString("123"),
                    comment = ""
                )
            ),
            onAction = {}
        )
    }
}