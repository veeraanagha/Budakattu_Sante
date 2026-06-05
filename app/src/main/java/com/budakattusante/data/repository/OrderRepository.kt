package com.budakattusante.data.repository

import com.budakattusante.data.local.dao.OrderDao
import com.budakattusante.data.local.dao.ProductDao
import com.budakattusante.data.local.entity.OrderEntity
import com.budakattusante.data.remote.FirestoreRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class OrderRepository @Inject constructor(
    private val orderDao: OrderDao,
    private val productDao: ProductDao,
    private val firestoreRepository: FirestoreRepository
) {
    fun getOrdersByBuyer(buyerId: String): Flow<List<OrderEntity>> =
        orderDao.getOrdersByBuyer(buyerId)

    fun getOrdersByCooperative(cooperativeId: String): Flow<List<OrderEntity>> =
        orderDao.getOrdersByCooperative(cooperativeId)

    fun getActiveOrders(buyerId: String): Flow<List<OrderEntity>> =
        orderDao.getActiveOrders(buyerId)

    suspend fun getOrderById(id: String): OrderEntity? =
        orderDao.getOrderById(id)

    suspend fun getActiveOrderCount(cooperativeId: String): Int =
        orderDao.getActiveOrderCount(cooperativeId)

    suspend fun getMonthlyEarnings(cooperativeId: String, startOfMonth: Long): Double =
        orderDao.getMonthlyEarnings(cooperativeId, startOfMonth) ?: 0.0

    suspend fun placeOrder(order: OrderEntity): Boolean {
        // Atomically decrement stock and insert order
        val decremented = productDao.decrementStock(order.productId, order.quantity)
        if (decremented > 0) {
            orderDao.insertOrder(order)
            return true
        }
        return false
    }

    suspend fun updateOrderStatus(orderId: String, status: String) {
        orderDao.updateOrderStatus(orderId, status)
    }

    suspend fun updateOrder(order: OrderEntity) {
        orderDao.updateOrder(order)
    }
}
