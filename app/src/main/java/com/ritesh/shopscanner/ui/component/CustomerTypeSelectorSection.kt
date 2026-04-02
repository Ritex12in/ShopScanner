package com.ritesh.shopscanner.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ritesh.shopscanner.domain.model.CustomerType

@Composable
fun CustomerTypeSelectorSection(
    selected: CustomerType,
    onSelect: (CustomerType) -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Customer Type", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                CustomerType.entries.forEach { type ->
                    FilterChip(
                        selected = selected == type,
                        onClick = { onSelect(type) },
                        label = {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(type.label)
                                Text(
                                    if (type == CustomerType.DEALER) "−15% off" else "Full price",
                                    style = MaterialTheme.typography.labelSmall
                                )
                            }
                        }
                    )
                }
            }
        }
    }
}