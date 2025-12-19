package com.shopeasy.presentation.screens.product

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shopeasy.data.local.entity.CartItemEntity
import com.shopeasy.data.local.entity.ProductEntity
import com.shopeasy.data.repository.CartRepository
import com.shopeasy.data.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ProductCatalogUiState(
    val isLoading: Boolean = true,
    val categoryName: String = "",
    val products: List<ProductEntity> = emptyList(),
    val cartItemCount: Int = 0,
    val error: String? = null
)

@HiltViewModel
class ProductCatalogViewModel @Inject constructor(
    private val productRepository: ProductRepository,
    private val cartRepository: CartRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(ProductCatalogUiState())
    val uiState: StateFlow<ProductCatalogUiState> = _uiState.asStateFlow()
    
    init {
        observeCartCount()
    }
    
    fun loadProducts(categoryId: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            
            productRepository.getProductsByCategory(categoryId).collect { products ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        categoryName = products.firstOrNull()?.categoryName ?: "Products",
                        products = products
                    )
                }
            }
        }
    }
    
    private fun observeCartCount() {
        viewModelScope.launch {
            cartRepository.getCartItemCount().collect { count ->
                _uiState.update { it.copy(cartItemCount = count) }
            }
        }
    }
    
    fun addToCart(product: ProductEntity) {
        viewModelScope.launch {
            val cartItem = CartItemEntity(
                productId = product.id,
                productName = product.name,
                productImage = product.imageUrl,
                price = product.price,
                discountPrice = product.discountPrice,
                quantity = 1
            )
            cartRepository.addToCart(cartItem)
        }
    }
    
    fun toggleFavorite(productId: String, isFavorite: Boolean) {
        viewModelScope.launch {
            productRepository.updateFavoriteStatus(productId, !isFavorite)
        }
    }
}
