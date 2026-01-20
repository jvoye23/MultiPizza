package com.jvcodingsolutions.multipizza.features.order_menu.product_menu

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.jvcodingsolutions.multipizza.core.domain.model.ProductCategory
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.Icon_PhoneFilled
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.Icon_Pizza
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.Icon_SearchRefraction
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.LazyPizzaTheme
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.bg
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.body1Medium
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.body1Regular
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.body3Bold
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.body3Medium
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.lazyPizzaOutline
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.surfaceHigher
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.textPrimary
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.textSecondary
import com.jvcodingsolutions.multipizza.features.order_menu.product_menu.components.LazyPizzaSearchBar
import com.jvcodingsolutions.multipizza.features.order_menu.product_menu.components.ProductCard
import multipizza.composeapp.generated.resources.Res
import multipizza.composeapp.generated.resources.order_history
import multipizza.composeapp.generated.resources.pizza_banner
import multipizza.composeapp.generated.resources.search_for_delicious_food
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ProductMenuScreenRoot(
    modifier: Modifier = Modifier,
    onMenuItemClick: (String) -> Unit,
    viewModel: ProductMenuViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    ProductMenuScreen(
        modifier = modifier,
        state = state,
        onAction = { action ->
            when(action) {
                is ProductMenuAction.OnMenuItemCardClick-> { onMenuItemClick(action.menuCardItem.productUi.id)}
                else -> Unit
            }
            viewModel.onAction(action)
        }
    )
}

@Composable
fun ProductMenuScreen(
    modifier: Modifier,
    onAction: (ProductMenuAction) -> Unit,
    state: ProductMenuState,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.bg),
        verticalArrangement = Arrangement.Top,
    ) {

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            // TopBar
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(64.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .padding(horizontal = 16.dp)
                            .align(Alignment.CenterStart),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            modifier = Modifier
                                .size(20.dp),
                            imageVector = Icon_Pizza,
                            contentDescription = null
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "LazyPizza",
                            style = MaterialTheme.typography.body3Bold,
                            color = MaterialTheme.colorScheme.textPrimary
                        )
                    }
                    Row(
                        modifier = Modifier
                            .padding(end = 16.dp)
                            .align(Alignment.CenterEnd),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            modifier = Modifier
                                .size(14.dp),
                            imageVector = Icon_PhoneFilled,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.textSecondary

                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "+1 (555) 321-7890",
                            style = MaterialTheme.typography.body1Regular,
                            color = MaterialTheme.colorScheme.textPrimary
                        )
                    }
                }
            }

            item {
                Image(
                    modifier = Modifier
                        .fillMaxWidth(),
                    painter = painterResource(Res.drawable.pizza_banner),
                    contentDescription = null,
                    contentScale = ContentScale.Crop

                )
            }
            item {
                Spacer(modifier = Modifier.height(16.dp))
            }
            item {
                /*Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = "Search Bar"
                )*/

                LazyPizzaSearchBar(
                    modifier = Modifier.
                    fillMaxWidth(),
                    state = state.searchInput,
                    leadingIcon = Icon_SearchRefraction,
                    hint = stringResource(Res.string.search_for_delicious_food),
                )
            }
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ProductCategory.entries.forEach { productCategory ->
                        FilterChip(
                            modifier = Modifier.wrapContentWidth(),
                            selected = state.categoryFilter == productCategory,
                            onClick = { onAction(ProductMenuAction.OnChangeProductCategoryFilter(categoryFilter = productCategory)) },
                            label = {
                                Text(
                                    modifier = Modifier,
                                    text = productCategory.label.asString(),
                                    style = MaterialTheme.typography.body3Medium,
                                    textAlign = TextAlign.Center,
                                    maxLines = 1
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                containerColor = MaterialTheme.colorScheme.bg,
                                selectedContainerColor = MaterialTheme.colorScheme.bg,
                                labelColor = MaterialTheme.colorScheme.textPrimary,
                                selectedLabelColor = MaterialTheme.colorScheme.primary
                            ),
                            border = FilterChipDefaults.filterChipBorder(
                                borderColor = MaterialTheme.colorScheme.lazyPizzaOutline,
                                enabled = true,
                                selected = state.categoryFilter == productCategory,
                                selectedBorderColor = MaterialTheme.colorScheme.primary,
                                disabledBorderColor = MaterialTheme.colorScheme.outline,
                                disabledSelectedBorderColor = MaterialTheme.colorScheme.outline,
                                borderWidth = 1.dp,
                                selectedBorderWidth = 1.dp
                            ),
                            shape = RoundedCornerShape(8.dp)
                        )
                    }

                }
            }
            // Products List

            // 1. Filter logic (Prepare the data)
            val itemsToShow = if (state.categoryFilter != null) {
                // If a specific filter is active, only show that category
                state.menuCardItems.filter { it.productUi.productCategory == state.categoryFilter }
            } else {
                // "Else" case: Show everything
                state.menuCardItems
            }

            // 2. Group the data by Category
            // This creates a Map<ProductCategory, List<MenuCardItem>>
            val groupedItems = itemsToShow.groupBy { it.productUi.productCategory }

            // 3. Iterate over the groups to render headers and items
            groupedItems.forEach { (category, itemsInThisCategory) ->

                // THE STICKY HEADER
                stickyHeader {
                    CategoryHeader(
                        text = category.name
                    )
                }

                // THE ITEMS FOR THIS CATEGORY
                items(
                    items = itemsInThisCategory,
                    key = { it.productUi.id } // performance optimization
                ) { item ->
                    ProductCard(
                        modifier = Modifier,
                        onAction = onAction,
                        state = state,
                        menuCardItem = item
                    )
                }
            }
        }
    }
}

@Composable
fun CategoryHeader(text: String) {
    Surface(
        color = MaterialTheme.colorScheme.bg,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview
@Composable
private fun ProductMenuScreenPreview() {
    LazyPizzaTheme {
        ProductMenuScreen(
            modifier = Modifier,
            state = ProductMenuState(
                categoryFilter = ProductCategory.PIZZA
            ),
            onAction = {}
        )
    }

}