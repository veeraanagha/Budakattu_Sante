package com.budakattusante.presentation.supplylog

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.budakattusante.data.local.entity.SupplyLogEntity
import com.budakattusante.presentation.shared.theme.*
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SupplyLogScreen(
    orderId: String,
    onBackClick: () -> Unit,
    viewModel: SupplyLogViewModel = hiltViewModel()
) {
    val logs by viewModel.logs.collectAsState()

    LaunchedEffect(orderId) {
        viewModel.loadLogs(orderId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Supply Chain") },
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
            Text(
                text = "Order Traceability",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Track your order from forest to doorstep",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(24.dp))

            // Timeline
            val steps = listOf(
                TimelineStep("Order Placed", Icons.Default.ShoppingCart, "PENDING"),
                TimelineStep("Family Assigned", Icons.Default.People, "CONFIRMED"),
                TimelineStep("Harvested", Icons.Default.Agriculture, "HARVESTED"),
                TimelineStep("Dispatched", Icons.Default.LocalShipping, "DISPATCHED"),
                TimelineStep("Delivered", Icons.Default.CheckCircle, "DELIVERED")
            )

            val completedStatuses = emptySet<String>()
            val lastCompletedIndex = -1

            steps.forEachIndexed { index, step ->
                val isCompleted = false
                TimelineItem(
                    step = step,
                    isCompleted = isCompleted,
                    isLast = index == steps.lastIndex,
                    timestamp = null,
                    note = null
                )
            }
        }
    }
}

private data class TimelineStep(
    val label: String,
    val icon: ImageVector,
    val status: String
)

@Composable
private fun TimelineItem(
    step: TimelineStep,
    isCompleted: Boolean,
    isLast: Boolean,
    timestamp: Long?,
    note: String?
) {
    val lineColor = if (isCompleted) ForestGreen else Color.LightGray
    val dotColor = if (isCompleted) ForestGreen else Color.LightGray

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
    ) {
        // Timeline line + dot
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.width(40.dp)
        ) {
            Surface(
                shape = CircleShape,
                color = dotColor,
                modifier = Modifier.size(12.dp)
            ) {}
            if (!isLast) {
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .weight(1f)
                        .drawBehind {
                            drawLine(
                                color = lineColor,
                                start = Offset(size.width / 2, 0f),
                                end = Offset(size.width / 2, size.height),
                                strokeWidth = 2.dp.toPx()
                            )
                        }
                )
            }
        }

        // Content
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(bottom = if (isLast) 0.dp else 24.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    step.icon,
                    contentDescription = null,
                    tint = if (isCompleted) ForestGreen else Color.Gray,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = step.label,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = if (isCompleted) FontWeight.SemiBold else FontWeight.Normal,
                    color = if (isCompleted) MaterialTheme.colorScheme.onSurface else Color.Gray
                )
            }
            timestamp?.let {
                val dateStr = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault()).format(Date(it))
                Text(
                    text = dateStr,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            note?.let {
                if (it.isNotBlank()) {
                    Text(
                        text = it,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }
            }
        }
    }
}
