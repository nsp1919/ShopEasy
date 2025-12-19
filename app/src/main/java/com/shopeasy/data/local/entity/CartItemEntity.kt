package com.shopeasy.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cart_items")
data class CartItemEntity(
    @PrimaryKey
    val productId: String,
    val productName: String,
    val productImage: String,
    val price: Double,
    val discountPrice: Double? = null,
    val quantity: Int = 1,
    val selectedSize: String? = null,
    val selectedColor: String? = null,
    val addedAt: Long = System.currentTimeMillis()
) {
    val itemTotal: Double
        get() = (discountPrice ?: price) * quantity
}
