package com.budakattusante.domain.usecase

import com.budakattusante.data.repository.ProductRepository
import javax.inject.Inject

class CheckStockLimitUseCase @Inject constructor(
    private val productRepository: ProductRepository
) {
    suspend operator fun invoke(productId: String, requestedQty: Int): StockCheckResult {
        val product = productRepository.getProductById(productId)
            ?: return StockCheckResult.ProductNotFound

        return when {
            product.availableStock <= 0 -> StockCheckResult.SoldOut
            requestedQty > product.availableStock ->
                StockCheckResult.InsufficientStock(available = product.availableStock)
            else -> StockCheckResult.Available(product.availableStock)
        }
    }
}

sealed class StockCheckResult {
    data class Available(val remaining: Int) : StockCheckResult()
    data class InsufficientStock(val available: Int) : StockCheckResult()
    data object SoldOut : StockCheckResult()
    data object ProductNotFound : StockCheckResult()
}
