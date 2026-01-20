package com.jvcodingsolutions.multipizza.features.order_menu.product_detail

import com.jvcodingsolutions.multipizza.core.presentation.design_system.util.UiText

interface ProductDetailEvent {
    data object ProductAddedToCart: ProductDetailEvent
    data class Error(val error: UiText): ProductDetailEvent
}