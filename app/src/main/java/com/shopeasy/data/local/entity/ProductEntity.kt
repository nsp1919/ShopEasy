package com.shopeasy.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val description: String,
    val price: Double,
    val discountPrice: Double? = null,
    val imageUrl: String,
    val images: List<String> = emptyList(),
    val categoryId: String,
    val categoryName: String,
    val rating: Float = 0f,
    val reviewCount: Int = 0,
    val stock: Int = 0,
    val isFavorite: Boolean = false,
    val brand: String = "",
    val sizes: List<String> = emptyList(),
    val colors: List<String> = emptyList(),
    val createdAt: Long = System.currentTimeMillis()
) {
    val discountPercentage: Int
        get() = if (discountPrice != null && discountPrice < price) {
            ((price - discountPrice) / price * 100).toInt()
        } else 0
    
    val isInStock: Boolean
        get() = stock > 0
    
    val hasDiscount: Boolean
        get() = discountPrice != null && discountPrice < price
    
    val displayPrice: Double
        get() = discountPrice ?: price
}
