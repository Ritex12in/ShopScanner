package com.ritesh.shopscanner.domain.model

data class Product(
    val id: Int,
    val name: String,
    val basePrice: Double,       // Retail price — Dealer price derived via CustomerType
    val moq: Int,                // Minimum Order Quantity
    val unit: String = "pcs",
    val category: String = "General",
    val barcode: String = ""
) {
    fun priceFor(customerType: CustomerType): Double =
        basePrice * customerType.discountFactor
}