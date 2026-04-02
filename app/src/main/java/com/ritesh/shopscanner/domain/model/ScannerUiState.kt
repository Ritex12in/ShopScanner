package com.ritesh.shopscanner.domain.model

data class ScannerUiState(
    val lastResult: BarcodeResult? = null,
    val isScanning: Boolean = true,
    val manualInput: String = ""
)