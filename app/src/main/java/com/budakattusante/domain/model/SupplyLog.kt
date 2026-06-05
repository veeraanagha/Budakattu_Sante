package com.budakattusante.domain.model

data class SupplyLog(
    val id: String,
    val orderId: String,
    val productId: String,
    val familyId: String,
    val familyName: String,
    val quantitySupplied: Double,
    val harvestDate: Long,
    val pricePerUnit: Double,
    val amountPaid: Double,
    val paymentStatus: String,
    val batchNumber: String
)
