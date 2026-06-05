package com.budakattusante.di

import android.content.Context
import androidx.room.Room
import com.budakattusante.data.local.AppDatabase
import com.budakattusante.data.local.dao.FamilyDao
import com.budakattusante.data.local.dao.OrderDao
import com.budakattusante.data.local.dao.ProductDao
import com.budakattusante.data.local.dao.SupplyLogDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "budakattu_sante_db"
        ).build()
    }

    @Provides
    fun provideProductDao(database: AppDatabase): ProductDao = database.productDao()

    @Provides
    fun provideOrderDao(database: AppDatabase): OrderDao = database.orderDao()

    @Provides
    fun provideFamilyDao(database: AppDatabase): FamilyDao = database.familyDao()

    @Provides
    fun provideSupplyLogDao(database: AppDatabase): SupplyLogDao = database.supplyLogDao()
}
