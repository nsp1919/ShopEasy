package com.shopeasy.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val email: String,
    val phone: String = "",
    val password: String = "", // In real app, this would be hashed
    val profileImage: String = "",
    val addresses: List<AddressData> = emptyList(),
    val isGuest: Boolean = false,
    val isAdmin: Boolean = false,
    val isVerified: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)
