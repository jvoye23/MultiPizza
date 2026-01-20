package com.jvcodingsolutions.multipizza.core.domain.model

import com.jvcodingsolutions.multipizza.core.presentation.design_system.util.UiText
import multipizza.composeapp.generated.resources.Res
import multipizza.composeapp.generated.resources.drinks
import multipizza.composeapp.generated.resources.ice_cream
import multipizza.composeapp.generated.resources.pizza
import multipizza.composeapp.generated.resources.sauces

enum class ProductCategory(val label: UiText) {
    PIZZA(label = UiText.Resource(Res.string.pizza)),
    DRINKS(label = UiText.Resource(Res.string.drinks)),
    SAUCES(label = UiText.Resource(Res.string.sauces)),
    ICE_CREAM(label = UiText.Resource(Res.string.ice_cream))
}