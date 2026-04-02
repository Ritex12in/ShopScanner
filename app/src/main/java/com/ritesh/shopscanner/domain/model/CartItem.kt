package com.ritesh.shopscanner.domain.model

data class CartItem(
    val product: Product,
    val quantity: Int,
    val customerType: CustomerType
) {
    val unitPrice: Double get() = product.priceFor(customerType)
    val totalPrice: Double get() = unitPrice * quantity
}