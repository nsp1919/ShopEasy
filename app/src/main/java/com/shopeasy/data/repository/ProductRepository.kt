package com.shopeasy.data.repository

import com.shopeasy.data.local.dao.CategoryDao
import com.shopeasy.data.local.dao.ProductDao
import com.shopeasy.data.local.entity.CategoryEntity
import com.shopeasy.data.local.entity.ProductEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProductRepository @Inject constructor(
    private val productDao: ProductDao,
    private val categoryDao: CategoryDao
) {
    fun getAllProducts(): Flow<List<ProductEntity>> = productDao.getAllProducts()
    
    suspend fun getProductById(productId: String): ProductEntity? = 
        productDao.getProductById(productId)
    
    fun getProductByIdFlow(productId: String): Flow<ProductEntity?> = 
        productDao.getProductByIdFlow(productId)
    
    fun getProductsByCategory(categoryId: String): Flow<List<ProductEntity>> = 
        productDao.getProductsByCategory(categoryId)
    
    fun searchProducts(query: String): Flow<List<ProductEntity>> = 
        productDao.searchProducts(query)
    
    fun getFavoriteProducts(): Flow<List<ProductEntity>> = 
        productDao.getFavoriteProducts()
    
    fun getDiscountedProducts(): Flow<List<ProductEntity>> = 
        productDao.getDiscountedProducts()
    
    fun getNewArrivals(limit: Int = 10): Flow<List<ProductEntity>> = 
        productDao.getNewArrivals(limit)
    
    fun getFeaturedProducts(limit: Int = 10): Flow<List<ProductEntity>> = 
        productDao.getFeaturedProducts(limit)
    
    suspend fun insertProduct(product: ProductEntity) = 
        productDao.insertProduct(product)
    
    suspend fun insertProducts(products: List<ProductEntity>) = 
        productDao.insertProducts(products)
    
    suspend fun updateFavoriteStatus(productId: String, isFavorite: Boolean) = 
        productDao.updateFavoriteStatus(productId, isFavorite)
    
    suspend fun deleteProduct(product: ProductEntity) = 
        productDao.deleteProduct(product)
    
    fun getAllCategories(): Flow<List<CategoryEntity>> = 
        categoryDao.getAllCategories()
}
