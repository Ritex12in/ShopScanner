package com.ritesh.shopscanner.domain.model

data class BarcodeResult(
    val rawValue: String,
    val isValid: Boolean,
    val productName: String?,
    val message: String
)