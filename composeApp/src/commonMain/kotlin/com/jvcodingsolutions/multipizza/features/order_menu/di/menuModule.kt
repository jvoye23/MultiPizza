package com.jvcodingsolutions.multipizza.features.order_menu.di

import com.jvcodingsolutions.multipizza.features.order_menu.product_detail.ProductDetailViewModel
import com.jvcodingsolutions.multipizza.features.order_menu.product_menu.ProductMenuViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val menuModule = module {
    viewModelOf(::ProductMenuViewModel)

    viewModel { (productId: String) ->
        ProductDetailViewModel(
            productRepository = get(),
            cartRepository = get(),
            productId = productId
        )
    }
}