package com.budakattusante.presentation.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.budakattusante.presentation.shared.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddProductScreen(
    onProductSaved: () -> Unit,
    onBackClick: () -> Unit,
    viewModel: AddEditProductViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Add New Product") },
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
        ProductForm(
            modifier = Modifier.padding(padding),
            uiState = uiState,
            onNameChange = { viewModel.updateName(it) },
            onNameKannadaChange = { viewModel.updateNameKannada(it) },
            onDescriptionChange = { viewModel.updateDescription(it) },
            onCategoryChange = { viewModel.updateCategory(it) },
            onPriceChange = { viewModel.updatePrice(it) },
            onStockLimitChange = { viewModel.updateStockLimit(it) },
            onUnitChange = { viewModel.updateUnit(it) },
            onSeasonChange = { viewModel.updateSeason(it) },
            onSave = {
                viewModel.saveProduct()
                onProductSaved()
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditProductScreen(
    productId: String,
    onProductSaved: () -> Unit,
    onBackClick: () -> Unit,
    viewModel: AddEditProductViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(productId) {
        viewModel.loadProduct(productId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Edit Product") },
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
        ProductForm(
            modifier = Modifier.padding(padding),
            uiState = uiState,
            onNameChange = { viewModel.updateName(it) },
            onNameKannadaChange = { viewModel.updateNameKannada(it) },
            onDescriptionChange = { viewModel.updateDescription(it) },
            onCategoryChange = { viewModel.updateCategory(it) },
            onPriceChange = { viewModel.updatePrice(it) },
            onStockLimitChange = { viewModel.updateStockLimit(it) },
            onUnitChange = { viewModel.updateUnit(it) },
            onSeasonChange = { viewModel.updateSeason(it) },
            onSave = {
                viewModel.saveProduct()
                onProductSaved()
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ProductForm(
    modifier: Modifier = Modifier,
    uiState: ProductFormState,
    onNameChange: (String) -> Unit,
    onNameKannadaChange: (String) -> Unit,
    onDescriptionChange: (String) -> Unit,
    onCategoryChange: (String) -> Unit,
    onPriceChange: (String) -> Unit,
    onStockLimitChange: (String) -> Unit,
    onUnitChange: (String) -> Unit,
    onSeasonChange: (String) -> Unit,
    onSave: () -> Unit
) {
    val categories = listOf("Honey", "Crafts", "Herbs", "Produce")
    val units = listOf("kg", "bottle", "piece", "bundle", "litre")
    var categoryExpanded by remember { mutableStateOf(false) }
    var unitExpanded by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Product Name
        OutlinedTextField(
            value = uiState.name,
            onValueChange = onNameChange,
            label = { Text("Product Name (English)") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            singleLine = true
        )

        // Kannada Name
        OutlinedTextField(
            value = uiState.nameKannada,
            onValueChange = onNameKannadaChange,
            label = { Text("Product Name (ಕನ್ನಡ)") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            singleLine = true
        )

        // Category Dropdown
        ExposedDropdownMenuBox(
            expanded = categoryExpanded,
            onExpandedChange = { categoryExpanded = it }
        ) {
            OutlinedTextField(
                value = uiState.category,
                onValueChange = {},
                readOnly = true,
                label = { Text("Category") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = categoryExpanded) },
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor(),
                shape = RoundedCornerShape(12.dp)
            )
            ExposedDropdownMenu(
                expanded = categoryExpanded,
                onDismissRequest = { categoryExpanded = false }
            ) {
                categories.forEach { cat ->
                    DropdownMenuItem(
                        text = { Text(cat) },
                        onClick = {
                            onCategoryChange(cat)
                            categoryExpanded = false
                        }
                    )
                }
            }
        }

        // Description
        OutlinedTextField(
            value = uiState.description,
            onValueChange = onDescriptionChange,
            label = { Text("Description") },
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp),
            shape = RoundedCornerShape(12.dp)
        )

        // Price
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = uiState.price,
                onValueChange = onPriceChange,
                label = { Text("Selling Price (₹)") },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(12.dp),
                singleLine = true
            )
            OutlinedTextField(
                value = uiState.stockLimit,
                onValueChange = onStockLimitChange,
                label = { Text("Stock Limit") },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(12.dp),
                singleLine = true
            )
        }

        // Unit Dropdown
        ExposedDropdownMenuBox(
            expanded = unitExpanded,
            onExpandedChange = { unitExpanded = it }
        ) {
            OutlinedTextField(
                value = uiState.unit,
                onValueChange = {},
                readOnly = true,
                label = { Text("Unit") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = unitExpanded) },
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor(),
                shape = RoundedCornerShape(12.dp)
            )
            ExposedDropdownMenu(
                expanded = unitExpanded,
                onDismissRequest = { unitExpanded = false }
            ) {
                units.forEach { u ->
                    DropdownMenuItem(
                        text = { Text(u) },
                        onClick = {
                            onUnitChange(u)
                            unitExpanded = false
                        }
                    )
                }
            }
        }

        // Harvest Season
        OutlinedTextField(
            value = uiState.harvestSeason,
            onValueChange = onSeasonChange,
            label = { Text("Harvest Season (e.g., Oct–Dec)") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Save Button
        Button(
            onClick = onSave,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = ForestGreen),
            shape = RoundedCornerShape(12.dp),
            enabled = uiState.name.isNotBlank() && uiState.price.isNotBlank()
        ) {
            Text("Save Product", fontWeight = FontWeight.SemiBold)
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}
