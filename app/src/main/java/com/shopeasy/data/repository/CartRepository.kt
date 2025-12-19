package com.shopeasy.data.repository

import com.shopeasy.data.local.dao.CartDao
import com.shopeasy.data.local.entity.CartItemEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CartRepository @Inject constructor(
    private val cartDao: CartDao
) {
    fun getCartItems(): Flow<List<CartItemEntity>> = cartDao.getCartItems()
    
    suspend fun getCartItem(productId: String): CartItemEntity? = 
        cartDao.getCartItem(productId)
    
    fun getCartItemCount(): Flow<Int> = cartDao.getCartItemCount()
    
    fun getCartTotal(): Flow<Double?> = cartDao.getCartTotal()
    
    suspend fun addToCart(cartItem: CartItemEntity) {
        val existingItem = cartDao.getCartItem(cartItem.productId)
        if (existingItem != null) {
            cartDao.updateQuantity(cartItem.productId, existingItem.quantity + cartItem.quantity)
        } else {
            cartDao.insertCartItem(cartItem)
        }
    }
    
    suspend fun updateQuantity(productId: String, quantity: Int) {
        if (quantity <= 0) {
            cartDao.deleteCartItemById(productId)
        } else {
            cartDao.updateQuantity(productId, quantity)
        }
    }
    
    suspend fun removeFromCart(productId: String) = 
        cartDao.deleteCartItemById(productId)
    
    suspend fun clearCart() = cartDao.clearCart()
}
