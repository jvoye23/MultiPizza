package com.jvcodingsolutions.multipizza.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.jvcodingsolutions.multipizza.core.domain.model.ProductCategory
import com.jvcodingsolutions.multipizza.core.domain.model.Topping

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey(autoGenerate = false)
    val id: String,
    val name: String,
    val ingredients: String?,
    val price: Int,
    val productCategory: ProductCategory,
    val imageUrl: String,
    val toppings: List<Topping>?
)
