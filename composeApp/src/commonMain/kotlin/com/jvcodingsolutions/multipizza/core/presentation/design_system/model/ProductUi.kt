package com.jvcodingsolutions.multipizza.core.presentation.design_system.model

import com.jvcodingsolutions.multipizza.core.domain.model.PizzaTopping
import com.jvcodingsolutions.multipizza.core.domain.model.ProductCategory
import kotlinx.serialization.Serializable

@Serializable
data class ProductUi(
    val id: String,
    val name: String,
    val ingredients: String?,
    val price: Int,
    val productCategory: ProductCategory,
    val imageUrl: String,
    val pizzaToppings: List<PizzaTopping>?
)

@Serializable
data class ToppingUi(
    val id: String,
    val name: String,
    val price: Int,
    val imageUrl: String
)