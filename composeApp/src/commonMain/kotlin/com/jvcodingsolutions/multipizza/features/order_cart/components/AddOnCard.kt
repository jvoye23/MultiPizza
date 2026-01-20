@file:OptIn(ExperimentalUuidApi::class)

package com.jvcodingsolutions.multipizza.features.order_cart.components

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.width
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.SubcomposeAsyncImage
import com.jvcodingsolutions.multipizza.core.domain.model.MenuCardItem
import com.jvcodingsolutions.multipizza.core.domain.model.ProductCategory
import com.jvcodingsolutions.multipizza.core.presentation.design_system.model.ProductUi
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.Icon_Plus
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.LazyPizzaTheme
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.body1Regular
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.lazyPizzaOutline
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.surfaceHigher
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.surfaceHighest
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.textPrimary
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.textSecondary
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.title1SemiBold
import com.jvcodingsolutions.multipizza.core.presentation.design_system.util.toCurrencyString
import multipizza.composeapp.generated.resources.Res
import multipizza.composeapp.generated.resources.error_couldnt_load_image
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import kotlin.uuid.ExperimentalUuidApi

@Composable
fun AddOnCard(
    modifier: Modifier = Modifier,
    onAddItemClick: () -> Unit,
    menuCardItem: MenuCardItem,

    ) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = CardColors(
            containerColor = Color.Transparent,
            contentColor = MaterialTheme.colorScheme.textPrimary,
            disabledContentColor = MaterialTheme.colorScheme.surfaceHigher,
            disabledContainerColor = MaterialTheme.colorScheme.textPrimary
        ),
        elevation = CardDefaults.cardElevation(1.dp),
        border = BorderStroke(width = 1.dp, color = MaterialTheme.colorScheme.lazyPizzaOutline),
        content = {
            Column(
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.surfaceHigher)
                ,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Column(
                    modifier = Modifier
                        .width(160.dp)
                        .height(120.dp)
                        .fillMaxSize()
                        .background(MaterialTheme.colorScheme.lazyPizzaOutline),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally

                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                color = MaterialTheme.colorScheme.lazyPizzaOutline,
                                shape = RoundedCornerShape(50.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        // Image
                        SubcomposeAsyncImage(
                            model = menuCardItem.productUi.imageUrl,
                            contentDescription = null,
                            contentScale = ContentScale.Fit,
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
                                        text = stringResource(Res.string.error_couldnt_load_image),
                                        color = MaterialTheme.colorScheme.error
                                    )
                                }
                            }
                        )

                    }
                }
                Column(
                    modifier = Modifier
                        .width(160.dp)
                        .height(100.dp)
                        .background(MaterialTheme.colorScheme.surfaceHigher)
                        .padding(all = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)

                ) {
                    Text(
                        modifier = Modifier
                            .fillMaxWidth(),
                        text = menuCardItem.productUi.name,
                        style = MaterialTheme.typography.body1Regular,
                        color = MaterialTheme.colorScheme.textSecondary
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            modifier = Modifier,
                            text = menuCardItem.productUi.price.toCurrencyString(),
                            style = MaterialTheme.typography.title1SemiBold,
                            color = MaterialTheme.colorScheme.textPrimary
                        )
                        Box(
                            modifier = Modifier
                                .clickable { onAddItemClick() }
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
                                tint = MaterialTheme.colorScheme.primary,
                                contentDescription = null,
                                imageVector = Icon_Plus
                            )
                        }
                    }
                }
            }
        }
    )
}

@Preview
@Composable
private fun AddOnCardPreview() {
    LazyPizzaTheme {
        AddOnCard(
            modifier = Modifier,
            onAddItemClick = {},
            menuCardItem = MenuCardItem(
                productUi = ProductUi(
                    id = "123",
                    name = "Chocolate Ice Cream",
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