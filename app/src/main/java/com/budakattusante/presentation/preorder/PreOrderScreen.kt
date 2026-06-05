package com.budakattusante.presentation.preorder

import androidx.compose.foundation.background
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
import androidx.hilt.navigation.compose.hiltViewModel
import com.budakattusante.domain.usecase.PreOrderResult
import com.budakattusante.presentation.shared.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PreOrderScreen(
    productId: String,
    onOrderPlaced: () -> Unit,
    onBackClick: () -> Unit,
    viewModel: PreOrderViewModel = hiltViewModel()
) {
    val product by viewModel.product.collectAsState()
    val quantity by viewModel.quantity.collectAsState()
    val deliveryAddress by viewModel.deliveryAddress.collectAsState()
    val currentStep by viewModel.currentStep.collectAsState()
    val orderResult by viewModel.orderResult.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    LaunchedEffect(productId) {
        viewModel.loadProduct(productId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Pre-Order") },
                navigationIcon = {
                    IconButton(onClick = {
                        if (currentStep > 0 && currentStep < 3) viewModel.previousStep()
                        else onBackClick()
                    }) {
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
            // Step Indicator
            if (currentStep < 3) {
                StepIndicator(currentStep = currentStep)
                Spacer(modifier = Modifier.height(24.dp))
            }

            when (currentStep) {
                0 -> QuantityStep(
                    product = product,
                    quantity = quantity,
                    onQuantityChange = { viewModel.setQuantity(it) },
                    onNext = { viewModel.nextStep() }
                )
                1 -> AddressStep(
                    address = deliveryAddress,
                    onAddressChange = { viewModel.setDeliveryAddress(it) },
                    onNext = { viewModel.nextStep() }
                )
                2 -> PaymentStep(
                    product = product,
                    quantity = quantity,
                    isLoading = isLoading,
                    onConfirm = { viewModel.placeOrder() }
                )
                3 -> ConfirmationStep(
                    orderResult = orderResult,
                    onDone = onOrderPlaced
                )
            }
        }
    }
}

@Composable
private fun StepIndicator(currentStep: Int) {
    val steps = listOf("Quantity", "Address", "Payment")
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        steps.forEachIndexed { index, label ->
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.weight(1f)
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = if (index <= currentStep) ForestGreen else Color.LightGray,
                    modifier = Modifier.size(32.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "${index + 1}",
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (index <= currentStep) ForestGreen else Color.Gray
                )
            }
        }
    }
}

@Composable
private fun QuantityStep(
    product: com.budakattusante.data.local.entity.ProductEntity?,
    quantity: Int,
    onQuantityChange: (Int) -> Unit,
    onNext: () -> Unit
) {
    product?.let { prod ->
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text(
                    text = "Select Quantity",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = prod.name,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "₹${prod.sellingPrice.toInt()} per ${prod.unit}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = ForestGreen
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Quantity Stepper
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    IconButton(
                        onClick = { onQuantityChange(quantity - 1) },
                        enabled = quantity > 1
                    ) {
                        Icon(Icons.Default.Remove, contentDescription = "Decrease")
                    }

                    Text(
                        text = "$quantity",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 24.dp)
                    )

                    IconButton(
                        onClick = { onQuantityChange(quantity + 1) },
                        enabled = quantity < prod.availableStock
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "Increase")
                    }
                }

                Text(
                    text = "${prod.availableStock} ${prod.unit} available",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(16.dp))

                HorizontalDivider()

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Subtotal:", style = MaterialTheme.typography.bodyLarge)
                    Text(
                        text = "₹${(prod.sellingPrice * quantity).toInt()}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = ForestGreen
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onNext,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = ForestGreen),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Continue to Address", fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
private fun AddressStep(
    address: String,
    onAddressChange: (String) -> Unit,
    onNext: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Text(
                text = "Delivery Address",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = address,
                onValueChange = onAddressChange,
                label = { Text("Full Address") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Note: Delivery will be post-harvest. You'll be notified with exact dates.",
                style = MaterialTheme.typography.bodySmall,
                color = HoneyGold
            )
        }
    }

    Spacer(modifier = Modifier.height(24.dp))

    Button(
        onClick = onNext,
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp),
        colors = ButtonDefaults.buttonColors(containerColor = ForestGreen),
        shape = RoundedCornerShape(12.dp),
        enabled = address.isNotBlank()
    ) {
        Text("Continue to Payment", fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun PaymentStep(
    product: com.budakattusante.data.local.entity.ProductEntity?,
    quantity: Int,
    isLoading: Boolean,
    onConfirm: () -> Unit
) {
    product?.let { prod ->
        val productCost = prod.sellingPrice * quantity
        val platformFee = productCost * 0.02 // 2% platform fee
        val totalAmount = productCost + platformFee

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text(
                    text = "Payment Summary",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(16.dp))

                PriceRow("Product (${prod.name} x $quantity)", productCost)
                PriceRow("Platform Fee (2%)", platformFee)

                HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        "Total",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "₹${totalAmount.toInt()}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = ForestGreen
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Payment Methods",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(8.dp))

                // Payment method chips
                listOf("UPI", "Credit/Debit Card", "Net Banking").forEach { method ->
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        shape = RoundedCornerShape(8.dp),
                        color = LeafGreen
                    ) {
                        Text(
                            text = method,
                            modifier = Modifier.padding(12.dp),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onConfirm,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = ForestGreen),
            shape = RoundedCornerShape(12.dp),
            enabled = !isLoading
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(20.dp),
                    color = Color.White,
                    strokeWidth = 2.dp
                )
            } else {
                Text("Pay ₹${totalAmount.toInt()}", fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
private fun PriceRow(label: String, amount: Double) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, style = MaterialTheme.typography.bodyMedium)
        Text("₹${amount.toInt()}", style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
private fun ConfirmationStep(
    orderResult: PreOrderResult?,
    onDone: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(48.dp))

        when (orderResult) {
            is PreOrderResult.Success -> {
                Text("✅", style = MaterialTheme.typography.displayLarge)
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Order Placed Successfully!",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = ForestGreen
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Order ID: ${orderResult.orderId.take(8)}...",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Your order will be fulfilled by a tribal family. You'll receive updates as it progresses through harvest.",
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            is PreOrderResult.SoldOut -> {
                Text("😞", style = MaterialTheme.typography.displayLarge)
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Sorry, this product is sold out!",
                    style = MaterialTheme.typography.headlineSmall,
                    color = TerracottaRed
                )
            }
            is PreOrderResult.InsufficientStock -> {
                Text("⚠️", style = MaterialTheme.typography.displayLarge)
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Only ${orderResult.available} units available",
                    style = MaterialTheme.typography.headlineSmall,
                    color = HoneyGold
                )
            }
            else -> {
                Text("❌", style = MaterialTheme.typography.displayLarge)
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Something went wrong. Please try again.",
                    style = MaterialTheme.typography.headlineSmall,
                    color = TerracottaRed
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onDone,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = ForestGreen),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("View My Orders", fontWeight = FontWeight.SemiBold)
        }
    }
}
