package com.ritesh.shopscanner.ui.screen.order

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ritesh.shopscanner.domain.model.ProductUiState
import com.ritesh.shopscanner.ui.component.CartSummaryRow
import com.ritesh.shopscanner.ui.component.CustomerTypeSelectorSection
import com.ritesh.shopscanner.ui.component.OrderBottomBar
import com.ritesh.shopscanner.ui.component.OrderSuccessDialog
import com.ritesh.shopscanner.ui.component.ProductOrderRow
import com.ritesh.shopscanner.ui.screen.product.ProductViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrderScreen(
    productViewModel: ProductViewModel,
    orderViewModel: OrderViewModel,
    onBack: () -> Unit
) {
    val productState by productViewModel.uiState.collectAsState()
    val orderState by orderViewModel.uiState.collectAsState()

    // Show order success dialog
    orderState.orderPlaced?.let { order ->
        OrderSuccessDialog(
            orderId = order.id,
            total = order.grandTotal,
            itemCount = order.items.size,
            onDismiss = orderViewModel::dismissOrderConfirmation
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Place Order") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        bottomBar = {
            if (orderState.cart.isNotEmpty()) {
                OrderBottomBar(
                    total = orderState.cart.sumOf { it.totalPrice },
                    itemCount = orderState.cart.size,
                    onPlaceOrder = orderViewModel::placeOrder,
                    onClear = orderViewModel::clearCart
                )
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // ── Customer Type Selector ──
            item {
                CustomerTypeSelectorSection(
                    selected = orderState.customerType,
                    onSelect = orderViewModel::setCustomerType
                )
            }

            // ── Products ──
            when (val state = productState) {
                is ProductUiState.Success -> {
                    item {
                        Text(
                            "Select Products",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    items(state.products, key = { it.id }) { product ->
                        ProductOrderRow(
                            product = product,
                            customerType = orderState.customerType,
                            cartItem = orderState.cart.find { it.product.id == product.id },
                            onAddToCart = { qty ->
                                orderViewModel.validateAndAddToCart(product, qty)
                            },
                            onRemove = { orderViewModel.removeFromCart(product.id) }
                        )
                    }
                }
                is ProductUiState.Loading -> item {
                    Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }
                is ProductUiState.Error -> item {
                    Text("Failed to load products", color = MaterialTheme.colorScheme.error)
                }
            }

            // ── Cart Summary ──
            if (orderState.cart.isNotEmpty()) {
                item {
                    Divider()
                    Text("Cart Summary", style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(top = 8.dp))
                }
                items(orderState.cart, key = { "cart_${it.product.id}" }) { item ->
                    CartSummaryRow(item = item, onRemove = { orderViewModel.removeFromCart(item.product.id) })
                }
            }

            item { Spacer(Modifier.height(80.dp)) } // bottom bar space
        }
    }
}