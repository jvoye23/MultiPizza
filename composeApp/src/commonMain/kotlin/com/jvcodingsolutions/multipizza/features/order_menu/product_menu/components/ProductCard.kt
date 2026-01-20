@file:OptIn(ExperimentalUuidApi::class)

package com.jvcodingsolutions.multipizza.features.order_menu.product_menu.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import com.jvcodingsolutions.multipizza.core.domain.model.ProductCategory
import com.jvcodingsolutions.multipizza.core.presentation.design_system.model.ProductUi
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
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.title3
import com.jvcodingsolutions.multipizza.core.presentation.design_system.util.toCurrencyString
import com.jvcodingsolutions.multipizza.features.order_menu.product_menu.ProductMenuAction
import com.jvcodingsolutions.multipizza.features.order_menu.product_menu.ProductMenuState
import multipizza.composeapp.generated.resources.Res
import multipizza.composeapp.generated.resources.add_to_cart
import multipizza.composeapp.generated.resources.error_couldnt_load_image
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import kotlin.uuid.ExperimentalUuidApi

@Composable
fun ProductCard(
    modifier: Modifier = Modifier,
    onAction: (ProductMenuAction) -> Unit,
    state: ProductMenuState,
    menuCardItem: MenuCardItem,

    ) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(124.dp)
            .clickable {
                onAction(ProductMenuAction.OnMenuItemCardClick(menuCardItem))
            },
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
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically

            ) {
                Box(
                    modifier = Modifier
                        .weight(0.3f)
                        .fillMaxHeight()
                        .background(
                            color = MaterialTheme.colorScheme.surfaceHighest,
                            shape = RoundedCornerShape(topStart = 12.dp, bottomStart = 12.dp)

                        ),
                    contentAlignment = Alignment.Center
                ) {
                    // Image
                    SubcomposeAsyncImage(
                        model = menuCardItem.productUi.imageUrl,
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(RoundedCornerShape(5.dp))
                            .padding(2.dp),
                        loading = {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(12.dp),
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
                                    text = stringResource(resource = Res.string.error_couldnt_load_image),
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                        },

                    )


                }

                Column(
                    modifier = Modifier
                        .weight(0.7f)
                        .padding(horizontal = 16.dp)
                        .padding(vertical = 12.dp)

                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            modifier = Modifier,
                            text = menuCardItem.productUi.name,
                            style = MaterialTheme.typography.body1Medium,
                            color = MaterialTheme.colorScheme.textPrimary
                        )
                        Spacer(modifier = Modifier.weight(1f))
                        if (menuCardItem.quantity != 0) {
                            Box(
                                modifier = Modifier
                                    .clickable { onAction(ProductMenuAction.OnTrashBinClick(menuCardItem)) }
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
                                    tint = MaterialTheme.colorScheme.primary,
                                    contentDescription = null,
                                    imageVector = Icon_Trash
                                )
                            }
                        }

                    }

                    if (menuCardItem.productUi.ingredients != null) {
                        Text(
                            modifier = Modifier
                                .fillMaxWidth(),
                            text = menuCardItem.productUi.ingredients,
                            style = MaterialTheme.typography.body3Regular,
                            color = MaterialTheme.colorScheme.textSecondary
                        )
                    }

                    Spacer(modifier = Modifier.weight(1f))

                    if (menuCardItem.quantity == 0) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically

                        ) {
                            Text(
                                modifier = Modifier,
                                text = menuCardItem.productUi.price.toCurrencyString()  ,
                                style = MaterialTheme.typography.title1SemiBold,
                                color = MaterialTheme.colorScheme.textPrimary
                            )
                            Spacer(modifier = Modifier.weight(1f))

                            if (menuCardItem.productUi.productCategory != ProductCategory.PIZZA) {
                                OutlinedButton(
                                    modifier = Modifier
                                        .height(40.dp),
                                    onClick = {onAction(ProductMenuAction.OnAddToCartClick(menuCardItem))},
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = MaterialTheme.colorScheme.surfaceHigher,
                                        contentColor = MaterialTheme.colorScheme.primary
                                    ),
                                    border = BorderStroke(
                                        width = 1.dp,
                                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.08f)
                                    )

                                ) {
                                    Text(
                                        text = stringResource(Res.string.add_to_cart),
                                        style = MaterialTheme.typography.title3,
                                        color = MaterialTheme.colorScheme.primary
                                    )

                                }
                            }

                        }
                    } else {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            MenuCardItemCounter(
                                onPlusClick = {onAction(ProductMenuAction.OnPlusClick(menuCardItem))},
                                onMinusClick = {onAction(ProductMenuAction.OnMinusClick(menuCardItem))},
                                state = state,
                                menuCardItem = menuCardItem
                            )
                            Spacer(modifier = Modifier.weight(1f))
                            Column(
                                modifier = Modifier,
                                horizontalAlignment = Alignment.End
                            ) {
                                Text(
                                    modifier = Modifier,
                                    text = (menuCardItem.productUi.price * menuCardItem.quantity).toCurrencyString(),
                                    style = MaterialTheme.typography.title1SemiBold,
                                    color = MaterialTheme.colorScheme.textPrimary
                                )
                                Text(
                                    modifier = Modifier,
                                    text = menuCardItem.quantity.toString() + " x " + menuCardItem.productUi.price.toCurrencyString(),
                                    style = MaterialTheme.typography.body4Regular,
                                    color = MaterialTheme.colorScheme.textSecondary
                                )
                            }
                        }
                    }
                }
            }
        }
    )
}

@Composable
private fun MenuCardItemCounter (
    modifier: Modifier = Modifier,
    onPlusClick: () -> Unit,
    onMinusClick: () -> Unit,
    state: ProductMenuState,
    menuCardItem: MenuCardItem
) {
    Row(
        modifier = Modifier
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

@Preview
@Composable
private fun PizzaCardPreview() {

    LazyPizzaTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ProductCard(
                modifier = Modifier,
                onAction = {},
                state = ProductMenuState(
                    selectedMenuCardItem = MenuCardItem(
                        productUi = ProductUi(
                            id = "123",
                            name = "Margherita",
                            ingredients = "Tomato sauce, mozzarella, fresh basil, olive oil",
                            price = 899,
                            productCategory = ProductCategory.DRINKS,
                            imageUrl = "",
                            pizzaToppings = emptyList()
                        ),
                        quantity = 1,
                    ),
                    selectedItemQuantity = 2
                ),
                menuCardItem =  MenuCardItem(
                    productUi = ProductUi(
                        id = "123",
                        name = "Margherita",
                        ingredients = "Tomato sauce, mozzarella, fresh basil, olive oil",
                        price = 899,
                        productCategory = ProductCategory.DRINKS,
                        imageUrl = "",
                        pizzaToppings = emptyList()
                    ),
                    quantity = 1,
                )
            )
        }
    }
}