@file:OptIn(ExperimentalUuidApi::class)

package com.jvcodingsolutions.multipizza.features.order_cart.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil3.compose.SubcomposeAsyncImage
import com.jvcodingsolutions.multipizza.core.domain.model.MenuCardItem
import com.jvcodingsolutions.multipizza.core.domain.model.PizzaTopping
import com.jvcodingsolutions.multipizza.core.domain.model.ProductCategory
import com.jvcodingsolutions.multipizza.core.presentation.design_system.model.ProductUi
import com.jvcodingsolutions.multipizza.core.presentation.design_system.model.ToppingUi
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.Icon_Minus
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.Icon_Plus
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.Icon_Trash
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.LazyPizzaTheme
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.body1Medium
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.body3Regular
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.body4Regular
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.lazyPizzaOutline
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.surfaceHigher
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.surfaceHighest
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.textPrimary
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.textSecondary
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.title1SemiBold
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.title2
import com.jvcodingsolutions.multipizza.core.presentation.design_system.util.toCurrencyString
import com.jvcodingsolutions.multipizza.features.order_cart.OrderCartAction
import com.jvcodingsolutions.multipizza.features.order_cart.OrderCartState
import multipizza.composeapp.generated.resources.Res
import multipizza.composeapp.generated.resources.error_couldnt_load_image
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import kotlin.uuid.ExperimentalUuidApi

