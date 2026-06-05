package com.budakattusante.data.local.dao

import androidx.room.*
import com.budakattusante.data.local.entity.OrderEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface OrderDao {

    @Query("SELECT * FROM orders WHERE buyerId = :buyerId ORDER BY createdAt DESC")
    fun getOrdersByBuyer(buyerId: String): Flow<List<OrderEntity>>

    @Query("SELECT * FROM orders WHERE productId IN (SELECT id FROM products WHERE cooperativeId = :cooperativeId) ORDER BY createdAt DESC")
    fun getOrdersByCooperative(cooperativeId: String): Flow<List<OrderEntity>>

    @Query("SELECT * FROM orders WHERE id = :id")
    suspend fun getOrderById(id: String): OrderEntity?

    @Query("SELECT * FROM orders WHERE isSynced = 0")
    suspend fun getUnsynced(): List<OrderEntity>

    @Query("SELECT * FROM orders WHERE status IN ('PENDING', 'CONFIRMED', 'HARVESTED', 'DISPATCHED') AND buyerId = :buyerId")
    fun getActiveOrders(buyerId: String): Flow<List<OrderEntity>>

    @Query("SELECT COUNT(*) FROM orders WHERE status IN ('PENDING', 'CONFIRMED', 'HARVESTED', 'DISPATCHED') AND productId IN (SELECT id FROM products WHERE cooperativeId = :cooperativeId)")
    suspend fun getActiveOrderCount(cooperativeId: String): Int

    @Query("SELECT SUM(totalAmount) FROM orders WHERE paymentStatus = 'PAID' AND createdAt >= :startOfMonth AND productId IN (SELECT id FROM products WHERE cooperativeId = :cooperativeId)")
    suspend fun getMonthlyEarnings(cooperativeId: String, startOfMonth: Long): Double?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrder(order: OrderEntity)

    @Update
    suspend fun updateOrder(order: OrderEntity)

    @Query("UPDATE orders SET isSynced = 1 WHERE id = :id")
    suspend fun markSynced(id: String)

    @Query("UPDATE orders SET status = :status WHERE id = :id")
    suspend fun updateOrderStatus(id: String, status: String)
}
