package com.prestigemart.app.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cart_items")
data class PSTMCartItemEntity(
    @PrimaryKey val id: Int,
    val quantity: Int,
)