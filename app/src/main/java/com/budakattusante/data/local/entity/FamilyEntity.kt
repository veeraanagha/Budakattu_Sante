package com.budakattusante.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tribal_families")
data class FamilyEntity(
    @PrimaryKey val id: String,
    val headName: String,
    val village: String,
    val district: String,
    val phoneNumber: String,
    val bankAccountNumber: String?,
    val upiId: String?,
    val totalEarnings: Double,
    val cooperativeId: String,
    val latitude: Double?,
    val longitude: Double?
)
