package com.ritesh.shopscanner.domain.model

enum class CustomerType(val label: String, val discountFactor: Double) {
    DEALER("Dealer", 0.85),   // 15% cheaper
    RETAIL("Retail", 1.0)     // full price
}