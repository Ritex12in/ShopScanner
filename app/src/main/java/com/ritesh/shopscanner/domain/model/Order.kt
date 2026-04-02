package com.ritesh.shopscanner.domain.model

data class Order(
    val id: String,
    val items: List<CartItem>,
    val customerType: CustomerType,
    val timestamp: Long = System.currentTimeMillis()
) {
    val grandTotal: Double get() = items.sumOf { it.totalPrice }
}