package com.jvcodingsolutions.multipizza.core.domain

import com.jvcodingsolutions.multipizza.core.domain.model.Product
import com.jvcodingsolutions.multipizza.core.domain.model.Topping
import com.jvcodingsolutions.multipizza.core.domain.util.DataError
import com.jvcodingsolutions.multipizza.core.domain.util.EmptyResult
import com.jvcodingsolutions.multipizza.core.presentation.design_system.model.ProductUi
import kotlinx.coroutines.flow.Flow

interface ProductRepository {
    suspend fun fetchProductCatalog(): EmptyResult<DataError>
    fun getProductItems(): Flow<List<Product>>
    fun getToppingItems(): Flow<List<Topping>>

    suspend fun getProductById(productId: String): ProductUi?
}