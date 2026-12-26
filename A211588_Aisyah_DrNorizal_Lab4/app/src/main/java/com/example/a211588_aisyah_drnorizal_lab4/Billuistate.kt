package com.example.a211588_aisyah_drnorizal_lab4

import java.util.Locale

/**
 * DATA CLASS (Task 2)
 * Models ONE electricity bill. Every screen reads from this same object.
 * Default values = what the app shows the first time it opens.
 */
data class BillUiState(
    val customerName: String = "Aisyah",
    val billAmount: Double = 156.40,
    val billingPeriod: String = "October 2026",
    val isPaid: Boolean = false
) {
    // Helper so every screen shows the amount the same way, e.g. "156.40"
    val formattedAmount: String
        get() = String.format(Locale.US, "%.2f", billAmount)
}