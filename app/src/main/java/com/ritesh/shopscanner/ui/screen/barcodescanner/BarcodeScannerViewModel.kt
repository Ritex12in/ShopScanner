package com.ritesh.shopscanner.ui.screen.barcodescanner

import androidx.lifecycle.ViewModel
import com.ritesh.shopscanner.data.ProductRepository
import com.ritesh.shopscanner.domain.model.ScannerUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class BarcodeScannerViewModel(
    private val repository: ProductRepository = ProductRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(ScannerUiState())
    val uiState: StateFlow<ScannerUiState> = _uiState.asStateFlow()

    fun onBarcodeScanned(rawValue: String) {
        if (!_uiState.value.isScanning) return
        val result = repository.validateBarcode(rawValue)
        _uiState.update { it.copy(lastResult = result, isScanning = false) }
    }

    fun onManualInputChange(value: String) {
        _uiState.update { it.copy(manualInput = value) }
    }

    fun submitManualBarcode() {
        val input = _uiState.value.manualInput.trim()
        if (input.isBlank()) return
        val result = repository.validateBarcode(input)
        _uiState.update { it.copy(lastResult = result, isScanning = false) }
    }

    fun resetScanner() {
        _uiState.update { ScannerUiState() }
    }
}