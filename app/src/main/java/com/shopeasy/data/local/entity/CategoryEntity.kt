package com.shopeasy.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "categories")
data class CategoryEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val icon: String,
    val imageUrl: String = "",
    val productCount: Int = 0,
    val displayOrder: Int = 0
)
