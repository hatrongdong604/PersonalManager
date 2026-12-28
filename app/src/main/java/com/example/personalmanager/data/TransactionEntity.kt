package com.example.personalmanager.data

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "transactions",
    indices = [
        Index(value = ["date"]),
        Index(value = ["type"]),
        Index(value = ["category"])
    ]
)
data class TransactionEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val amount: Double,
    val type: String,
    val category: String,
    val linkedTaskId: Int? = null,
    val note: String = "",
    val date: Long = System.currentTimeMillis()
)

data class CategorySum(
    val category: String,
    val total: Double
)