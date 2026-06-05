package com.budakattusante.domain.usecase

import com.budakattusante.data.local.dao.OrderDao
import com.budakattusante.data.local.dao.ProductDao
import com.budakattusante.data.local.dao.SupplyLogDao
import com.budakattusante.data.remote.FirestoreRepository
import javax.inject.Inject

class SyncOfflineDataUseCase @Inject constructor(
    private val productDao: ProductDao,
    private val orderDao: OrderDao,
    private val supplyLogDao: SupplyLogDao,
    private val firestoreRepository: FirestoreRepository
) {
    suspend operator fun invoke(): SyncResult {
        return try {
            var syncedCount = 0

            // Sync products
            val unsyncedProducts = productDao.getUnsynced()
            unsyncedProducts.forEach { entity ->
                firestoreRepository.uploadProduct(entity)
                productDao.markSynced(entity.id)
                syncedCount++
            }

            // Sync orders
            val unsyncedOrders = orderDao.getUnsynced()
            unsyncedOrders.forEach { entity ->
                firestoreRepository.uploadOrder(entity)
                orderDao.markSynced(entity.id)
                syncedCount++
            }

            // Sync supply logs
            val unsyncedLogs = supplyLogDao.getUnsynced()
            unsyncedLogs.forEach { entity ->
                firestoreRepository.uploadSupplyLog(entity)
                supplyLogDao.markSynced(entity.id)
                syncedCount++
            }

            SyncResult.Success(syncedCount)
        } catch (e: Exception) {
            SyncResult.Error(e.message ?: "Sync failed")
        }
    }
}

sealed class SyncResult {
    data class Success(val syncedCount: Int) : SyncResult()
    data class Error(val message: String) : SyncResult()
}
