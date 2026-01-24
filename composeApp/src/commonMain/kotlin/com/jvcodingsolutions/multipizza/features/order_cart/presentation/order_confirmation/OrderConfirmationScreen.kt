package com.jvcodingsolutions.multipizza.features.order_cart.presentation.order_confirmation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.Icon_ArrowLeft
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.LazyPizzaTheme
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.bg
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.body1Medium
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.body3Regular
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.label2Medium
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.label2SemiBold
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.lazyPizzaOutline
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.textPrimary
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.textSecondary
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.title1Medium
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.title3
import com.jvcodingsolutions.multipizza.features.order_cart.OrderCartAction
import com.jvcodingsolutions.multipizza.features.order_cart.OrderCartSharedViewModel
import com.jvcodingsolutions.multipizza.features.order_cart.OrderCartState
import multipizza.composeapp.generated.resources.Res
import multipizza.composeapp.generated.resources.back_to_menu
import multipizza.composeapp.generated.resources.order_checkout
import multipizza.composeapp.generated.resources.order_number
import multipizza.composeapp.generated.resources.pickup_time
import multipizza.composeapp.generated.resources.thank_you_for_your_order
import multipizza.composeapp.generated.resources.your_order_has_been_placed
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun OrderConfirmationScreenRoot(
    onNavigateBackToMenu: () -> Unit,
    viewModel: OrderCartSharedViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    OrderConfirmationScreen(
        state = state,
        onAction = { action ->
            when(action) {
                is OrderCartAction.OnNavigateBackToMenu -> onNavigateBackToMenu()
                else -> Unit
            }
            viewModel.onAction(action)
        }
    )
}

@Composable
fun OrderConfirmationScreen(
    modifier: Modifier = Modifier,
    onAction: (OrderCartAction) -> Unit,
    state: OrderCartState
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
            IconButton(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .padding(horizontal = 16.dp)
                    .background(
                        shape = RoundedCornerShape(50.dp),
                        color = MaterialTheme.colorScheme.textSecondary.copy(alpha = 0.08f)
                    )
                    .size(32.dp),

                onClick = { onAction(OrderCartAction.OnNavigateBackToMenu) }
            ) {
                Icon(
                    modifier = Modifier
                        .size(16.dp),
                    imageVector = Icon_ArrowLeft,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.textSecondary
                )
            }
            Text(
                modifier = Modifier,
                text = stringResource(Res.string.order_checkout),
                style = MaterialTheme.typography.body1Medium,
                color = MaterialTheme.colorScheme.textPrimary
            )
        }
        Spacer(modifier = Modifier.height(120.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                modifier = Modifier,
                text = stringResource(Res.string.your_order_has_been_placed),
                style = MaterialTheme.typography.title1Medium,
                color = MaterialTheme.colorScheme.textPrimary
            )
            Text(
                modifier = Modifier,
                text = stringResource(Res.string.thank_you_for_your_order),
                style = MaterialTheme.typography.body3Regular,
                color = MaterialTheme.colorScheme.textSecondary,
                textAlign = TextAlign.Center
            )

        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .padding(vertical = 20.dp)
                .clip(RoundedCornerShape(12.dp))
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.lazyPizzaOutline,
                    shape = RoundedCornerShape(12.dp)
                ),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .padding(top = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    modifier = Modifier,
                    text = stringResource(Res.string.order_number),
                    style = MaterialTheme.typography.label2Medium,
                    color = MaterialTheme.colorScheme.textSecondary
                )
                Text(
                    modifier = Modifier,
                    text = state.newOrder?.orderId ?: "8003Z",
                    style = MaterialTheme.typography.label2SemiBold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .padding(bottom = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    modifier = Modifier,
                    text = stringResource(Res.string.pickup_time),
                    style = MaterialTheme.typography.label2Medium,
                    color = MaterialTheme.colorScheme.textSecondary
                )
                Text(
                    modifier = Modifier,
                    text = state.orderUi?.scheduledPickUpTime?.asString() ?: "19:15",
                    style = MaterialTheme.typography.label2SemiBold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.Center,
        ) {
            TextButton (
                modifier = Modifier
                    .padding(horizontal = 16.dp),
                onClick = {onAction(OrderCartAction.OnNavigateBackToMenu)},
            ) {
                Text(
                    text = stringResource(Res.string.back_to_menu),
                    style = MaterialTheme.typography.title3,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }

}

@Preview
@Composable
private fun OrderConfirmationScreenPreview() {
    LazyPizzaTheme {
        OrderConfirmationScreen(
            state = OrderCartState(),
            onAction = {}
        )
    }

}