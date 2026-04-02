package com.ritesh.shopscanner.data

import com.ritesh.shopscanner.data.service.MockApiService
import com.ritesh.shopscanner.domain.model.BarcodeResult
import com.ritesh.shopscanner.domain.model.Product

class ProductRepository {

    suspend fun getProducts(): Result<List<Product>> = runCatching {
        MockApiService.fetchProducts()
    }

    fun validateBarcode(barcode: String): BarcodeResult {
        val trimmed = barcode.trim()
        if (trimmed.isEmpty()) {
            return BarcodeResult(
                rawValue = trimmed,
                isValid = false,
                productName = null,
                message = "Empty barcode"
            )
        }

        val lastChar = trimmed.last()
        val lastDigit = lastChar.digitToIntOrNull()
        val isValid = lastDigit != null && lastDigit % 2 == 0

        val productName = MockApiService.resolveBarcode(trimmed)

        return BarcodeResult(
            rawValue = trimmed,
            isValid = isValid,
            productName = productName,
            message = when {
                productName != null && isValid -> "Product found — Valid barcode"
                productName != null && !isValid -> "Product found — Invalid barcode"
                isValid -> "Valid barcode (product not in catalogue)"
                else -> "Invalid barcode"
            }
        )
    }
}
