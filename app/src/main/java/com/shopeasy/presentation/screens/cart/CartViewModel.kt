package com.shopeasy.presentation.screens.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shopeasy.data.local.entity.CartItemEntity
import com.shopeasy.data.repository.CartRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CartUiState(
    val isLoading: Boolean = true,
    val cartItems: List<CartItemEntity> = emptyList(),
    val subtotal: Double = 0.0,
    val deliveryFee: Double = 49.0,
    val discount: Double = 0.0,
    val total: Double = 0.0,
    val couponCode: String = "",
    val couponApplied: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class CartViewModel @Inject constructor(
    private val cartRepository: CartRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(CartUiState())
    val uiState: StateFlow<CartUiState> = _uiState.asStateFlow()
    
    init {
        loadCart()
    }
    
    private fun loadCart() {
        viewModelScope.launch {
            cartRepository.getCartItems().collect { items ->
                val subtotal = items.sumOf { it.itemTotal }
                val deliveryFee = if (items.isEmpty()) 0.0 else if (subtotal > 500) 0.0 else 49.0
                val total = subtotal + deliveryFee - _uiState.value.discount
                
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        cartItems = items,
                        subtotal = subtotal,
                        deliveryFee = deliveryFee,
                        total = total
                    )
                }
            }
        }
    }
    
    fun updateQuantity(productId: String, newQuantity: Int) {
        viewModelScope.launch {
            cartRepository.updateQuantity(productId, newQuantity)
        }
    }
    
    fun removeItem(productId: String) {
        viewModelScope.launch {
            cartRepository.removeFromCart(productId)
        }
    }
    
    fun applyCoupon(code: String) {
        _uiState.update { it.copy(couponCode = code) }
        // Mock coupon logic
        if (code.uppercase() == "SHOP10") {
            val discount = _uiState.value.subtotal * 0.10
            _uiState.update {
                it.copy(
                    discount = discount,
                    couponApplied = true,
                    total = it.subtotal + it.deliveryFee - discount
                )
            }
        }
    }
    
    fun clearCart() {
        viewModelScope.launch {
            cartRepository.clearCart()
        }
    }
}
