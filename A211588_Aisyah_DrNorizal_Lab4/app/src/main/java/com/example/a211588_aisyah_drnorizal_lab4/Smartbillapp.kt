package com.example.a211588_aisyah_drnorizal_lab4

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

/**
 * ROUTES (Task 1)
 * Each enum value is one screen. Its name ("Home", "UpdateBill", "BillDetails")
 * is used as the route string in the NavHost.
 */
enum class SmartBillScreen(val title: String, val emoji: String) {
    Home(title = "Home", emoji = "⌂"),
    UpdateBill(title = "Update Bill", emoji = "🧾"),
    BillDetails(title = "Bill Details", emoji = "📊")
}

/** Top bar: shows the current screen title and a back arrow when we can go back. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SmartBillAppBar(
    currentScreen: SmartBillScreen,
    canNavigateBack: Boolean,
    navigateUp: () -> Unit,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        title = {
            Text(
                text = currentScreen.title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
            navigationIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer
        ),
        modifier = modifier,
        navigationIcon = {
            if (canNavigateBack) {
                IconButton(onClick = navigateUp) {
                    Text(text = "←", fontSize = 24.sp)
                }
            }
        }
    )
}

/** Bottom navigation bar: one tab per screen. */
@Composable
fun SmartBillBottomBar(
    currentScreen: SmartBillScreen,
    onTabSelected: (SmartBillScreen) -> Unit
) {
    NavigationBar(containerColor = MaterialTheme.colorScheme.surfaceContainer) {
        SmartBillScreen.entries.forEach { screen ->
            NavigationBarItem(
                selected = currentScreen == screen,
                onClick = { onTabSelected(screen) },
                icon = { Text(text = screen.emoji, fontSize = 20.sp) },
                label = { Text(text = screen.title, style = MaterialTheme.typography.labelSmall) }
            )
        }
    }
}

/**
 * The whole app. Owns the NavController and the shared ViewModel.
 */
@Composable
fun SmartBillApp(
    viewModel: SmartBillViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
) {
    // Which screen is showing right now? (read from the back stack)
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentScreen = SmartBillScreen.valueOf(
        backStackEntry?.destination?.route ?: SmartBillScreen.Home.name
    )

    // Observe the ViewModel. When uiState changes, every screen recomposes.
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            SmartBillAppBar(
                currentScreen = currentScreen,
                canNavigateBack = navController.previousBackStackEntry != null,
                navigateUp = { navController.navigateUp() }
            )
        },
        bottomBar = {
            SmartBillBottomBar(
                currentScreen = currentScreen,
                onTabSelected = { screen ->
                    navController.navigate(screen.name) {
                        // Keep Home at the bottom of the stack, avoid duplicate screens
                        popUpTo(SmartBillScreen.Home.name)
                        launchSingleTop = true
                    }
                }
            )
        }
    ) { innerPadding ->

        // NAVHOST: maps each route to its screen
        NavHost(
            navController = navController,
            startDestination = SmartBillScreen.Home.name,
            modifier = Modifier.padding(innerPadding)
        ) {
            // ---------- Screen 1: Home ----------
            composable(route = SmartBillScreen.Home.name) {
                HomeScreen(
                    uiState = uiState,
                    onUpdateBillClicked = {
                        navController.navigate(SmartBillScreen.UpdateBill.name)
                    },
                    onViewDetailsClicked = {
                        navController.navigate(SmartBillScreen.BillDetails.name)
                    }
                )
            }

            // ---------- Screen 2: Update Bill (form) ----------
            composable(route = SmartBillScreen.UpdateBill.name) {
                UpdateBillScreen(
                    uiState = uiState,
                    onSaveClicked = { name, amount, period ->
                        // 1. Save the input into the ViewModel
                        val saved = viewModel.updateBill(name, amount, period)
                        // 2. If valid, go to the Details screen
                        if (saved) {
                            navController.navigate(SmartBillScreen.BillDetails.name) {
                                popUpTo(SmartBillScreen.Home.name) // back from Details -> Home
                            }
                        }
                        saved
                    },
                    onCancelClicked = { navController.navigateUp() }
                )
            }

            // ---------- Screen 3: Bill Details ----------
            composable(route = SmartBillScreen.BillDetails.name) {
                BillDetailsScreen(
                    uiState = uiState,
                    onPayClicked = { viewModel.markAsPaid() },
                    onBackHomeClicked = {
                        navController.popBackStack(SmartBillScreen.Home.name, inclusive = false)
                    }
                )
            }
        }
    }
}