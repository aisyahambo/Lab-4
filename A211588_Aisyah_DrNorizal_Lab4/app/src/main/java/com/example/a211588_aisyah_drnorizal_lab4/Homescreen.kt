package com.example.a211588_aisyah_drnorizal_lab4

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * SCREEN 1: Home
 * Reads the bill from uiState (ViewModel) and offers navigation to the other screens.
 */
@Composable
fun HomeScreen(
    uiState: BillUiState,
    onUpdateBillClicked: () -> Unit,
    onViewDetailsClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = MaterialTheme.colorScheme
    val type = MaterialTheme.typography
    val shapes = MaterialTheme.shapes

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp)
    ) {
        Spacer(modifier = Modifier.height(12.dp))

        // ---------- Header (from Lab 3) ----------
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(shapes.small)
                    .background(colors.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "⚡", fontSize = 25.sp)
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 12.dp)
            ) {
                Text(
                    text = "SmartBill",
                    style = type.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = colors.primary
                )
                Text(
                    text = "Smarter Energy, Brighter Future",
                    style = type.labelSmall,
                    color = colors.onSurfaceVariant
                )
            }

            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(colors.secondaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "👤", fontSize = 23.sp)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // ---------- Greeting Card: name comes from the ViewModel ----------
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = shapes.medium,
            colors = CardDefaults.cardColors(
                containerColor = colors.primaryContainer,
                contentColor = colors.onPrimaryContainer
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = "Good Morning,", style = type.titleLarge, fontWeight = FontWeight.Bold)
                    Text(
                        text = "${uiState.customerName}!",
                        style = type.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Manage your bills, track your usage and save energy.",
                        style = type.bodySmall
                    )
                }
                Text(text = "🌱", fontSize = 35.sp)
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Matric No: A211588",
            style = type.bodySmall,
            color = colors.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(15.dp))

        // ---------- Bill Summary Card ----------
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = shapes.extraLarge,
            colors = CardDefaults.cardColors(
                containerColor = colors.primary,
                contentColor = colors.onPrimary
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "⚡", fontSize = 28.sp)
                    Column(modifier = Modifier.padding(start = 12.dp)) {
                        Text(text = "Electricity Bill", style = type.titleLarge, fontWeight = FontWeight.Bold)
                        Text(
                            text = uiState.billingPeriod,
                            style = type.bodySmall,
                            color = colors.onPrimary.copy(alpha = 0.8f)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(15.dp))

                Text(
                    text = "RM ${uiState.formattedAmount}",
                    style = type.displaySmall,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(10.dp))

                StatusChip(isPaid = uiState.isPaid)

                Spacer(modifier = Modifier.height(16.dp))

                // Buttons that NAVIGATE to the other screens
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = onUpdateBillClicked,
                        modifier = Modifier.weight(1f),
                        shape = shapes.medium,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = colors.onPrimary,
                            contentColor = colors.primary
                        )
                    ) {
                        Text("Update Bill", style = type.labelLarge)
                    }
                    OutlinedButton(
                        onClick = onViewDetailsClicked,
                        modifier = Modifier.weight(1f),
                        shape = shapes.medium,
                        border = BorderStroke(1.dp, colors.onPrimary),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = colors.onPrimary)
                    ) {
                        Text("View Details", style = type.labelLarge)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(15.dp))

        // ---------- Quick Actions (from Lab 3) ----------
        Text(
            text = "Quick Actions",
            style = type.titleLarge,
            fontWeight = FontWeight.Bold,
            color = colors.onBackground
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ActionCard("🧾", "Add Bill", colors.primaryContainer, Modifier.weight(1f))
            ActionCard("📊", "View History", colors.secondaryContainer, Modifier.weight(1f))
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ActionCard("🔔", "Reminder", colors.tertiaryContainer, Modifier.weight(1f))
            ActionCard("🌿", "Energy Tips", colors.surfaceVariant, Modifier.weight(1f))
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

/** Small pill showing Paid / Unpaid. Used on Home and Bill Details. */
@Composable
fun StatusChip(isPaid: Boolean) {
    val colors = MaterialTheme.colorScheme
    Box(
        modifier = Modifier
            .clip(CircleShape)
            .background(if (isPaid) colors.tertiaryContainer else colors.secondaryContainer)
            .padding(horizontal = 14.dp, vertical = 8.dp)
    ) {
        Text(
            text = if (isPaid) "✓  Paid" else "◷  Unpaid · Due in 5 days",
            style = MaterialTheme.typography.labelLarge,
            color = if (isPaid) colors.onTertiaryContainer else colors.onSecondaryContainer
        )
    }
}

/** Expandable quick-action card (same as Lab 3). */
@Composable
fun ActionCard(
    emoji: String,
    title: String,
    containerColor: Color,
    modifier: Modifier = Modifier
) {
    var isExpanded by remember { mutableStateOf(false) }

    Card(
        modifier = modifier
            .animateContentSize()
            .clickable { isExpanded = !isExpanded },
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = containerColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = emoji, fontSize = 30.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Medium
            )
            if (isExpanded) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = when (title) {
                        "Add Bill" -> "Update your electricity bill amount."
                        "View History" -> "Check your previous electricity bills."
                        "Reminder" -> "Remember to pay your bill before the due date."
                        "Energy Tips" -> "Save electricity by switching off unused appliances."
                        else -> "Explore SmartBill features."
                    },
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}