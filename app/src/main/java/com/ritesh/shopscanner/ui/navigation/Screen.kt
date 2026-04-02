package com.ritesh.shopscanner.ui.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object ProductList : Screen("product_list")
    object Order : Screen("order")
    object BarcodeScanner : Screen("barcode_scanner")
}