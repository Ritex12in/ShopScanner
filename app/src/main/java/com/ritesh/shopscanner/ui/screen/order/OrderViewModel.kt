package com.ritesh.shopscanner.ui.screen.order

import androidx.lifecycle.ViewModel
import com.ritesh.shopscanner.domain.model.CartItem
import com.ritesh.shopscanner.domain.model.CustomerType
import com.ritesh.shopscanner.domain.model.Order
import com.ritesh.shopscanner.domain.model.OrderUiState
import com.ritesh.shopscanner.domain.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID

class OrderViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(OrderUiState())
    val uiState: StateFlow<OrderUiState> = _uiState.asStateFlow()

    fun setCustomerType(type: CustomerType) {
        _uiState.update { state ->
            // Re-price existing cart items with the new customer type
            val updatedCart = state.cart.map { it.copy(customerType = type) }
            state.copy(customerType = type, cart = updatedCart, validationError = null)
        }
    }

    fun validateAndAddToCart(product: Product, quantity: Int): String? {
        if (quantity <= 0) return "Quantity must be greater than 0"
        if (quantity < product.moq) return "Minimum order quantity for ${product.name} is ${product.moq} ${product.unit}"

        _uiState.update { state ->
            val existing = state.cart.indexOfFirst { it.product.id == product.id }
            val newCart = state.cart.toMutableList()
            if (existing >= 0) {
                newCart[existing] = newCart[existing].copy(quantity = quantity)
            } else {
                newCart.add(CartItem(product, quantity, state.customerType))
            }
            state.copy(cart = newCart, validationError = null)
        }
        return null
    }

    fun removeFromCart(productId: Int) {
        _uiState.update { it.copy(cart = it.cart.filter { item -> item.product.id != productId }) }
    }

    fun placeOrder() {
        val state = _uiState.value
        if (state.cart.isEmpty()) return

        val order = Order(
            id = UUID.randomUUID().toString().take(8).uppercase(),
            items = state.cart,
            customerType = state.customerType
        )
        _uiState.update { it.copy(orderPlaced = order, cart = emptyList()) }
    }

    fun dismissOrderConfirmation() {
        _uiState.update { it.copy(orderPlaced = null) }
    }

    fun clearCart() {
        _uiState.update { it.copy(cart = emptyList(), validationError = null) }
    }
}