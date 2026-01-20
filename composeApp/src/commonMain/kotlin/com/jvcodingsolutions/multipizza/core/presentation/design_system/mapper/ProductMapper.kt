package com.jvcodingsolutions.multipizza.core.presentation.design_system.mapper

import com.jvcodingsolutions.multipizza.core.domain.model.PizzaTopping
import com.jvcodingsolutions.multipizza.core.domain.model.Product
import com.jvcodingsolutions.multipizza.core.domain.model.Topping
import com.jvcodingsolutions.multipizza.core.presentation.design_system.model.ProductUi
import com.jvcodingsolutions.multipizza.core.presentation.design_system.model.ToppingUi

fun Topping.toToppingUi(): ToppingUi {
    return ToppingUi(
        id = id,
        name = name,
        price = price,
        imageUrl = imageUrl
    )
}

fun Product.toProductUi(): ProductUi {
    return ProductUi(
        id = id,
        name = name,
        ingredients = ingredients,
        price = price,
        productCategory = productCategory,
        imageUrl = imageUrl,
        pizzaToppings = toppings?.map { it.toPizzaTopping() }
    )
}

fun Topping.toPizzaTopping(): PizzaTopping {
    return PizzaTopping(
        toppingUi = this.toToppingUi(),
        isSelected = false,
        quantity = 0

    )
}