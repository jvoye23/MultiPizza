package com.jvcodingsolutions.multipizza.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavKey
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.surfaceHigher
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.textPrimary
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.textSecondary
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.title4
import com.jvcodingsolutions.multipizza.features.order_cart.OrderCartState

@Composable
fun LazyPizzaBottomAppBar(
    selectedKey: NavKey,
    onSelectKey: (NavKey) -> Unit,
    modifier: Modifier = Modifier,
    state: OrderCartState
) {
    NavigationBar (
        modifier = modifier
            .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp)),
        containerColor = MaterialTheme.colorScheme.surfaceHigher,
    ) {
        TOP_LEVEL_DESTINATIONS.forEach { (topLevelDestination, data) ->
            NavigationBarItem(
                selected = topLevelDestination == selectedKey,
                onClick = { onSelectKey(topLevelDestination as NavKey) },
                icon = {
                    BadgedBox(
                        badge = {
                            if(state.orderCart?.items?.isNotEmpty() == true && topLevelDestination == Route.Order.CartOverview) {
                                Badge(
                                    modifier = Modifier
                                        .padding(all = 10.dp),
                                    containerColor = MaterialTheme.colorScheme.primary,
                                    contentColor = MaterialTheme.colorScheme.surfaceHigher
                                ) {
                                    Text(text = state.orderCart.items.size.toString())
                                }
                            }
                        }
                    ) {
                        Icon(
                            imageVector = data.icon,
                            contentDescription = data.title
                        )
                    }
                },
                label = {
                    Text(
                        text = data.title,
                        style = MaterialTheme.typography.title4,

                        )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    selectedTextColor = MaterialTheme.colorScheme.textPrimary,
                    unselectedIconColor = MaterialTheme.colorScheme.textSecondary,
                    unselectedTextColor = MaterialTheme.colorScheme.textSecondary,
                    indicatorColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.08f)
                )
            )
        }
    }
}