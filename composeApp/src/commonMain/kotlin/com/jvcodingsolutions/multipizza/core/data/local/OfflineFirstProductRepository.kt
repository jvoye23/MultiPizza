package com.jvcodingsolutions.multipizza.core.data.local

import com.jvcodingsolutions.multipizza.core.RemoteFirebaseProductDataSource
import com.jvcodingsolutions.multipizza.core.domain.LocalProductDataSource
import com.jvcodingsolutions.multipizza.core.domain.ProductRepository
import com.jvcodingsolutions.multipizza.core.domain.model.Product
import com.jvcodingsolutions.multipizza.core.domain.model.Topping
import com.jvcodingsolutions.multipizza.core.domain.util.DataError
import com.jvcodingsolutions.multipizza.core.domain.util.EmptyResult
import com.jvcodingsolutions.multipizza.core.domain.util.Result
import com.jvcodingsolutions.multipizza.core.domain.util.asEmptyDataResult
import com.jvcodingsolutions.multipizza.core.presentation.design_system.mapper.toProductUi
import com.jvcodingsolutions.multipizza.core.presentation.design_system.model.ProductUi
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.Flow

class OfflineFirstProductRepository(
    private val applicationScope: CoroutineScope,
    private val localProductDataSource: LocalProductDataSource,
    private val remoteFirebaseProductDataSource: RemoteFirebaseProductDataSource
): ProductRepository {

    override suspend fun fetchProductCatalog(): EmptyResult<DataError> {
        return when(val result = remoteFirebaseProductDataSource.fetchProductCatalog()) {
            is com.jvcodingsolutions.multipizza.core.domain.util.Result.Error -> result.asEmptyDataResult()
            is Result.Success -> {
                applicationScope.async {
                    localProductDataSource.upsertProductCatalog(productCatalog = result.data).asEmptyDataResult()
                }.await()
            }
        }
    }

    override fun getProductItems(): Flow<List<Product>> {
        return localProductDataSource.getProducts()
    }

    override fun getToppingItems(): Flow<List<Topping>> {
        return localProductDataSource.getToppings()
    }

    override suspend fun getProductById(productId: String): ProductUi? {
        return localProductDataSource.getProductById(productId)?.toProductUi()
    }
}