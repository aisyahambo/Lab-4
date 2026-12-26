package com.example.a211588_aisyah_drnorizal_lab4

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * VIEWMODEL (Task 2)
 * Holds the BillUiState and shares it with all 3 screens.
 * A ViewModel survives configuration changes (e.g. rotating the phone),
 * so the bill data is NOT lost when the Activity is recreated.
 */
class SmartBillViewModel : ViewModel() {

    // Private + mutable: only the ViewModel can change the data
    private val _uiState = MutableStateFlow(BillUiState())

    // Public + read-only: screens can only observe it
    val uiState: StateFlow<BillUiState> = _uiState.asStateFlow()

    /**
     * Called from the Update Bill screen.
     * Returns true if the input is valid and was saved, false otherwise.
     */
    fun updateBill(name: String, amountText: String, period: String): Boolean {
        val amount = amountText.toDoubleOrNull()

        if (name.isBlank() || period.isBlank() || amount == null || amount < 0) {
            return false
        }

        // copy() makes a new BillUiState with only these fields changed
        _uiState.update { current ->
            current.copy(
                customerName = name.trim(),
                billAmount = amount,
                billingPeriod = period.trim(),
                isPaid = false          // a new bill starts as unpaid
            )
        }
        return true
    }

    /** Called from the Bill Details screen. */
    fun markAsPaid() {
        _uiState.update { it.copy(isPaid = true) }
    }
}