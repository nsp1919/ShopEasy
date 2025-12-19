package com.shopeasy.data.local

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.shopeasy.data.local.entity.AddressData
import com.shopeasy.data.local.entity.OrderItemData
import com.shopeasy.data.local.entity.OrderStatus

class Converters {
    private val gson = Gson()
    
    @TypeConverter
    fun fromStringList(value: List<String>): String {
        return gson.toJson(value)
    }
    
    @TypeConverter
    fun toStringList(value: String): List<String> {
        val listType = object : TypeToken<List<String>>() {}.type
        return gson.fromJson(value, listType) ?: emptyList()
    }
    
    @TypeConverter
    fun fromAddressData(address: AddressData): String {
        return gson.toJson(address)
    }
    
    @TypeConverter
    fun toAddressData(value: String): AddressData {
        return gson.fromJson(value, AddressData::class.java)
    }
    
    @TypeConverter
    fun fromAddressDataList(addresses: List<AddressData>): String {
        return gson.toJson(addresses)
    }
    
    @TypeConverter
    fun toAddressDataList(value: String): List<AddressData> {
        val listType = object : TypeToken<List<AddressData>>() {}.type
        return gson.fromJson(value, listType) ?: emptyList()
    }
    
    @TypeConverter
    fun fromOrderItemList(items: List<OrderItemData>): String {
        return gson.toJson(items)
    }
    
    @TypeConverter
    fun toOrderItemList(value: String): List<OrderItemData> {
        val listType = object : TypeToken<List<OrderItemData>>() {}.type
        return gson.fromJson(value, listType) ?: emptyList()
    }
    
    @TypeConverter
    fun fromOrderStatus(status: OrderStatus): String {
        return status.name
    }
    
    @TypeConverter
    fun toOrderStatus(value: String): OrderStatus {
        return OrderStatus.valueOf(value)
    }
}
