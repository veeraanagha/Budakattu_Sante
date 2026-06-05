package com.budakattusante.presentation.preorder

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.budakattusante.data.local.entity.OrderEntity
import com.budakattusante.data.repository.OrderRepository
import com.google.firebase.auth.FirebaseAuth
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class MyOrdersViewModel @Inject constructor(
    orderRepository: OrderRepository
) : ViewModel() {

    private val buyerId = FirebaseAuth.getInstance().currentUser?.uid ?: "anonymous"

    val orders: StateFlow<List<OrderEntity>> = orderRepository
        .getOrdersByBuyer(buyerId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
}
