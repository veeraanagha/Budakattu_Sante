package com.budakattusante.data.repository

import com.budakattusante.data.local.dao.FamilyDao
import com.budakattusante.data.local.entity.FamilyEntity
import com.budakattusante.data.remote.FirestoreRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FamilyRepository @Inject constructor(
    private val familyDao: FamilyDao,
    private val firestoreRepository: FirestoreRepository
) {
    fun getFamiliesByCooperative(cooperativeId: String): Flow<List<FamilyEntity>> =
        familyDao.getFamiliesByCooperative(cooperativeId)

    suspend fun getFamilyById(id: String): FamilyEntity? =
        familyDao.getFamilyById(id)

    suspend fun getFamiliesByIds(ids: List<String>): List<FamilyEntity> =
        familyDao.getFamiliesByIds(ids)

    suspend fun insertFamily(family: FamilyEntity) {
        familyDao.insertFamily(family)
    }

    suspend fun updateFamily(family: FamilyEntity) {
        familyDao.updateFamily(family)
    }

    suspend fun deleteFamily(family: FamilyEntity) {
        familyDao.deleteFamily(family)
    }
}
