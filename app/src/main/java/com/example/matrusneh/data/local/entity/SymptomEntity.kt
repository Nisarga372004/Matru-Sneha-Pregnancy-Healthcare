package com.example.matrusneh.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "symptoms_log")
data class SymptomEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val symptomKey: String,
    val reportedAtMillis: Long,
)
