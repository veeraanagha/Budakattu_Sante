package com.budakattusante.presentation.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.budakattusante.data.local.entity.ProductEntity
import com.budakattusante.data.repository.OrderRepository
import com.budakattusante.data.repository.ProductRepository
import com.google.firebase.auth.FirebaseAuth
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.Calendar
import javax.inject.Inject

data class DashboardStats(
    val totalProducts: Int = 0,
    val activeOrders: Int = 0,
    val monthlyEarnings: Double = 0.0
)

@HiltViewModel
class LeaderDashboardViewModel @Inject constructor(
    private val productRepository: ProductRepository,
    private val orderRepository: OrderRepository
) : ViewModel() {

    private val cooperativeId = FirebaseAuth.getInstance().currentUser?.uid ?: "coop_default"

    val products: StateFlow<List<ProductEntity>> = productRepository
        .getProductsByCooperative(cooperativeId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _stats = MutableStateFlow(DashboardStats())
    val stats: StateFlow<DashboardStats> = _stats

    init {
        loadStats()
    }

    private fun loadStats() {
        viewModelScope.launch {
            val productCount = productRepository.getProductCount(cooperativeId)
            val activeOrderCount = orderRepository.getActiveOrderCount(cooperativeId)

            val calendar = Calendar.getInstance()
            calendar.set(Calendar.DAY_OF_MONTH, 1)
            calendar.set(Calendar.HOUR_OF_DAY, 0)
            calendar.set(Calendar.MINUTE, 0)
            calendar.set(Calendar.SECOND, 0)
            val startOfMonth = calendar.timeInMillis

            val earnings = orderRepository.getMonthlyEarnings(cooperativeId, startOfMonth)

            _stats.value = DashboardStats(
                totalProducts = productCount,
                activeOrders = activeOrderCount,
                monthlyEarnings = earnings
            )
        }
    }

    fun deleteProduct(product: ProductEntity) {
        viewModelScope.launch {
            productRepository.deleteProduct(product)
            loadStats()
        }
    }
}
