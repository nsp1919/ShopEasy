package com.shopeasy.data.repository

import com.shopeasy.data.local.dao.OrderDao
import com.shopeasy.data.local.entity.OrderEntity
import com.shopeasy.data.local.entity.OrderStatus
import kotlinx.coroutines.flow.Flow
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class OrderRepository @Inject constructor(
    private val orderDao: OrderDao
) {
    fun getAllOrders(): Flow<List<OrderEntity>> = orderDao.getAllOrders()
    
    suspend fun getOrderById(orderId: String): OrderEntity? = 
        orderDao.getOrderById(orderId)
    
    fun getOrderByIdFlow(orderId: String): Flow<OrderEntity?> = 
        orderDao.getOrderByIdFlow(orderId)
    
    fun getOrdersByStatus(status: OrderStatus): Flow<List<OrderEntity>> = 
        orderDao.getOrdersByStatus(status)
    
    suspend fun createOrder(order: OrderEntity): String {
        val orderId = UUID.randomUUID().toString()
        val newOrder = order.copy(id = orderId)
        orderDao.insertOrder(newOrder)
        return orderId
    }
    
    suspend fun updateOrderStatus(orderId: String, status: OrderStatus) = 
        orderDao.updateOrderStatus(orderId, status)
}
