package com.ritesh.shopscanner.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ritesh.shopscanner.ui.screen.barcodescanner.BarcodeScannerScreen
import com.ritesh.shopscanner.ui.screen.home.HomeScreen
import com.ritesh.shopscanner.ui.screen.order.OrderScreen
import com.ritesh.shopscanner.ui.screen.order.OrderViewModel
import com.ritesh.shopscanner.ui.screen.product.ProductListScreen
import com.ritesh.shopscanner.ui.screen.product.ProductViewModel

@Composable
fun AppNavGraph(navController: NavHostController = rememberNavController()) {

    // Shared ViewModels scoped to nav graph
    val productViewModel: ProductViewModel = viewModel()
    val orderViewModel: OrderViewModel = viewModel()

    NavHost(navController = navController, startDestination = Screen.Home.route) {

        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToProducts = { navController.navigate(Screen.ProductList.route) },
                onNavigateToScanner  = { navController.navigate(Screen.BarcodeScanner.route) }
            )
        }

        composable(Screen.ProductList.route) {
            ProductListScreen(
                viewModel = productViewModel,
                onProductSelected = { navController.navigate(Screen.Order.route) },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Order.route) {
            OrderScreen(
                productViewModel = productViewModel,
                orderViewModel   = orderViewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.BarcodeScanner.route) {
            BarcodeScannerScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}