package com.budakattusante.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "orders")
data class OrderEntity(
    @PrimaryKey val id: String,
    val buyerId: String,
    val productId: String,
    val productName: String,
    val quantity: Int,
    val totalAmount: Double,
    val status: String,
    val supplyFamilyId: String?,
    val paymentStatus: String,
    val paymentTransactionId: String?,
    val deliveryAddress: String,
    val isSynced: Boolean = false,
    val createdAt: Long,
    val expectedDelivery: Long?
)
