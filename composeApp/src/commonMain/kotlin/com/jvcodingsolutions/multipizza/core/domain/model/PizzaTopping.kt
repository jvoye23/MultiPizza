package com.jvcodingsolutions.multipizza.core.domain.model

import com.jvcodingsolutions.multipizza.core.presentation.design_system.model.ToppingUi
import kotlinx.serialization.Serializable

@Serializable
data class PizzaTopping(
    val toppingUi: ToppingUi,
    val isSelected: Boolean = false,
    val quantity: Int = 0
)
