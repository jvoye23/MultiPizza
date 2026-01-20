package com.jvcodingsolutions.multipizza.core.domain

import com.jvcodingsolutions.multipizza.core.domain.model.Product
import com.jvcodingsolutions.multipizza.core.domain.model.ProductCatalog
import com.jvcodingsolutions.multipizza.core.domain.model.Topping
import com.jvcodingsolutions.multipizza.core.domain.util.DataError
import com.jvcodingsolutions.multipizza.core.domain.util.Result
import kotlinx.coroutines.flow.Flow

typealias ProductItemId = String

interface LocalProductDataSource {
    fun getProducts(): Flow<List<Product>>
    fun getToppings(): Flow<List<Topping>>
    suspend fun getProductById(id: String): Product?
    suspend fun getToppingById(id: String): Topping?
    suspend fun upsertProductCatalog(productCatalog: ProductCatalog): Result<List<ProductItemId>, DataError.Local>
    suspend fun deleteProductCatalog()
}