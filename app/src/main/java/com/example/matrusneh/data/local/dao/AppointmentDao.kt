package com.example.matrusneh.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.matrusneh.data.local.entity.AppointmentEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AppointmentDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(appointment: AppointmentEntity)

    @Query("SELECT * FROM appointments WHERE id = 1 LIMIT 1")
    fun observeNext(): Flow<AppointmentEntity?>

    @Query("SELECT * FROM appointments WHERE id = 1 LIMIT 1")
    suspend fun getNext(): AppointmentEntity?

    @Query("DELETE FROM appointments WHERE id = 1")
    suspend fun clear()
}
