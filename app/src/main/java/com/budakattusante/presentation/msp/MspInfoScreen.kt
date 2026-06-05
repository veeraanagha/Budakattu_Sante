package com.budakattusante.presentation.msp

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.budakattusante.presentation.shared.theme.*

data class MspEntry(
    val product: String,
    val mspPrice: String,
    val ourPrice: String,
    val unit: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MspInfoScreen(
    onBackClick: () -> Unit
) {
    val mspData = listOf(
        MspEntry("Wild Honey", "₹250", "₹300", "kg"),
        MspEntry("Forest Turmeric", "₹80", "₹120", "kg"),
        MspEntry("Bamboo Baskets", "₹150", "₹200", "piece"),
        MspEntry("Amla (Gooseberry)", "₹35", "₹50", "kg"),
        MspEntry("Shikakai Pods", "₹60", "₹90", "kg"),
        MspEntry("Tamarind", "₹50", "₹75", "kg"),
        MspEntry("Lac", "₹300", "₹400", "kg"),
        MspEntry("Mahua Flower", "₹25", "₹40", "kg")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("MSP Information") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Parchment)
            )
        },
        containerColor = Parchment
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            // Info Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = ForestGreen.copy(alpha = 0.1f))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Default.Info,
                            contentDescription = null,
                            tint = ForestGreen
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "What is MSP?",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = ForestGreen
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Minimum Support Price (MSP) is the government-set floor price for Minor Forest Produce (MFP). We ensure tribal families receive at or above MSP for their products.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Price Table
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    // Header Row
                    Row(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            "Product",
                            modifier = Modifier.weight(2f),
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.labelMedium
                        )
                        Text(
                            "MSP",
                            modifier = Modifier.weight(1f),
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.labelMedium,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            "Our Price",
                            modifier = Modifier.weight(1f),
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.labelMedium,
                            textAlign = TextAlign.Center,
                            color = ForestGreen
                        )
                    }
                    Divider(modifier = Modifier.padding(vertical = 8.dp))

                    mspData.forEach { entry ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(2f)) {
                                Text(
                                    entry.product,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                                Text(
                                    "per ${entry.unit}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Text(
                                entry.mspPrice,
                                modifier = Modifier.weight(1f),
                                textAlign = TextAlign.Center,
                                style = MaterialTheme.typography.bodyMedium
                            )
                            Text(
                                entry.ourPrice,
                                modifier = Modifier.weight(1f),
                                textAlign = TextAlign.Center,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = ForestGreen
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Last updated: March 2024 (TRIFED Gazette)",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
        }
    }
}
