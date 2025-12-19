package com.shopeasy.presentation.screens.product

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

data class ProductDetailUiState(
    val isLoading: Boolean = true,
    val product: ProductEntity? = null,
    val selectedSize: String? = null,
    val selectedColor: String? = null,
    val quantity: Int = 1,
    val isInWishlist: Boolean = false,
    val cartItemCount: Int = 0,
    val addedToCart: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class ProductDetailViewModel @Inject constructor(
    private val productRepository: ProductRepository,
    private val cartRepository: CartRepository,
    private val wishlistRepository: WishlistRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(ProductDetailUiState())
    val uiState: StateFlow<ProductDetailUiState> = _uiState.asStateFlow()
    
    init {
        observeCartCount()
    }
    
    fun loadProduct(productId: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            
            combine(
                productRepository.getProductByIdFlow(productId),
                wishlistRepository.isInWishlist(productId)
            ) { product, isInWishlist ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        product = product,
                        selectedSize = product?.sizes?.firstOrNull(),
                        selectedColor = product?.colors?.firstOrNull(),
                        isInWishlist = isInWishlist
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
    
    fun selectSize(size: String) {
        _uiState.update { it.copy(selectedSize = size) }
    }
    
    fun selectColor(color: String) {
        _uiState.update { it.copy(selectedColor = color) }
    }
    
    fun updateQuantity(quantity: Int) {
        if (quantity >= 1) {
            _uiState.update { it.copy(quantity = quantity) }
        }
    }
    
    fun addToCart() {
        val state = _uiState.value
        val product = state.product ?: return
        
        viewModelScope.launch {
            val cartItem = CartItemEntity(
                productId = product.id,
                productName = product.name,
                productImage = product.imageUrl,
                price = product.price,
                discountPrice = product.discountPrice,
                quantity = state.quantity,
                selectedSize = state.selectedSize,
                selectedColor = state.selectedColor
            )
            cartRepository.addToCart(cartItem)
            _uiState.update { it.copy(addedToCart = true) }
        }
    }
    
    fun toggleWishlist() {
        val product = _uiState.value.product ?: return
        viewModelScope.launch {
            if (_uiState.value.isInWishlist) {
                wishlistRepository.removeFromWishlist(product.id)
            } else {
                wishlistRepository.addToWishlist(product.id)
            }
        }
    }
    
    fun resetAddedToCartState() {
        _uiState.update { it.copy(addedToCart = false) }
    }
}
