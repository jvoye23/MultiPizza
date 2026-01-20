package com.jvcodingsolutions.multipizza.core.database.mapper

import androidx.room.TypeConverter
import com.jvcodingsolutions.multipizza.core.domain.model.MenuCardItem
import com.jvcodingsolutions.multipizza.core.domain.model.OrderStatus
import com.jvcodingsolutions.multipizza.core.domain.model.ProductCategory
import com.jvcodingsolutions.multipizza.core.domain.model.Topping
import kotlinx.serialization.json.Json

class RoomConverters {

    private val jsonHandler = Json {
        ignoreUnknownKeys = true
        encodeDefaults = true
    }


    @TypeConverter
    fun fromProductCategoryToString(category: ProductCategory): String {
        return category.name
    }

    @TypeConverter
    fun fromStringToProductCategory(value: String): ProductCategory {
        return try {
            ProductCategory.valueOf(value)
        } catch (e: IllegalArgumentException) {
            // Fallback strategy: If the DB contains a string not found in the Enum
            // (e.g., due to an app update removing a category), return a default.
            ProductCategory.PIZZA
        }
    }

    @TypeConverter
    fun fromOrderStatusToString(status: OrderStatus): String {
        return status.name
    }

    @TypeConverter
    fun fromStringToOrderStatus(value: String): OrderStatus {
        return try {
            OrderStatus.valueOf(value)
        } catch (e: IllegalArgumentException) {
            // Fallback strategy: If the DB contains a string not found in the Enum
            // (e.g., due to an app update removing a category), return a default.
            OrderStatus.IN_PROGRESS
        }
    }

    @TypeConverter
    fun fromToppingsListToJsonString(toppings: List<Topping>?): String? {
        if(toppings == null) {
            return null
        }
        return jsonHandler.encodeToString(toppings)
    }

    @TypeConverter
    fun fromJsonStringToToppingsList(jsonString: String?): List<Topping>? {
        if(jsonString.isNullOrBlank()) {
            return null
        }
        return try {
            jsonHandler.decodeFromString<List<Topping>>(jsonString)
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    @TypeConverter
    fun fromMenuCardItemsListToJsonString(menuCardItems: List<MenuCardItem>): String? {
        return jsonHandler.encodeToString(menuCardItems)
    }

    @TypeConverter
    fun fromJsonStringToMenuCardItemsList(jsonString: String): List<MenuCardItem>? {
        return try {
            jsonHandler.decodeFromString<List<MenuCardItem>>(jsonString)
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}