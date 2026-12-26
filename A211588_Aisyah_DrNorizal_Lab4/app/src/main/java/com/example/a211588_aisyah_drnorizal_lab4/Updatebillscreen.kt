package com.example.a211588_aisyah_drnorizal_lab4

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

/**
 * SCREEN 2: Update Bill (input form)
 * The text fields hold temporary typing. When "Save Bill" is pressed,
 * the values are sent to the ViewModel through onSaveClicked.
 */
@Composable
fun UpdateBillScreen(
    uiState: BillUiState,
    onSaveClicked: (name: String, amount: String, period: String) -> Boolean,
    onCancelClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = MaterialTheme.colorScheme
    val type = MaterialTheme.typography
    val shapes = MaterialTheme.shapes

    // Start the fields with the current values from the ViewModel
    var nameInput by rememberSaveable { mutableStateOf(uiState.customerName) }
    var amountInput by rememberSaveable { mutableStateOf(uiState.formattedAmount) }
    var periodInput by rememberSaveable { mutableStateOf(uiState.billingPeriod) }
    var errorMessage by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Update your bill",
            style = type.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = colors.primary
        )
        Text(
            text = "Your changes are saved in the ViewModel and shown on every screen.",
            style = type.bodyMedium,
            color = colors.onSurfaceVariant
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = shapes.large,
            colors = CardDefaults.cardColors(containerColor = colors.surfaceContainerLow),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    value = nameInput,
                    onValueChange = { nameInput = it },
                    label = { Text("Customer Name") },
                    singleLine = true,
                    shape = shapes.medium,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = amountInput,
                    onValueChange = { amountInput = it },
                    label = { Text("Bill Amount (RM)") },
                    singleLine = true,
                    shape = shapes.medium,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = periodInput,
                    onValueChange = { periodInput = it },
                    label = { Text("Billing Period (e.g. November 2026)") },
                    singleLine = true,
                    shape = shapes.medium,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        if (errorMessage.isNotEmpty()) {
            Text(text = errorMessage, style = type.bodySmall, color = colors.error)
        }

        Button(
            onClick = {
                val saved = onSaveClicked(nameInput, amountInput, periodInput)
                errorMessage = if (saved) "" else "Please fill in all fields with a valid amount."
            },
            modifier = Modifier.fillMaxWidth(),
            shape = shapes.medium
        ) {
            Text("Save Bill", style = type.labelLarge)
        }

        OutlinedButton(
            onClick = onCancelClicked,
            modifier = Modifier.fillMaxWidth(),
            shape = shapes.medium
        ) {
            Text("Cancel", style = type.labelLarge)
        }
    }
}