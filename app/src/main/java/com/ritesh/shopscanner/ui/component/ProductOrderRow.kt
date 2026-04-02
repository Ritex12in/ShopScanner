package com.ritesh.shopscanner.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Badge
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.ritesh.shopscanner.domain.model.CartItem
import com.ritesh.shopscanner.domain.model.CustomerType
import com.ritesh.shopscanner.domain.model.Product

@Composable
fun ProductOrderRow(
    product: Product,
    customerType: CustomerType,
    cartItem: CartItem?,
    onAddToCart: (Int) -> String?,
    onRemove: () -> Unit
) {
    var quantityInput by remember(product.id) { mutableStateOf(cartItem?.quantity?.toString() ?: "") }
    var errorMsg by remember { mutableStateOf<String?>(null) }
    val inCart = cartItem != null
    val unitPrice = product.priceFor(customerType)

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (inCart)
                MaterialTheme.colorScheme.secondaryContainer
            else
                MaterialTheme.colorScheme.surface
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(product.name, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                    Text(
                        "₹${String.format("%.2f", unitPrice)} / ${product.unit} • MOQ: ${product.moq}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                if (customerType == CustomerType.DEALER) {
                    Badge(containerColor = MaterialTheme.colorScheme.tertiary) {
                        Text("−15%", style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = quantityInput,
                    onValueChange = {
                        quantityInput = it
                        errorMsg = null
                    },
                    label = { Text("Qty (min ${product.moq})") },
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    isError = errorMsg != null,
                    supportingText = errorMsg?.let { { Text(it, color = MaterialTheme.colorScheme.error) } },
                    singleLine = true
                )
                if (inCart) {
                    IconButton(onClick = {
                        onRemove()
                        quantityInput = ""
                        errorMsg = null
                    }) {
                        Icon(Icons.Default.Delete, contentDescription = "Remove", tint = MaterialTheme.colorScheme.error)
                    }
                }
                Button(
                    onClick = {
                        val qty = quantityInput.trim().toIntOrNull() ?: 0
                        val err = onAddToCart(qty)
                        errorMsg = err
                    }
                ) {
                    Text(if (inCart) "Update" else "Add")
                }
            }
            // Show line total if in cart
            cartItem?.let {
                Spacer(Modifier.height(4.dp))
                Text(
                    "Line total: ₹${String.format("%.2f", it.totalPrice)}",
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}