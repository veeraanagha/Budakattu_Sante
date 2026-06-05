package com.budakattusante.domain.model

data class TribalFamily(
    val id: String,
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
