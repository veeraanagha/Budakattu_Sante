package com.budakattusante.domain.model

data class Product(
    val id: String,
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
    val familyIds: List<String>,
    val isSeasonallyActive: Boolean
)
