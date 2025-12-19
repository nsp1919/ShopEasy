package com.shopeasy.presentation.screens.admin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shopeasy.data.local.entity.CategoryEntity
import com.shopeasy.data.local.entity.ProductEntity
import com.shopeasy.data.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class AdminUiState(
    val isLoading: Boolean = false,
    val products: List<ProductEntity> = emptyList(),
    val categories: List<CategoryEntity> = emptyList(),
    val error: String? = null,
    val productAdded: Boolean = false
)

@HiltViewModel
class AdminViewModel @Inject constructor(
    private val productRepository: ProductRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(AdminUiState())
    val uiState: StateFlow<AdminUiState> = _uiState.asStateFlow()
    
    init {
        loadData()
    }
    
    private fun loadData() {
        viewModelScope.launch {
            productRepository.getAllProducts().collect { products ->
                _uiState.value = _uiState.value.copy(products = products)
            }
        }
        viewModelScope.launch {
            productRepository.getAllCategories().collect { categories ->
                _uiState.value = _uiState.value.copy(categories = categories)
            }
        }
    }
    
    fun addProduct(
        name: String,
        description: String,
        price: Double,
        discountPercentage: Int,
        category: String,
        imageUrl: String,
        stockCount: Int
    ) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            
            val discountPrice = if (discountPercentage > 0) {
                price * (1 - discountPercentage / 100.0)
            } else null
            
            val product = ProductEntity(
                id = UUID.randomUUID().toString(),
                name = name,
                description = description,
                price = price,
                discountPrice = discountPrice,
                categoryId = category.lowercase().replace(" ", "_"),
                categoryName = category,
                imageUrl = imageUrl,
                rating = 0f,
                reviewCount = 0,
                stock = stockCount,
                brand = "ShopEasy"
            )
            
            productRepository.insertProduct(product)
            _uiState.value = _uiState.value.copy(isLoading = false, productAdded = true)
        }
    }
    
    fun deleteProduct(product: ProductEntity) {
        viewModelScope.launch {
            productRepository.deleteProduct(product)
        }
    }
    
    fun resetProductAdded() {
        _uiState.value = _uiState.value.copy(productAdded = false)
    }
}
