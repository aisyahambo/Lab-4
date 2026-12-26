package com.example.a211588_aisyah_drnorizal_lab4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.a211588_aisyah_drnorizal_lab4.ui.theme.A211588_Aisyah_DrNorizal_Lab4Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Lab 3 custom theme still wraps the whole app (Task 3)
            A211588_Aisyah_DrNorizal_Lab4Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    SmartBillApp()
                }
            }
        }
    }
}

// ---------- Previews (each screen with sample data) ----------

@Preview(name = "Home - Light", showBackground = true)
@Composable
fun HomePreview() {
    A211588_Aisyah_DrNorizal_Lab4Theme(darkTheme = false) {
        HomeScreen(uiState = BillUiState(), onUpdateBillClicked = {}, onViewDetailsClicked = {})
    }
}

@Preview(name = "Home - Dark", showBackground = true)
@Composable
fun HomeDarkPreview() {
    A211588_Aisyah_DrNorizal_Lab4Theme(darkTheme = true) {
        Surface(color = MaterialTheme.colorScheme.background) {
            HomeScreen(uiState = BillUiState(), onUpdateBillClicked = {}, onViewDetailsClicked = {})
        }
    }
}

@Preview(name = "Update Bill", showBackground = true)
@Composable
fun UpdateBillPreview() {
    A211588_Aisyah_DrNorizal_Lab4Theme(darkTheme = false) {
        UpdateBillScreen(uiState = BillUiState(), onSaveClicked = { _, _, _ -> true }, onCancelClicked = {})
    }
}

@Preview(name = "Bill Details", showBackground = true)
@Composable
fun BillDetailsPreview() {
    A211588_Aisyah_DrNorizal_Lab4Theme(darkTheme = false) {
        BillDetailsScreen(uiState = BillUiState(isPaid = true), onPayClicked = {}, onBackHomeClicked = {})
    }
}