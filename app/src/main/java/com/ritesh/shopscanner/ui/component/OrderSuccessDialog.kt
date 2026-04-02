package com.ritesh.shopscanner.ui.component

import androidx.compose.foundation.layout.Column
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight

@Composable
fun OrderSuccessDialog(
    orderId: String,
    total: Double,
    itemCount: Int,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        icon = { Icon(Icons.Default.ShoppingCart, contentDescription = null) },
        title = { Text("Order Placed!") },
        text = {
            Column {
                Text("Order ID: #$orderId")
                Text("Items: $itemCount")
                Text("Grand Total: ₹${String.format("%.2f", total)}", fontWeight = FontWeight.Bold)
            }
        },
        confirmButton = {
            Button(onClick = onDismiss) { Text("Done") }
        }
    )
}