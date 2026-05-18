package com.example.matrusneh.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.matrusneh.data.local.dao.AppointmentDao
import com.example.matrusneh.data.local.dao.KickDao
import com.example.matrusneh.data.local.dao.SymptomDao
import com.example.matrusneh.data.local.dao.UserProfileDao
import com.example.matrusneh.data.local.entity.AppointmentEntity
import com.example.matrusneh.data.local.entity.KickEntity
import com.example.matrusneh.data.local.entity.SymptomEntity
import com.example.matrusneh.data.local.entity.UserProfileEntity

@Database(
    entities = [
        KickEntity::class,
        AppointmentEntity::class,
        UserProfileEntity::class,
        SymptomEntity::class,
    ],
    version = 1,
    exportSchema = false,
)
abstract class MatruSnehDatabase : RoomDatabase() {
    abstract fun kickDao(): KickDao
    abstract fun appointmentDao(): AppointmentDao
    abstract fun userProfileDao(): UserProfileDao
    abstract fun symptomDao(): SymptomDao
}
