package com.budakattusante.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "supply_logs")
data class SupplyLogEntity(
    @PrimaryKey val id: String,
    val orderId: String,
    val productId: String,
    val familyId: String,
    val familyName: String,
    val quantitySupplied: Double,
    val harvestDate: Long,
    val pricePerUnit: Double,
    val amountPaid: Double,
    val paymentStatus: String,
    val batchNumber: String,
    val isSynced: Boolean = false
)
