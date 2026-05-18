package com.example.matrusneh.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.matrusneh.data.local.entity.SymptomEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SymptomDao {
    @Insert
    suspend fun insert(entry: SymptomEntity): Long

    @Query("SELECT * FROM symptoms_log ORDER BY reportedAtMillis DESC LIMIT :limit")
    fun recent(limit: Int): Flow<List<SymptomEntity>>
}
