package com.prestigemart.app.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.prestigemart.app.data.dao.CartItemDao
import com.prestigemart.app.data.dao.OrderDao
import com.prestigemart.app.data.database.converter.Converters
import com.prestigemart.app.data.entity.PSTMCartItemEntity
import com.prestigemart.app.data.entity.PSTMOrderEntity

@Database(
    entities = [PSTMCartItemEntity::class, PSTMOrderEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class PSTMDatabase : RoomDatabase() {

    abstract fun cartItemDao(): CartItemDao

    abstract fun orderDao(): OrderDao
}