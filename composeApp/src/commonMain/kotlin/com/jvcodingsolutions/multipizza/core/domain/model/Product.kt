package com.jvcodingsolutions.multipizza.core.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Product(
    val id: String,
    val name: String,
    val price: Int,
    val productCategory: ProductCategory,
    val imageUrl: String,
    val ingredients: String?,
    val toppings: List<Topping>?,
)

@Serializable
data class Topping(
    val id: String,
    val name: String,
    val price: Int,
    val imageUrl: String
)

@Serializable
data class ProductCatalog(
    val products: Map<String, Product>,
    val toppings: Map<String, Topping>
)