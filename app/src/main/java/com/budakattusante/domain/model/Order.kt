package com.budakattusante.domain.model

data class Order(
    val id: String,
    val buyerId: String,
    val productId: String,
    val productName: String,
    val quantity: Int,
    val totalAmount: Double,
    val status: OrderStatus,
    val supplyFamilyId: String?,
    val paymentStatus: PaymentStatus,
    val paymentTransactionId: String?,
    val deliveryAddress: String,
    val createdAt: Long,
    val expectedDelivery: Long?
)

enum class OrderStatus {
    PENDING, CONFIRMED, HARVESTED, DISPATCHED, DELIVERED, CANCELLED
}

enum class PaymentStatus {
    PENDING, PAID, FAILED
}
