package com.budakattusante.di

import com.budakattusante.data.local.dao.FamilyDao
import com.budakattusante.data.local.dao.OrderDao
import com.budakattusante.data.local.dao.ProductDao
import com.budakattusante.data.local.dao.SupplyLogDao
import com.budakattusante.data.remote.FirestoreRepository
import com.budakattusante.data.repository.FamilyRepository
import com.budakattusante.data.repository.OrderRepository
import com.budakattusante.data.repository.ProductRepository
import com.google.firebase.firestore.FirebaseFirestore
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideFirestoreRepository(
        firestore: FirebaseFirestore
    ): FirestoreRepository = FirestoreRepository(firestore)

    @Provides
    @Singleton
    fun provideProductRepository(
        productDao: ProductDao,
        firestoreRepository: FirestoreRepository
    ): ProductRepository = ProductRepository(productDao, firestoreRepository)

    @Provides
    @Singleton
    fun provideOrderRepository(
        orderDao: OrderDao,
        productDao: ProductDao,
        firestoreRepository: FirestoreRepository
    ): OrderRepository = OrderRepository(orderDao, productDao, firestoreRepository)

    @Provides
    @Singleton
    fun provideFamilyRepository(
        familyDao: FamilyDao,
        firestoreRepository: FirestoreRepository
    ): FamilyRepository = FamilyRepository(familyDao, firestoreRepository)
}
