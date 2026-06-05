package com.budakattusante.data.remote

import com.budakattusante.data.local.entity.OrderEntity
import com.budakattusante.data.local.entity.ProductEntity
import com.budakattusante.data.local.entity.SupplyLogEntity
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class FirestoreRepository @Inject constructor(
    private val firestore: FirebaseFirestore
) {
    companion object {
        const val PRODUCTS_COLLECTION = "products"
        const val ORDERS_COLLECTION = "orders"
        const val SUPPLY_LOGS_COLLECTION = "supply_logs"
        const val FAMILIES_COLLECTION = "tribal_families"
        const val MSP_PRICES_COLLECTION = "msp_prices"
    }

    suspend fun uploadProduct(product: ProductEntity) {
        firestore.collection(PRODUCTS_COLLECTION)
            .document(product.id)
            .set(product)
            .await()
    }

    suspend fun uploadOrder(order: OrderEntity) {
        firestore.collection(ORDERS_COLLECTION)
            .document(order.id)
            .set(order)
            .await()
    }

    suspend fun uploadSupplyLog(supplyLog: SupplyLogEntity) {
        firestore.collection(SUPPLY_LOGS_COLLECTION)
            .document(supplyLog.id)
            .set(supplyLog)
            .await()
    }

    suspend fun fetchProducts(): List<ProductEntity> {
        return try {
            firestore.collection(PRODUCTS_COLLECTION)
                .get()
                .await()
                .toObjects(ProductEntity::class.java)
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun fetchOrdersByBuyer(buyerId: String): List<OrderEntity> {
        return try {
            firestore.collection(ORDERS_COLLECTION)
                .whereEqualTo("buyerId", buyerId)
                .get()
                .await()
                .toObjects(OrderEntity::class.java)
        } catch (e: Exception) {
            emptyList()
        }
    }
}
