package com.jvcodingsolutions.multipizza.core.domain.model

import com.jvcodingsolutions.multipizza.core.presentation.design_system.model.ProductUi
import kotlinx.serialization.Serializable
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Serializable
data class MenuCardItem @OptIn(ExperimentalUuidApi::class) constructor(
    val id: Uuid = Uuid.random(),
    val productUi: ProductUi,
    val quantity: Int,
) {
    val priceIncludingToppings: Int?
        get() = productUi.pizzaToppings?.filter { (_, _, quantity) ->
            quantity != 0
        }?.sumOf { (topping, _, quantity) ->
            topping.price * quantity
        }?.plus(productUi.price)

    val totalOrderPrice: Int?
        get() = priceIncludingToppings?.times(quantity)

}


