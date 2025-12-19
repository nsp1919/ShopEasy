package com.shopeasy.presentation.screens.checkout

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shopeasy.data.local.entity.*
import com.shopeasy.data.repository.CartRepository
import com.shopeasy.data.repository.OrderRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class CheckoutUiState(
    val isLoading: Boolean = true,
    val cartItems: List<CartItemEntity> = emptyList(),
    val subtotal: Double = 0.0,
    val deliveryFee: Double = 49.0,
    val total: Double = 0.0,
    val selectedAddress: AddressData? = null,
    val savedAddresses: List<AddressData> = emptyList(),
    val selectedPaymentMethod: String = "UPI",
    val isPlacingOrder: Boolean = false,
    val orderPlaced: Boolean = false,
    val orderId: String? = null,
    val error: String? = null
)

@HiltViewModel
class CheckoutViewModel @Inject constructor(
    private val cartRepository: CartRepository,
    private val orderRepository: OrderRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(CheckoutUiState())
    val uiState: StateFlow<CheckoutUiState> = _uiState.asStateFlow()
    
    init {
        loadCheckoutData()
    }
    
    private fun loadCheckoutData() {
        viewModelScope.launch {
            // Mock saved addresses
            val addresses = listOf(
                AddressData(
                    id = "addr_1",
                    name = "Home",
                    phone = "+91 98765 43210",
                    addressLine1 = "123, Main Street",
                    addressLine2 = "Near City Mall",
                    city = "Hyderabad",
                    state = "Telangana",
                    pincode = "500001",
                    isDefault = true
                ),
                AddressData(
                    id = "addr_2",
                    name = "Office",
                    phone = "+91 98765 43210",
                    addressLine1 = "456, Tech Park",
                    addressLine2 = "Building A, 3rd Floor",
                    city = "Hyderabad",
                    state = "Telangana",
                    pincode = "500032",
                    isDefault = false
                )
            )
            
            cartRepository.getCartItems().collect { items ->
                val subtotal = items.sumOf { it.itemTotal }
                val deliveryFee = if (subtotal > 500) 0.0 else 49.0
                
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        cartItems = items,
                        subtotal = subtotal,
                        deliveryFee = deliveryFee,
                        total = subtotal + deliveryFee,
                        savedAddresses = addresses,
                        selectedAddress = addresses.find { it.isDefault }
                    )
                }
            }
        }
    }
    
    fun selectAddress(address: AddressData) {
        _uiState.update { it.copy(selectedAddress = address) }
    }
    
    fun selectPaymentMethod(method: String) {
        _uiState.update { it.copy(selectedPaymentMethod = method) }
    }
    
    fun placeOrder() {
        val state = _uiState.value
        if (state.selectedAddress == null) {
            _uiState.update { it.copy(error = "Please select delivery address") }
            return
        }
        
        viewModelScope.launch {
            _uiState.update { it.copy(isPlacingOrder = true) }
            
            try {
                val orderItems = state.cartItems.map { cartItem ->
                    OrderItemData(
                        productId = cartItem.productId,
                        productName = cartItem.productName,
                        productImage = cartItem.productImage,
                        price = cartItem.discountPrice ?: cartItem.price,
                        quantity = cartItem.quantity,
                        selectedSize = cartItem.selectedSize,
                        selectedColor = cartItem.selectedColor
                    )
                }
                
                val order = OrderEntity(
                    id = "",
                    items = orderItems,
                    subtotal = state.subtotal,
                    deliveryFee = state.deliveryFee,
                    totalAmount = state.total,
                    paymentMethod = state.selectedPaymentMethod,
                    deliveryAddress = state.selectedAddress,
                    estimatedDelivery = System.currentTimeMillis() + (5 * 24 * 60 * 60 * 1000) // 5 days
                )
                
                val orderId = orderRepository.createOrder(order)
                cartRepository.clearCart()
                
                _uiState.update {
                    it.copy(
                        isPlacingOrder = false,
                        orderPlaced = true,
                        orderId = orderId
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isPlacingOrder = false,
                        error = e.message
                    )
                }
            }
        }
    }
}
