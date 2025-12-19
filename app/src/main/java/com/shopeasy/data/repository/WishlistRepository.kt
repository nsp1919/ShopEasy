package com.shopeasy.data.repository

import com.shopeasy.data.local.dao.WishlistDao
import com.shopeasy.data.local.entity.WishlistEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class WishlistRepository @Inject constructor(
    private val wishlistDao: WishlistDao
) {
    fun getWishlistItems(): Flow<List<WishlistEntity>> = wishlistDao.getWishlistItems()
    
    fun isInWishlist(productId: String): Flow<Boolean> = 
        wishlistDao.isInWishlist(productId)
    
    fun getWishlistCount(): Flow<Int> = wishlistDao.getWishlistCount()
    
    suspend fun toggleWishlist(productId: String) {
        val wishlistItem = WishlistEntity(productId = productId)
        // Check if already in wishlist - if so, remove; otherwise add
        wishlistDao.addToWishlist(wishlistItem)
    }
    
    suspend fun addToWishlist(productId: String) {
        wishlistDao.addToWishlist(WishlistEntity(productId = productId))
    }
    
    suspend fun removeFromWishlist(productId: String) = 
        wishlistDao.removeFromWishlist(productId)
    
    suspend fun clearWishlist() = wishlistDao.clearWishlist()
}
