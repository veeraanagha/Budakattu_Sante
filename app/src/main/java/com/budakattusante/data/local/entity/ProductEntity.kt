package com.budakattusante.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey val id: String,
    val name: String,
    val nameKannada: String,
    val description: String,
    val audioDescriptionPath: String?,
    val category: String,
    val imageUrl: String?,
    val localImagePath: String?,
    val mspPrice: Double,
    val sellingPrice: Double,
    val availableStock: Int,
    val totalStockLimit: Int,
    val unit: String,
    val harvestSeason: String,
    val cooperativeId: String,
    val familyIds: String,
    val isSeasonallyActive: Boolean,
    val isSynced: Boolean = false,
    val createdAt: Long,
    val updatedAt: Long
)
