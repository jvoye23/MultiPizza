package com.jvcodingsolutions.multipizza.core.data.local.networking

import com.jvcodingsolutions.multipizza.core.RemoteFirebaseProductDataSource
import com.jvcodingsolutions.multipizza.core.domain.model.ProductCatalog
import com.jvcodingsolutions.multipizza.core.domain.util.DataError
import com.jvcodingsolutions.multipizza.core.domain.util.Result
import com.jvcodingsolutions.multipizza.core.mapper.toProductCatalog
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.database.database
import kotlinx.coroutines.flow.first
import kotlinx.serialization.SerializationException

class RemoteFirebaseProductDataSourceImpl(): RemoteFirebaseProductDataSource {
    override suspend fun fetchProductCatalog(): com.jvcodingsolutions.multipizza.core.domain.util.Result<ProductCatalog, DataError.Network> {
        return try {

            val reference = Firebase.database.reference()

            val snapshot = reference.valueEvents.first()

            if (!snapshot.exists) {
                return Result.Error(DataError.Network.SERIALIZATION)
            }

            val catalog: ProductCatalogDto = snapshot.value()

            Result.Success(catalog.toProductCatalog())

        } catch (e: SerializationException) {
            Result.Error(DataError.Network.SERIALIZATION)
        } catch (e: Exception) {
            Result.Error(DataError.Network.UNKNOWN)
        }
    }
}