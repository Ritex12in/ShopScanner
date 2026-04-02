package com.ritesh.shopscanner.domain.model

data class OrderUiState(
    val customerType: CustomerType = CustomerType.RETAIL,
    val cart: List<CartItem> = emptyList(),
    val validationError: String? = null,
    val orderPlaced: Order? = null
)