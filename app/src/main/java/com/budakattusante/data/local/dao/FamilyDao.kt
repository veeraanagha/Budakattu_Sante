package com.budakattusante.data.local.dao

import androidx.room.*
import com.budakattusante.data.local.entity.FamilyEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FamilyDao {

    @Query("SELECT * FROM tribal_families WHERE cooperativeId = :cooperativeId")
    fun getFamiliesByCooperative(cooperativeId: String): Flow<List<FamilyEntity>>

    @Query("SELECT * FROM tribal_families WHERE id = :id")
    suspend fun getFamilyById(id: String): FamilyEntity?

    @Query("SELECT * FROM tribal_families WHERE id IN (:ids)")
    suspend fun getFamiliesByIds(ids: List<String>): List<FamilyEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFamily(family: FamilyEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFamilies(families: List<FamilyEntity>)

    @Update
    suspend fun updateFamily(family: FamilyEntity)

    @Delete
    suspend fun deleteFamily(family: FamilyEntity)
}