@Composable
fun OrderProductCard(
    modifier: Modifier = Modifier,
    onAction: (OrderCartAction) -> Unit,
    state: OrderCartState,
    menuCardItem: MenuCardItem,
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .wrapContentHeight(), // Height is now determined by content, but safe due to Column
        shape = RoundedCornerShape(12.dp),
        colors = CardColors(
            containerColor = MaterialTheme.colorScheme.surfaceHigher,
            contentColor = MaterialTheme.colorScheme.textPrimary,
            disabledContentColor = MaterialTheme.colorScheme.surfaceHigher,
            disabledContainerColor = MaterialTheme.colorScheme.textPrimary
        ),
        elevation = CardDefaults.cardElevation(1.dp),
        border = BorderStroke(width = 1.dp, color = MaterialTheme.colorScheme.surfaceHigher),
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .height(IntrinsicSize.Min)
                .background(MaterialTheme.colorScheme.surfaceHighest),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // --- LEFT SIDE: IMAGE ---
            Box(
                modifier = Modifier
                    .weight(0.3f)

                    .aspectRatio(1f)
                    .fillMaxHeight()
                    .background(
                        color = MaterialTheme.colorScheme.surfaceHighest,
                        shape = RoundedCornerShape(topStart = 12.dp, bottomStart = 12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                SubcomposeAsyncImage(
                    model = menuCardItem.productUi.imageUrl,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(2.dp)
                        .clip(RoundedCornerShape(10.dp)), // Slightly increased radius for better look
                    loading = {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(20.dp),
                                strokeWidth = 2.dp,
                                color = MaterialTheme.colorScheme.outline
                            )
                        }
                    },
                    error = {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(MaterialTheme.colorScheme.errorContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = stringResource(Res.string.error_couldnt_load_image),
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                )
            }

            // --- RIGHT SIDE: CONTENT ---
            // 2. Fix: Changed Box to Column to prevent text from overlapping the price
            Column(
                modifier = Modifier
                    .weight(0.7f)
                    .background(MaterialTheme.colorScheme.surfaceHigher)
                    .padding(horizontal = 12.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.SpaceBetween // Pushes top and bottom sections apart
            ) {
                // -- Top Section: Title, Trash, Toppings --
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top // Align top in case name is long
                    ) {
                        Text(
                            modifier = Modifier.weight(1f), // Allow text to take available space
                            text = menuCardItem.productUi.name,
                            style = MaterialTheme.typography.body1Medium,
                            color = MaterialTheme.colorScheme.textPrimary,
                            maxLines = 2
                        )

                        if (menuCardItem.quantity != 0) {
                            Spacer(modifier = Modifier.width(8.dp))
                            // Trash Button
                            Box(
                                modifier = Modifier
                                    .size(28.dp) // Increased slightly for touch target
                                    // 3. Fix: Clip BEFORE clickable
                                    .clip(RoundedCornerShape(8.dp))
                                    .clickable {
                                        onAction(OrderCartAction.OnTrashBinClick(menuCardItem.id))
                                    }
                                    .background(MaterialTheme.colorScheme.surfaceHigher)
                                    .border(
                                        width = 1.dp,
                                        color = MaterialTheme.colorScheme.lazyPizzaOutline.copy(alpha = 0.5f),
                                        shape = RoundedCornerShape(8.dp)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    modifier = Modifier.size(16.dp),
                                    imageVector = Icon_Trash,
                                    tint = MaterialTheme.colorScheme.primary,
                                    contentDescription = "Remove Item"
                                )
                            }
                        }
                    }

                    // Toppings List
                    menuCardItem.productUi.pizzaToppings?.filter { it.quantity != 0 }?.forEach { topping ->
                        Row(modifier = Modifier.fillMaxWidth().padding(top = 2.dp)) {
                            Text(
                                text = "${topping.quantity} x ",
                                style = MaterialTheme.typography.body3Regular,
                                color = MaterialTheme.colorScheme.textSecondary
                            )
                            Text(
                                text = topping.toppingUi.name,
                                style = MaterialTheme.typography.body3Regular,
                                color = MaterialTheme.colorScheme.textSecondary,
                                maxLines = 1
                            )
                        }
                    }
                }

                // spacer to ensure gap if content is short
                Spacer(modifier = Modifier.weight(1f))

                // -- Bottom Section: Counter & Price --
                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    MenuCardItemCounter(
                        modifier = Modifier,
                        onPlusClick = { onAction(OrderCartAction.OnPlusClick(menuCardItem.id)) },
                        onMinusClick = { onAction(OrderCartAction.OnMinusClick(menuCardItem.id)) },
                        menuCardItem = menuCardItem
                    )

                    Spacer(modifier = Modifier.weight(1f))

                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = menuCardItem.totalOrderPrice?.toCurrencyString() ?: "-",
                            style = MaterialTheme.typography.title1SemiBold,
                            color = MaterialTheme.colorScheme.textPrimary
                        )

                        Text(
                            text = menuCardItem.quantity.toString() + " x " + menuCardItem.priceIncludingToppings?.toCurrencyString(),
                            style = MaterialTheme.typography.body4Regular,
                            color = MaterialTheme.colorScheme.textSecondary
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun MenuCardItemCounter (
    modifier: Modifier = Modifier,
    onPlusClick: () -> Unit,
    onMinusClick: () -> Unit,
    menuCardItem: MenuCardItem
) {
    Row(
        modifier = modifier
            .width(96.dp)
    ) {
        Box(
            modifier = Modifier
                .clickable { onMinusClick() }
                .size(24.dp)
                .background(
                    color = MaterialTheme.colorScheme.surfaceHigher,
                    shape = RoundedCornerShape(8.dp) // Apply shape here
                )
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.lazyPizzaOutline.copy(alpha = 0.5f),
                    shape = RoundedCornerShape(8.dp) // <-- Add the shape here
                )
                .clip(RoundedCornerShape(8.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                modifier = Modifier
                    .size(14.dp),
                tint = MaterialTheme.colorScheme.textSecondary,
                contentDescription = null,
                imageVector = Icon_Minus
            )
        }
        Text(
            modifier = Modifier
                .weight(1f)
            ,
            textAlign = TextAlign.Center,
            text = menuCardItem.quantity.toString(),
            style = MaterialTheme.typography.title2,
            color = MaterialTheme.colorScheme.textPrimary

        )
        Box(
            modifier = Modifier
                .clickable { onPlusClick() }
                .size(24.dp)
                .background(
                    color = MaterialTheme.colorScheme.surfaceHigher,
                    shape = RoundedCornerShape(8.dp) // Apply shape here
                )
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.lazyPizzaOutline.copy(alpha = 0.5f),
                    shape = RoundedCornerShape(8.dp) // <-- Add the shape here
                )
                .clip(RoundedCornerShape(8.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                modifier = Modifier
                    .size(14.dp),
                tint = MaterialTheme.colorScheme.textSecondary,
                contentDescription = null,
                imageVector = Icon_Plus
            )
        }
    }
}

@OptIn(ExperimentalUuidApi::class)
@Preview
@Composable
private fun OrderProductCardPreview() {
    LazyPizzaTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OrderProductCard(
                modifier = Modifier,
                onAction = {},
                state = OrderCartState(),
                menuCardItem =  MenuCardItem(
                    productUi = ProductUi(
                        id = "123",
                        name = "Margherita",
                        ingredients = "Tomato sauce, mozzarella, fresh basil, olive oil",
                        price = 899,
                        productCategory = ProductCategory.DRINKS,
                        imageUrl = "",
                        pizzaToppings = listOf<PizzaTopping>(
                            PizzaTopping(
                                toppingUi = ToppingUi(
                                    id = "1",
                                    name = "Pepperoni",
                                    price = 100,
                                    imageUrl = ""
                                ),
                                isSelected = false,
                                quantity = 1
                            )
                        )
                    ),
                    quantity = 1,
                )
            )
        }
    }
}