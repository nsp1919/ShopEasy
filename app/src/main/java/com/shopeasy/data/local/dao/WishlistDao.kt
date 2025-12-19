package com.shopeasy.data.local.dao

import androidx.room.*
import com.shopeasy.data.local.entity.WishlistEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WishlistDao {
    
    @Query("SELECT * FROM wishlist ORDER BY addedAt DESC")
    fun getWishlistItems(): Flow<List<WishlistEntity>>
    
    @Query("SELECT EXISTS(SELECT 1 FROM wishlist WHERE productId = :productId)")
    fun isInWishlist(productId: String): Flow<Boolean>
    
    @Query("SELECT COUNT(*) FROM wishlist")
    fun getWishlistCount(): Flow<Int>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addToWishlist(wishlistItem: WishlistEntity)
    
    @Query("DELETE FROM wishlist WHERE productId = :productId")
    suspend fun removeFromWishlist(productId: String)
    
    @Query("DELETE FROM wishlist")
    suspend fun clearWishlist()
}
