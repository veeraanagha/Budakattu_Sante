package com.budakattusante.domain.usecase

import com.budakattusante.data.local.entity.OrderEntity
import com.budakattusante.data.repository.OrderRepository
import com.budakattusante.data.repository.ProductRepository
import java.util.UUID
import javax.inject.Inject

class PlacePreOrderUseCase @Inject constructor(
    private val orderRepository: OrderRepository,
    private val productRepository: ProductRepository,
    private val checkStockLimitUseCase: CheckStockLimitUseCase
) {
    suspend operator fun invoke(
        buyerId: String,
        productId: String,
        quantity: Int,
        deliveryAddress: String
    ): PreOrderResult {
        // Check stock availability
        val stockCheck = checkStockLimitUseCase(productId, quantity)
        if (stockCheck !is StockCheckResult.Available) {
            return when (stockCheck) {
                is StockCheckResult.SoldOut -> PreOrderResult.SoldOut
                is StockCheckResult.InsufficientStock ->
                    PreOrderResult.InsufficientStock(stockCheck.available)
                is StockCheckResult.ProductNotFound -> PreOrderResult.ProductNotFound
                else -> PreOrderResult.Error("Unknown error")
            }
        }

        // Get product details
        val product = productRepository.getProductById(productId)
            ?: return PreOrderResult.ProductNotFound

        val totalAmount = product.sellingPrice * quantity

        // Create order
        val order = OrderEntity(
            id = UUID.randomUUID().toString(),
            buyerId = buyerId,
            productId = productId,
            productName = product.name,
            quantity = quantity,
            totalAmount = totalAmount,
            status = "PENDING",
            supplyFamilyId = null,
            paymentStatus = "PENDING",
            paymentTransactionId = null,
            deliveryAddress = deliveryAddress,
            isSynced = false,
            createdAt = System.currentTimeMillis(),
            expectedDelivery = null
        )

        // Decrement stock and save order
        val success = orderRepository.placeOrder(order)
        return if (success) {
            PreOrderResult.Success(order.id, totalAmount)
        } else {
            PreOrderResult.Error("Failed to place order")
        }
    }
}

sealed class PreOrderResult {
    data class Success(val orderId: String, val totalAmount: Double) : PreOrderResult()
    data class InsufficientStock(val available: Int) : PreOrderResult()
    data object SoldOut : PreOrderResult()
    data object ProductNotFound : PreOrderResult()
    data class Error(val message: String) : PreOrderResult()
}
