package com.budakattusante.presentation.preorder

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.budakattusante.data.local.entity.ProductEntity
import com.budakattusante.data.repository.ProductRepository
import com.budakattusante.domain.usecase.PlacePreOrderUseCase
import com.budakattusante.domain.usecase.PreOrderResult
import com.google.firebase.auth.FirebaseAuth
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PreOrderViewModel @Inject constructor(
    private val productRepository: ProductRepository,
    private val placePreOrderUseCase: PlacePreOrderUseCase
) : ViewModel() {

    private val _product = MutableStateFlow<ProductEntity?>(null)
    val product: StateFlow<ProductEntity?> = _product

    private val _quantity = MutableStateFlow(1)
    val quantity: StateFlow<Int> = _quantity

    private val _deliveryAddress = MutableStateFlow("")
    val deliveryAddress: StateFlow<String> = _deliveryAddress

    private val _currentStep = MutableStateFlow(0)
    val currentStep: StateFlow<Int> = _currentStep

    private val _orderResult = MutableStateFlow<PreOrderResult?>(null)
    val orderResult: StateFlow<PreOrderResult?> = _orderResult

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    fun loadProduct(productId: String) {
        viewModelScope.launch {
            _product.value = productRepository.getProductById(productId)
        }
    }

    fun setQuantity(qty: Int) {
        val maxStock = _product.value?.availableStock ?: 1
        _quantity.value = qty.coerceIn(1, maxStock)
    }

    fun setDeliveryAddress(address: String) {
        _deliveryAddress.value = address
    }

    fun nextStep() {
        _currentStep.value = (_currentStep.value + 1).coerceAtMost(3)
    }

    fun previousStep() {
        _currentStep.value = (_currentStep.value - 1).coerceAtLeast(0)
    }

    fun placeOrder() {
        val prod = _product.value ?: return
        val buyerId = FirebaseAuth.getInstance().currentUser?.uid ?: "anonymous"

        viewModelScope.launch {
            _isLoading.value = true
            val result = placePreOrderUseCase(
                buyerId = buyerId,
                productId = prod.id,
                quantity = _quantity.value,
                deliveryAddress = _deliveryAddress.value
            )
            _orderResult.value = result
            _isLoading.value = false

            if (result is PreOrderResult.Success) {
                _currentStep.value = 3 // Confirmation step
            }
        }
    }
}
