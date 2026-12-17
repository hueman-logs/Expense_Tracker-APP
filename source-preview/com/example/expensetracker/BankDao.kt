package com.example.expensetracker

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface BankDao {
    @Insert
    suspend fun insertBank(bank: Bank)

    @Query("SELECT * FROM bank_table")
    fun getAllBanks(): Flow<List<Bank>>

    @Query("SELECT COUNT(*) FROM bank_table")
    suspend fun getBankCount(): Int

    @androidx.room.Delete
    suspend fun deleteBank(bank: Bank)
}
