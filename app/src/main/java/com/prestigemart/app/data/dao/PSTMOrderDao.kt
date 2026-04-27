package com.prestigemart.app.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.prestigemart.app.data.entity.PSTMOrderEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface OrderDao {

    @Query("SELECT * FROM orders")
    fun observeAll(): Flow<List<PSTMOrderEntity>>

    @Query("SELECT * FROM orders")
    suspend fun getAll(): List<PSTMOrderEntity>

    @Query("SELECT * FROM orders WHERE order_number = :orderNumber")
    fun observeByNumber(orderNumber: String): Flow<PSTMOrderEntity?>

    @Query("SELECT * FROM orders WHERE order_number = :orderNumber")
    suspend fun getByNumber(orderNumber: String): PSTMOrderEntity?

    @Insert
    suspend fun save(orderEntity: PSTMOrderEntity): Long

    /*
    @Query("DELETE FROM orders WHERE order_number = :orderNumber")
    suspend fun deleteByNumber(orderNumber: String)
    */
}