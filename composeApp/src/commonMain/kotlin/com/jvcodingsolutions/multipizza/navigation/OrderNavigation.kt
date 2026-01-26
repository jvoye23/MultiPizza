package com.jvcodingsolutions.multipizza.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.jvcodingsolutions.multipizza.features.order_cart.OrderCartSharedViewModel
import com.jvcodingsolutions.multipizza.features.order_cart.presentation.cart_checkout.CartCheckoutScreenRoot
import com.jvcodingsolutions.multipizza.features.order_cart.presentation.cart_overview.CartOverviewScreenRoot
import com.jvcodingsolutions.multipizza.features.order_cart.presentation.order_confirmation.OrderConfirmationScreenRoot
import com.jvcodingsolutions.multipizza.features.order_history.OrderHistoryScreenRoot
import com.jvcodingsolutions.multipizza.features.order_menu.product_detail.ProductDetailScreenRoot
import com.jvcodingsolutions.multipizza.features.order_menu.product_menu.ProductMenuScreenRoot
import com.jvcodingsolutions.multipizza.navigation.Route.Order.Menu
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun OrderNavigation(
    modifier: Modifier = Modifier,
    viewModel: OrderCartSharedViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    val orderNavigationState = rememberNavigationState(
        startRoute = Menu,
        topLevelRoutes = TOP_LEVEL_DESTINATIONS.keys
    )
    val navigator = remember {
        Navigator(orderNavigationState)
    }

    // 1. Get the back stack for the currently selected tab
    val currentStack = orderNavigationState.backStacks[orderNavigationState.topLevelRoute]

    // 2. Get the actual visible route (the top of that stack)
    val currentVisibleRoute = currentStack?.lastOrNull()

    // 3. Check if that visible route is one of your main tabs
    val showBottomBar = currentVisibleRoute in TOP_LEVEL_DESTINATIONS.keys


    Scaffold(
        modifier = modifier,
        bottomBar = { if (showBottomBar)
         {
            LazyPizzaBottomAppBar(
                selectedKey = orderNavigationState.topLevelRoute,
                onSelectKey = {
                    navigator.navigate(route = it)
                },
                state = state
            )
        }
        }
    ) { innerPadding ->
        NavDisplay(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            onBack = navigator::goBack,
            entries = orderNavigationState.toEntries(
                entryProvider {
                    entry<Menu> {
                        ProductMenuScreenRoot(
                            onMenuItemClick = { productId ->
                                navigator.navigate(Route.Order.PizzaDetail(productId = productId))
                            }
                        )
                    }
                    entry<Route.Order.PizzaDetail> { key ->
                        ProductDetailScreenRoot(
                            onNavigateBackClick = navigator::goBack,
                            viewModel = koinViewModel(
                                parameters = { parametersOf(key.productId) }
                            )
                        )
                    }
                    entry<Route.Order.CartOverview> {
                        CartOverviewScreenRoot(
                            onNavigateToCheckoutScreen = {
                                navigator.navigate(Route.Order.CartCheckout)
                            },
                            onNavigateBackToMenu = navigator::goBack,
                            viewModel = koinViewModel()
                        )
                    }
                    entry<Route.Order.CartCheckout> {
                        CartCheckoutScreenRoot(
                            onNavigateBackClick = navigator::goBack,
                            onNavigateToOrderConfirmation = { orderId, pickupTime ->
                                navigator.navigate(
                                    Route.Order.OrderConfirmation(orderId, pickupTime)
                                )
                            },
                            viewModel = koinViewModel()
                        )
                    }
                    entry<Route.Order.OrderConfirmation> { key ->
                        OrderConfirmationScreenRoot(
                            onNavigateBackToMenu = {
                                navigator.navigate(Menu)
                            },
                            viewModel = koinViewModel(
                                parameters = { parametersOf(key.orderId, key.pickupTime) }
                            )
                        )
                    }
                    entry<Route.Order.History> {
                        OrderHistoryScreenRoot(
                            viewModel = koinViewModel(),
                            onGoToMenuClick = {
                                navigator.navigate(Menu)
                            }
                        )
                    }
                }
            )
        )
    }
}