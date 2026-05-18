package com.example.matrusneh.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "appointments")
data class AppointmentEntity(
    @PrimaryKey val id: Int = 1,
    val appointmentDateMillis: Long,
    val title: String = "Doctor visit",
)
