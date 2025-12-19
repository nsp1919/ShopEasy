package com.shopeasy.presentation.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shopeasy.data.MockData
import com.shopeasy.data.local.entity.CartItemEntity
import com.shopeasy.data.local.entity.CategoryEntity
import com.shopeasy.data.local.entity.ProductEntity
import com.shopeasy.data.repository.CartRepository
import com.shopeasy.data.repository.CategoryRepository
import com.shopeasy.data.repository.ProductRepository
import com.shopeasy.presentation.components.BannerItem
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val isLoading: Boolean = true,
    val categories: List<CategoryEntity> = emptyList(),
    val featuredProducts: List<ProductEntity> = emptyList(),
    val newArrivals: List<ProductEntity> = emptyList(),
    val discountedProducts: List<ProductEntity> = emptyList(),
    val banners: List<BannerItem> = emptyList(),
    val cartItemCount: Int = 0,
    val error: String? = null
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val productRepository: ProductRepository,
    private val categoryRepository: CategoryRepository,
    private val cartRepository: CartRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()
    
    init {
        loadData()
        observeCartCount()
    }
    
    private fun loadData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            
            // Insert mock data if empty
            val products = productRepository.getAllProducts().first()
            if (products.isEmpty()) {
                categoryRepository.insertCategories(MockData.categories)
                productRepository.insertProducts(MockData.products)
            }
            
            // Observe data
            combine(
                categoryRepository.getAllCategories(),
                productRepository.getFeaturedProducts(10),
                productRepository.getNewArrivals(10),
                productRepository.getDiscountedProducts()
            ) { categories, featured, newArrivals, discounted ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        categories = categories,
                        featuredProducts = featured,
                        newArrivals = newArrivals,
                        discountedProducts = discounted.take(10),
                        banners = MockData.banners
                    )
                }
            }.collect()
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
