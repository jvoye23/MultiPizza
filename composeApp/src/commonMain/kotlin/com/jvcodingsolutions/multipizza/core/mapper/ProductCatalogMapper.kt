package com.jvcodingsolutions.multipizza.core.mapper

import com.jvcodingsolutions.multipizza.core.data.local.networking.ProductCatalogDto
import com.jvcodingsolutions.multipizza.core.data.local.networking.ProductDto
import com.jvcodingsolutions.multipizza.core.data.local.networking.ToppingDto
import com.jvcodingsolutions.multipizza.core.domain.model.Product
import com.jvcodingsolutions.multipizza.core.domain.model.ProductCatalog
import com.jvcodingsolutions.multipizza.core.domain.model.Topping

fun ProductCatalogDto.toProductCatalog(): ProductCatalog {
    return ProductCatalog(
        products = products.mapValues { it.value.toProducts() },
        toppings = toppings.mapValues { it.value.toToppings() },
    )
}

fun ToppingDto.toToppings(): Topping {
    return Topping(
        id = id,
        name = name,
        price = price,
        imageUrl = imageUrl
    )
}

fun ProductDto.toProducts(): Product {
    return Product(
        id = id,
        name = name,
        price = price,
        productCategory = productCategory,
        imageUrl = imageUrl,
        ingredients = ingredients,
        toppings = toppings?.map { it.toToppings() }
    )
}