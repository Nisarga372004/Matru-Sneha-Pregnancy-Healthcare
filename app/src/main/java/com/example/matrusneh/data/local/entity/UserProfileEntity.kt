package com.example.matrusneh.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_profile")
data class UserProfileEntity(
    @PrimaryKey val id: Int = 1,
    val displayName: String = "",
    /** Last menstrual period start date in millis */
    val lmpDateMillis: Long? = null,
)
