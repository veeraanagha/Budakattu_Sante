package com.budakattusante.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.budakattusante.data.local.dao.FamilyDao
import com.budakattusante.data.local.dao.OrderDao
import com.budakattusante.data.local.dao.ProductDao
import com.budakattusante.data.local.dao.SupplyLogDao
import com.budakattusante.data.local.entity.FamilyEntity
import com.budakattusante.data.local.entity.OrderEntity
import com.budakattusante.data.local.entity.ProductEntity
import com.budakattusante.data.local.entity.SupplyLogEntity

@Database(
    entities = [
        ProductEntity::class,
        OrderEntity::class,
        FamilyEntity::class,
        SupplyLogEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao
    abstract fun orderDao(): OrderDao
    abstract fun familyDao(): FamilyDao
    abstract fun supplyLogDao(): SupplyLogDao
}
