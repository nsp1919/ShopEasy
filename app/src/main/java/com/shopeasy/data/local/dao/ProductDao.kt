package com.shopeasy.data.local.dao

import androidx.room.*
import com.shopeasy.data.local.entity.ProductEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductDao {
    
    @Query("SELECT * FROM products ORDER BY createdAt DESC")
    fun getAllProducts(): Flow<List<ProductEntity>>
    
    @Query("SELECT * FROM products WHERE id = :productId")
    suspend fun getProductById(productId: String): ProductEntity?
    
    @Query("SELECT * FROM products WHERE id = :productId")
    fun getProductByIdFlow(productId: String): Flow<ProductEntity?>
    
    @Query("SELECT * FROM products WHERE categoryId = :categoryId ORDER BY createdAt DESC")
    fun getProductsByCategory(categoryId: String): Flow<List<ProductEntity>>
    
    @Query("SELECT * FROM products WHERE name LIKE '%' || :query || '%' OR description LIKE '%' || :query || '%' OR brand LIKE '%' || :query || '%'")
    fun searchProducts(query: String): Flow<List<ProductEntity>>
    
    @Query("SELECT * FROM products WHERE isFavorite = 1 ORDER BY createdAt DESC")
    fun getFavoriteProducts(): Flow<List<ProductEntity>>
    
    @Query("SELECT * FROM products WHERE discountPrice IS NOT NULL AND discountPrice < price ORDER BY (price - discountPrice) / price DESC")
    fun getDiscountedProducts(): Flow<List<ProductEntity>>
    
    @Query("SELECT * FROM products ORDER BY createdAt DESC LIMIT :limit")
    fun getNewArrivals(limit: Int = 10): Flow<List<ProductEntity>>
    
    @Query("SELECT * FROM products ORDER BY rating DESC, reviewCount DESC LIMIT :limit")
    fun getFeaturedProducts(limit: Int = 10): Flow<List<ProductEntity>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProduct(product: ProductEntity)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProducts(products: List<ProductEntity>)
    
    @Update
    suspend fun updateProduct(product: ProductEntity)
    
    @Query("UPDATE products SET isFavorite = :isFavorite WHERE id = :productId")
    suspend fun updateFavoriteStatus(productId: String, isFavorite: Boolean)
    
    @Delete
    suspend fun deleteProduct(product: ProductEntity)
    
    @Query("DELETE FROM products")
    suspend fun deleteAllProducts()
}
