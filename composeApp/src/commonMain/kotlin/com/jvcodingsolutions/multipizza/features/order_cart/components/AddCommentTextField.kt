package com.jvcodingsolutions.multipizza.features.order_cart.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.LazyPizzaTheme
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.body1Regular
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.surfaceHigher
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.surfaceHighest
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.textPrimary
import com.jvcodingsolutions.multipizza.core.presentation.design_system.theme.textSecondary
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun AddCommentTextField(
    modifier: Modifier = Modifier,
    state: TextFieldState,
    containerColor: Color = MaterialTheme.colorScheme.surfaceHigher,
    hint: String,
    keyboardType: KeyboardType = KeyboardType.Text,
    imeAction: ImeAction = ImeAction.Next,
) {
    var isFocused by rememberSaveable {
        mutableStateOf(false)
    }

    TextField(
        state = state,
        modifier = modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 92.dp)
            .background(containerColor)
            .onFocusChanged {
                it.isFocused
            },
        textStyle = MaterialTheme.typography.body1Regular.copy(
            color = MaterialTheme.colorScheme.textSecondary
        ),
        placeholder = {
            Text(
                text = hint,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(
                    alpha = 0.7f
                ),
                modifier = Modifier.fillMaxWidth()
            )
        },

        keyboardOptions = KeyboardOptions(
            keyboardType = keyboardType,
            imeAction = imeAction
        ),
        shape = RoundedCornerShape(12.dp),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = MaterialTheme.colorScheme.surfaceHighest,
            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceHighest,
            focusedTextColor = MaterialTheme.colorScheme.textPrimary,
            unfocusedIndicatorColor = MaterialTheme.colorScheme.surfaceHighest,
            focusedIndicatorColor = MaterialTheme.colorScheme.surfaceHighest,

        )
    )
}

@Preview
@Composable fun AddCommentTextFieldPreview() {
    LazyPizzaTheme {
        AddCommentTextFieldPreview()
    }
}