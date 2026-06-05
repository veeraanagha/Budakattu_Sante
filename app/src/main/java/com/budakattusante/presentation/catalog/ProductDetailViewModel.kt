package com.budakattusante.presentation.catalog

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.budakattusante.data.local.entity.ProductEntity
import com.budakattusante.data.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductDetailViewModel @Inject constructor(
    private val productRepository: ProductRepository
) : ViewModel() {

    private val _product = MutableStateFlow<ProductEntity?>(null)
    val product: StateFlow<ProductEntity?> = _product

    private val _isPlayingAudio = MutableStateFlow(false)
    val isPlayingAudio: StateFlow<Boolean> = _isPlayingAudio

    fun loadProduct(productId: String) {
        viewModelScope.launch {
            _product.value = productRepository.getProductById(productId)
        }
    }

    fun toggleAudio() {
        _isPlayingAudio.value = !_isPlayingAudio.value
        // In production: use ExoPlayer to play/stop audio
    }
}
