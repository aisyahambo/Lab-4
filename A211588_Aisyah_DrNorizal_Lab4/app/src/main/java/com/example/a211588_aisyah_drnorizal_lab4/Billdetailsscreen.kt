package com.example.a211588_aisyah_drnorizal_lab4

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

/**
 * SCREEN 3: Bill Details (summary)
 * Shows every field of BillUiState. "Mark as Paid" changes data in the ViewModel,
 * and the Home screen updates automatically because it reads the same state.
 */
@Composable
fun BillDetailsScreen(
    uiState: BillUiState,
    onPayClicked: () -> Unit,
    onBackHomeClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = MaterialTheme.colorScheme
    val type = MaterialTheme.typography
    val shapes = MaterialTheme.shapes

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // ---------- Amount card ----------
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = shapes.extraLarge,
            colors = CardDefaults.cardColors(
                containerColor = colors.primary,
                contentColor = colors.onPrimary
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(text = "⚡ Billing Details", style = type.titleLarge, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "RM ${uiState.formattedAmount}",
                    style = type.displaySmall,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(10.dp))
                StatusChip(isPaid = uiState.isPaid)
            }
        }

        // ---------- Info card ----------
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = shapes.large,
            colors = CardDefaults.cardColors(containerColor = colors.surfaceContainerLow),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                DetailRow(label = "Customer", value = uiState.customerName)
                HorizontalDivider(color = colors.outlineVariant)
                DetailRow(label = "Billing Period", value = uiState.billingPeriod)
                HorizontalDivider(color = colors.outlineVariant)
                DetailRow(label = "Amount", value = "RM ${uiState.formattedAmount}")
                HorizontalDivider(color = colors.outlineVariant)
                DetailRow(label = "Status", value = if (uiState.isPaid) "Paid" else "Unpaid")
            }
        }

        Button(
            onClick = onPayClicked,
            enabled = !uiState.isPaid,
            modifier = Modifier.fillMaxWidth(),
            shape = shapes.medium
        ) {
            Text(if (uiState.isPaid) "Bill Paid ✓" else "Mark as Paid", style = type.labelLarge)
        }

        OutlinedButton(
            onClick = onBackHomeClicked,
            modifier = Modifier.fillMaxWidth(),
            shape = shapes.medium
        ) {
            Text("Back to Home", style = type.labelLarge)
        }
    }
}

@Composable
private fun DetailRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold
        )
    }
}