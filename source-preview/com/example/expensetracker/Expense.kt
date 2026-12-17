package com.example.expensetracker

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "expense_table")
data class Expense(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val amount: Double,
    val reason: String,
    val bankAccount: String = "SBI",
    val category: String = "Other",
    val description: String = "", // NEW: Optional description field
    val timestamp: Long = System.currentTimeMillis()
)
