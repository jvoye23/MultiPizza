package com.jvcodingsolutions.multipizza.core.presentation.design_system.buttons

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonColors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.LazyPizzaTheme
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.bg
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.body3Medium
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.lazyPizzaOutline
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.surfaceHigher
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.textPrimary
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.textSecondary
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun LazyPizzaRadioButton(
    modifier: Modifier = Modifier,
    text: String,
    onClick: () -> Unit,
    selected: Boolean,
    containerColor: Color,
    borderColor: Color,
    selectedTextColor: Color,
    unselectedTextColor: Color,
    radioButtonSelectedColor: Color,
    radioButtonUnselectedColor: Color
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = containerColor,
                shape = RoundedCornerShape(100.dp)
            )
            .border(
                width = 1.dp,
                color = borderColor,
                shape = RoundedCornerShape(100.dp)
            )
            .padding(horizontal = 10.dp),

        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    ) {
        RadioButton(
            modifier = Modifier,
            selected = selected,
            onClick = onClick,
            colors = RadioButtonColors(
                selectedColor = radioButtonSelectedColor,
                unselectedColor = radioButtonUnselectedColor,
                disabledSelectedColor = radioButtonUnselectedColor,
                disabledUnselectedColor = radioButtonUnselectedColor
            )
        )
        Text(
            modifier = Modifier,
            text = text,
            style = MaterialTheme.typography.body3Medium,
            color = if(selected) selectedTextColor else unselectedTextColor
        )
    }
}

@Preview
@Composable
private fun LazyPizzaRadioButtonPreview() {
    LazyPizzaTheme {

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(all = 16.dp)
                .background(MaterialTheme.colorScheme.bg),
            contentAlignment = Alignment.Center
        ) {
            LazyPizzaRadioButton(
                text = "Earliest available time",
                onClick = {},
                selected = true,
                containerColor = MaterialTheme.colorScheme.surfaceHigher,
                borderColor = MaterialTheme.colorScheme.lazyPizzaOutline,
                selectedTextColor = MaterialTheme.colorScheme.textPrimary,
                unselectedTextColor = MaterialTheme.colorScheme.textSecondary,
                radioButtonSelectedColor = MaterialTheme.colorScheme.primary,
                radioButtonUnselectedColor = MaterialTheme.colorScheme.textSecondary,
            )
        }
    }
}