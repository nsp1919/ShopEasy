package com.shopeasy.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "orders")
data class OrderEntity(
    @PrimaryKey
    val id: String,
    val items: List<OrderItemData>,
    val subtotal: Double,
    val deliveryFee: Double,
    val discount: Double = 0.0,
    val totalAmount: Double,
    val status: OrderStatus = OrderStatus.PENDING,
    val paymentMethod: String,
    val deliveryAddress: AddressData,
    val orderDate: Long = System.currentTimeMillis(),
    val estimatedDelivery: Long? = null,
    val trackingId: String? = null
)

data class OrderItemData(
    val productId: String,
    val productName: String,
    val productImage: String,
    val price: Double,
    val quantity: Int,
    val selectedSize: String? = null,
    val selectedColor: String? = null
)

data class AddressData(
    val id: String = "",
    val name: String,
    val phone: String,
    val addressLine1: String,
    val addressLine2: String = "",
    val city: String,
    val state: String,
    val pincode: String,
    val isDefault: Boolean = false
)

enum class OrderStatus {
    PENDING,
    CONFIRMED,
    PROCESSING,
    SHIPPED,
    OUT_FOR_DELIVERY,
    DELIVERED,
    CANCELLED,
    RETURNED
}
