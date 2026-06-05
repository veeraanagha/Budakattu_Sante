package com.budakattusante.data.repository

import com.budakattusante.data.local.dao.ProductDao
import com.budakattusante.data.local.entity.ProductEntity
import com.budakattusante.data.remote.FirestoreRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ProductRepository @Inject constructor(
    private val productDao: ProductDao,
    private val firestoreRepository: FirestoreRepository
) {
    fun getAllProducts(): Flow<List<ProductEntity>> = productDao.getAllProducts()

    fun getProductsByCategory(category: String): Flow<List<ProductEntity>> =
        productDao.getProductsByCategory(category)

    fun getProductsByCooperative(cooperativeId: String): Flow<List<ProductEntity>> =
        productDao.getProductsByCooperative(cooperativeId)

    fun searchProducts(query: String): Flow<List<ProductEntity>> =
        productDao.searchProducts(query)

    suspend fun getProductById(id: String): ProductEntity? =
        productDao.getProductById(id)

    suspend fun insertProduct(product: ProductEntity) {
        productDao.insertProduct(product)
    }

    suspend fun updateProduct(product: ProductEntity) {
        productDao.updateProduct(product)
    }

    suspend fun deleteProduct(product: ProductEntity) {
        productDao.deleteProduct(product)
    }

    suspend fun decrementStock(productId: String, quantity: Int): Boolean {
        return productDao.decrementStock(productId, quantity) > 0
    }

    suspend fun getProductCount(cooperativeId: String): Int =
        productDao.getProductCount(cooperativeId)

    suspend fun refreshFromCloud() {
        try {
            val cloudProducts = firestoreRepository.fetchProducts()
            productDao.insertProducts(cloudProducts.map { it.copy(isSynced = true) })
        } catch (_: Exception) {
            // Offline — use local data
        }
    }
}
