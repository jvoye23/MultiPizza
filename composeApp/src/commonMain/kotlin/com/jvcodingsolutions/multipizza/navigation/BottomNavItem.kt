package com.jvcodingsolutions.multipizza.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation3.runtime.NavKey


data class BottomNavItem(
    val icon: ImageVector,
    val title: String,
    val badgeCount: Int? = null
)

val TOP_LEVEL_DESTINATIONS: Map<NavKey, BottomNavItem> = mapOf<NavKey, BottomNavItem>(
    Route.Order.Menu to BottomNavItem(
        icon = Icons.Filled.Menu,
        title = "Menu",
        badgeCount = null
    ),
    Route.Order.CartOverview to BottomNavItem(
        icon = Icons.Filled.ShoppingCart,
        title = "Cart",
        badgeCount = null
    ),
    Route.Order.History to BottomNavItem(
        icon = Icons.Filled.History,
        title = "History",
        badgeCount = null
    )
)
