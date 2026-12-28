package com.example.personalmanager.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface TransactionDao {
    @Query("SELECT * FROM transactions ORDER BY date DESC")
    fun observeAll(): Flow<List<TransactionEntity>>

    @Query("SELECT COALESCE(SUM(amount), 0.0) FROM transactions WHERE type = 'INCOME'")
    fun observeTotalIncome(): Flow<Double>

    @Query("SELECT COALESCE(SUM(amount), 0.0) FROM transactions WHERE type = 'EXPENSE'")
    fun observeTotalExpense(): Flow<Double>

    @Query(
        """
        SELECT category, COALESCE(SUM(amount), 0.0) AS total
        FROM transactions
        WHERE type = 'EXPENSE'
        GROUP BY category
        ORDER BY total DESC
        """
    )
    fun observeExpenseByCategory(): Flow<List<CategorySum>>

    @Insert
    suspend fun insert(item: TransactionEntity): Long

    @Insert
    suspend fun insertAll(items: List<TransactionEntity>)

    @Delete
    suspend fun delete(item: TransactionEntity)
}