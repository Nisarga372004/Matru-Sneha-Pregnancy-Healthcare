package com.example.matrusneh.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.matrusneh.data.local.entity.KickEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface KickDao {
    @Insert
    suspend fun insert(kick: KickEntity): Long

    @Query("DELETE FROM kicks WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query(
        "SELECT * FROM kicks WHERE timestampMillis >= :start AND timestampMillis < :end ORDER BY timestampMillis ASC",
    )
    fun kicksBetween(start: Long, end: Long): Flow<List<KickEntity>>

    @Query(
        "SELECT COUNT(*) FROM kicks WHERE timestampMillis >= :start AND timestampMillis < :end",
    )
    fun countBetween(start: Long, end: Long): Flow<Int>

    @Query("SELECT * FROM kicks WHERE timestampMillis >= :since ORDER BY timestampMillis DESC")
    fun kicksSince(since: Long): Flow<List<KickEntity>>
}
