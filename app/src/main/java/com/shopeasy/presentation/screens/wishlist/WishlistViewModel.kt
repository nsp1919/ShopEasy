package com.shopeasy.presentation.screens.wishlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shopeasy.data.local.entity.CartItemEntity
import com.shopeasy.data.local.entity.ProductEntity
import com.shopeasy.data.repository.CartRepository
import com.shopeasy.data.repository.ProductRepository
import com.shopeasy.data.repository.WishlistRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class WishlistUiState(
    val isLoading: Boolean = true,
    val products: List<ProductEntity> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class WishlistViewModel @Inject constructor(
    private val wishlistRepository: WishlistRepository,
    private val productRepository: ProductRepository,
    private val cartRepository: CartRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(WishlistUiState())
    val uiState: StateFlow<WishlistUiState> = _uiState.asStateFlow()
    
    init {
        loadWishlist()
    }
    
    private fun loadWishlist() {
        viewModelScope.launch {
            combine(
                wishlistRepository.getWishlistItems(),
                productRepository.getAllProducts()
            ) { wishlistItems, allProducts ->
                val wishlistProductIds = wishlistItems.map { it.productId }.toSet()
                val products = allProducts.filter { it.id in wishlistProductIds }
                
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        products = products
                    )
                }
            }.collect()
        }
    }
    
    fun removeFromWishlist(productId: String) {
        viewModelScope.launch {
            wishlistRepository.removeFromWishlist(productId)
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
}
