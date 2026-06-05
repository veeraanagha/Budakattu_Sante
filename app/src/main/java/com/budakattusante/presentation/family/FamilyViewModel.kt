package com.budakattusante.presentation.family

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.budakattusante.data.local.entity.FamilyEntity
import com.budakattusante.data.repository.FamilyRepository
import com.google.firebase.auth.FirebaseAuth
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class FamilyViewModel @Inject constructor(
    private val familyRepository: FamilyRepository
) : ViewModel() {

    private val cooperativeId = FirebaseAuth.getInstance().currentUser?.uid ?: "coop_default"

    val families: StateFlow<List<FamilyEntity>> = familyRepository
        .getFamiliesByCooperative(cooperativeId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addFamily(
        headName: String,
        villageName: String,
        members: Int,
        phoneNumber: String,
        bankAccount: String,
        ifscCode: String
    ) {
        viewModelScope.launch {
            val entity = FamilyEntity(
                id = UUID.randomUUID().toString(),
                headName = headName,
                village = villageName,
                district = "",
                phoneNumber = phoneNumber,
                bankAccountNumber = bankAccount,
                upiId = null,
                cooperativeId = cooperativeId,
                latitude = 0.0,
                longitude = 0.0,
                totalEarnings = 0.0
            )
            familyRepository.insertFamily(entity)
        }
    }
}
