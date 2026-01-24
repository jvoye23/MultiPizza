package com.jvcodingsolutions.multipizza.features.order_cart.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.jvcodingsolutions.multipizza.core.domain.model.MenuCardItem
import com.jvcodingsolutions.multipizza.core.domain.model.OrderStatus
import com.jvcodingsolutions.multipizza.core.domain.model.PizzaTopping
import com.jvcodingsolutions.multipizza.core.domain.model.ProductCategory
import com.jvcodingsolutions.multipizza.core.presentation.design_system.model.OrderUi
import com.jvcodingsolutions.multipizza.core.presentation.design_system.model.ProductUi
import com.jvcodingsolutions.multipizza.core.presentation.design_system.model.ToppingUi
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.LazyPizzaTheme
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.body4Regular
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.success
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.surfaceHigher
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.textOnPrimary
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.textPrimary
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.textSecondary
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.title3
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.warning
import com.jvcodingsolutions.multipizza.core.presentation.design_system.util.UiText
import multipizza.composeapp.generated.resources.Res
import multipizza.composeapp.generated.resources.order_number
import multipizza.composeapp.generated.resources.total_amount
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import kotlin.uuid.ExperimentalUuidApi

@Composable
fun OrderHistoryCard(
    modifier: Modifier = Modifier,
    orderUi: OrderUi,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardColors(
            containerColor = MaterialTheme.colorScheme.surfaceHigher,
            contentColor = MaterialTheme.colorScheme.textPrimary,
            disabledContentColor = MaterialTheme.colorScheme.surfaceHigher,
            disabledContainerColor = MaterialTheme.colorScheme.textPrimary
        ),
        elevation = CardDefaults.cardElevation(1.dp),
        border = BorderStroke(width = 1.dp, color = MaterialTheme.colorScheme.surfaceHigher),
        content = {
            Row(
                modifier = modifier
                    .fillMaxWidth()
                    .height(IntrinsicSize.Min),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    modifier = Modifier
                        .padding(vertical = 12.dp)
                        .padding(start = 16.dp),
                    horizontalAlignment = Alignment.Start
                ) {
                    Text(
                        text = stringResource(Res.string.order_number) + " #" + orderUi.orderId,
                        style = MaterialTheme.typography.title3,
                        color = MaterialTheme.colorScheme.textPrimary
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        modifier = Modifier.padding(bottom = 16.dp),
                        text = orderUi.formattedOrderCreatedAtTime.asString(),
                        style = MaterialTheme.typography.body4Regular,
                        color = MaterialTheme.colorScheme.textSecondary
                    )
                    Spacer(modifier = Modifier.weight(1f))

                    orderUi.menuCardItems.forEach { menuCardItem ->
                        Row {
                            Text(
                                text = menuCardItem.quantity.toString() + " x ",
                                style = MaterialTheme.typography.body4Regular,
                                color = MaterialTheme.colorScheme.textPrimary
                            )
                            Column(

                            ) {
                                Text(
                                    text = menuCardItem.productUi.name,
                                    style = MaterialTheme.typography.body4Regular,
                                    color = MaterialTheme.colorScheme.textPrimary
                                )
                                menuCardItem.productUi.pizzaToppings?.filter { it.quantity != 0 }?.forEach { topping ->
                                    Text(
                                        text = "- " + topping.quantity.toString() + " x " + topping.toppingUi.name,
                                        style = MaterialTheme.typography.body4Regular,
                                        color = MaterialTheme.colorScheme.textPrimary
                                    )
                                }

                            }

                        }
                    }
                }

                Column(
                    modifier = Modifier
                        .padding(vertical = 12.dp)
                        .padding(end = 16.dp),
                    horizontalAlignment = Alignment.End
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(100.dp))
                            .background(
                                color = if(orderUi.orderStatus == OrderStatus.IN_PROGRESS)
                                    MaterialTheme.colorScheme.warning
                                else MaterialTheme.colorScheme.success
                            )

                    ) {
                        Text(
                            modifier = Modifier
                                .padding(vertical = 8.dp)
                                .padding(horizontal = 8.dp),
                            text = orderUi.orderStatus.label.asString(),
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.textOnPrimary,
                        )
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    Text(
                        text = stringResource(Res.string.total_amount),
                        style = MaterialTheme.typography.body4Regular,
                        color = MaterialTheme.colorScheme.textSecondary
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = orderUi.totalAmount,
                        style = MaterialTheme.typography.title3,
                        color = MaterialTheme.colorScheme.textPrimary
                    )
                }
            }
        }
    )
}

@OptIn(ExperimentalUuidApi::class)
@Preview
@Composable
private fun OrderHistoryCardPreview() {
    LazyPizzaTheme {
        OrderHistoryCard(
            orderUi = OrderUi(
                orderId = "12345",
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
                totalAmount = "$25.49",
                orderStatus = OrderStatus.IN_PROGRESS,
                formattedOrderCreatedAtTime = UiText.DynamicString("September 25, 12:15"),
                earliestPickUpTime = UiText.DynamicString("12:15"),
                scheduledPickUpTime = UiText.DynamicString("13:00"),
                comment = "Please remove tomatoes",
            )
        )
    }
}