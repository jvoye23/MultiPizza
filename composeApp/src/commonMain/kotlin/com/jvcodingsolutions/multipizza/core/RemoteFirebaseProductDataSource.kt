package com.jvcodingsolutions.multipizza.core

import com.jvcodingsolutions.multipizza.core.domain.model.ProductCatalog
import com.jvcodingsolutions.multipizza.core.domain.util.DataError
import com.jvcodingsolutions.multipizza.core.domain.util.Result

interface RemoteFirebaseProductDataSource {
    suspend fun fetchProductCatalog(): Result<ProductCatalog, DataError.Network>
}