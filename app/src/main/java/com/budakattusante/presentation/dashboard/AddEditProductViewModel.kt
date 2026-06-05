package com.budakattusante.presentation.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.budakattusante.data.local.entity.ProductEntity
import com.budakattusante.data.repository.ProductRepository
import com.google.firebase.auth.FirebaseAuth
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class ProductFormState(
    val name: String = "",
    val nameKannada: String = "",
    val description: String = "",
    val category: String = "Honey",
    val price: String = "",
    val stockLimit: String = "",
    val unit: String = "kg",
    val harvestSeason: String = "",
    val isEditing: Boolean = false,
    val editId: String? = null
)

@HiltViewModel
class AddEditProductViewModel @Inject constructor(
    private val productRepository: ProductRepository
) : ViewModel() {

    private val cooperativeId = FirebaseAuth.getInstance().currentUser?.uid ?: "coop_default"

    private val _uiState = MutableStateFlow(ProductFormState())
    val uiState: StateFlow<ProductFormState> = _uiState

    fun loadProduct(productId: String) {
        viewModelScope.launch {
            productRepository.getProductById(productId)?.let { p ->
                _uiState.value = ProductFormState(
                    name = p.name,
                    nameKannada = p.nameKannada,
                    description = p.description,
                    category = p.category,
                    price = p.sellingPrice.toString(),
                    stockLimit = p.totalStockLimit.toString(),
                    unit = p.unit,
                    harvestSeason = p.harvestSeason,
                    isEditing = true,
                    editId = p.id
                )
            }
        }
    }

    fun updateName(v: String) { _uiState.value = _uiState.value.copy(name = v) }
    fun updateNameKannada(v: String) { _uiState.value = _uiState.value.copy(nameKannada = v) }
    fun updateDescription(v: String) { _uiState.value = _uiState.value.copy(description = v) }
    fun updateCategory(v: String) { _uiState.value = _uiState.value.copy(category = v) }
    fun updatePrice(v: String) { _uiState.value = _uiState.value.copy(price = v) }
    fun updateStockLimit(v: String) { _uiState.value = _uiState.value.copy(stockLimit = v) }
    fun updateUnit(v: String) { _uiState.value = _uiState.value.copy(unit = v) }
    fun updateSeason(v: String) { _uiState.value = _uiState.value.copy(harvestSeason = v) }

    fun saveProduct() {
        viewModelScope.launch {
            val state = _uiState.value
            val price = state.price.toDoubleOrNull() ?: return@launch
            val stock = state.stockLimit.toIntOrNull() ?: return@launch

            val entity = ProductEntity(
                id = state.editId ?: UUID.randomUUID().toString(),
                name = state.name,
                nameKannada = state.nameKannada,
                description = state.description,
                category = state.category,
                sellingPrice = price,
                mspPrice = price * 0.8,
                unit = state.unit,
                totalStockLimit = stock,
                availableStock = stock,
                harvestSeason = state.harvestSeason,
                imageUrl = "",
                audioDescriptionPath = null,
                localImagePath = null,
                cooperativeId = cooperativeId,
                familyIds = "",
                isSeasonallyActive = true,
                isSynced = false,
                createdAt = System.currentTimeMillis(),
                updatedAt = System.currentTimeMillis()
            )
            productRepository.insertProduct(entity)
        }
    }
}
