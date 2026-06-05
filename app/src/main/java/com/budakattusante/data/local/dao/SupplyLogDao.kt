package com.budakattusante.data.local.dao

import androidx.room.*
import com.budakattusante.data.local.entity.SupplyLogEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SupplyLogDao {

    @Query("SELECT * FROM supply_logs WHERE orderId = :orderId")
    fun getSupplyLogsByOrder(orderId: String): Flow<List<SupplyLogEntity>>

    @Query("SELECT * FROM supply_logs WHERE familyId = :familyId ORDER BY harvestDate DESC")
    fun getSupplyLogsByFamily(familyId: String): Flow<List<SupplyLogEntity>>

    @Query("SELECT * FROM supply_logs WHERE isSynced = 0")
    suspend fun getUnsynced(): List<SupplyLogEntity>

    @Query("SELECT * FROM supply_logs WHERE id = :id")
    suspend fun getSupplyLogById(id: String): SupplyLogEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSupplyLog(supplyLog: SupplyLogEntity)

    @Update
    suspend fun updateSupplyLog(supplyLog: SupplyLogEntity)

    @Query("UPDATE supply_logs SET isSynced = 1 WHERE id = :id")
    suspend fun markSynced(id: String)
}
