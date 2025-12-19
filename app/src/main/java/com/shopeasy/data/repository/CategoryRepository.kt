package com.shopeasy.data.repository

import com.shopeasy.data.local.dao.CategoryDao
import com.shopeasy.data.local.entity.CategoryEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CategoryRepository @Inject constructor(
    private val categoryDao: CategoryDao
) {
    fun getAllCategories(): Flow<List<CategoryEntity>> = categoryDao.getAllCategories()
    
    suspend fun getCategoryById(categoryId: String): CategoryEntity? = 
        categoryDao.getCategoryById(categoryId)
    
    suspend fun insertCategories(categories: List<CategoryEntity>) = 
        categoryDao.insertCategories(categories)
}
