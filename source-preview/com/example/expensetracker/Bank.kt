package com.example.expensetracker

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bank_table")
data class Bank(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String
)
