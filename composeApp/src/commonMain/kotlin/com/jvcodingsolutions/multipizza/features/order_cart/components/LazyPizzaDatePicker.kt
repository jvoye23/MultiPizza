package com.jvcodingsolutions.multipizza.features.order_cart.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CalendarLocale
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DatePickerState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LocalTonalElevationEnabled
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.jvcodingsolutions.multipizza.core.presentation.design_system.buttons.GradientButton
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.LazyPizzaTheme
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.label2Medium
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.label2SemiBold
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.lazyPizzaOutline
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.surfaceHigher
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.surfaceHighest
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.textPrimary
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.textSecondary
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.title1SemiBold
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.title3
import com.jvcodingsolutions.multipizza.core.presentation.design_system.util.toMonthDay
import multipizza.composeapp.generated.resources.Res
import multipizza.composeapp.generated.resources.cancel
import multipizza.composeapp.generated.resources.ok
import multipizza.composeapp.generated.resources.select_date
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview


@Composable
fun LazyPizzaDatePicker(
    onConfirm: (Long) -> Unit,
    onDismiss: () -> Unit,
    datePickerState: DatePickerState,
    datePickerTitle: String = stringResource(Res.string.select_date)
) {

    CompositionLocalProvider(LocalTonalElevationEnabled provides false){
        DatePickerDialog(
            onDismissRequest = { onDismiss() },
            confirmButton = {
                GradientButton(
                    modifier = Modifier
                        .padding(start = 8.dp, end = 16.dp)
                        .padding(vertical = 12.dp),
                    onClick = {
                        onConfirm(datePickerState.selectedDateMillis!!)
                    },
                    buttonText = stringResource(Res.string.ok),
                    colors = listOf(
                        Color(0xffF9966F),
                        Color(0xffF36B50),
                    ),
                    shadowColor = MaterialTheme.colorScheme.primary.copy(.25f)
                )
            },
            dismissButton = {
                TextButton(
                    modifier = Modifier
                        .padding(vertical = 12.dp),
                    onClick = { onDismiss() }
                ) {
                    Text(
                        text = stringResource(Res.string.cancel),
                        color = MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.title3
                    )
                }
            },
            colors = DatePickerDefaults.colors(
                containerColor = MaterialTheme.colorScheme.surface,
                titleContentColor = MaterialTheme.colorScheme.textSecondary,
                navigationContentColor = MaterialTheme.colorScheme.textSecondary,
            ),
            shape = RoundedCornerShape(12.dp),

        ) {
            Column {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = datePickerTitle,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = datePickerState.selectedDateMillis?.toMonthDay() ?: "Selected Date",
                    style = MaterialTheme.typography.title1SemiBold,
                    color = MaterialTheme.colorScheme.textPrimary,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider(thickness = 1.dp, color = MaterialTheme.colorScheme.lazyPizzaOutline)
                DatePicker(
                    state = datePickerState,
                    modifier = Modifier.fillMaxWidth(),
                    showModeToggle = false,
                    colors = DatePickerDefaults.colors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    title = null,
                    headline = null,
                )
                HorizontalDivider(thickness = 1.dp, color = MaterialTheme.colorScheme.lazyPizzaOutline)
            }
        }
    }
}

@Preview
@Composable
private fun LazyPizzaDatePickerPreview() {
    LazyPizzaTheme {

    }
}

