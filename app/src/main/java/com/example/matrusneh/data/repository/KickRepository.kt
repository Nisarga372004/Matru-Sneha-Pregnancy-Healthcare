package com.example.matrusneh.data.repository

import com.example.matrusneh.data.local.dao.KickDao
import com.example.matrusneh.data.local.entity.KickEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.Calendar
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class KickRepository @Inject constructor(
    private val kickDao: KickDao,
) {
    suspend fun recordKick(timestampMillis: Long): Long {
        val entity = KickEntity(timestampMillis = timestampMillis)
        return kickDao.insert(entity)
    }

    fun todayKickCount(): Flow<Int> {
        val (start, end) = dayBounds(System.currentTimeMillis())
        return kickDao.countBetween(start, end)
    }

    fun kicksTodayFlow(): Flow<List<KickEntity>> {
        val (start, end) = dayBounds(System.currentTimeMillis())
        return kickDao.kicksBetween(start, end)
    }

    /** Hour buckets 0–23 for kicks logged in the last 7 days */
    fun kicksPerHourLastWeekFlow(): Flow<List<Int>> {
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, -7)
        cal.set(Calendar.HOUR_OF_DAY, 0)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        val since = cal.timeInMillis
        return kickDao.kicksSince(since).map { list ->
            val buckets = IntArray(24)
            for (k in list) {
                val c = Calendar.getInstance().apply { timeInMillis = k.timestampMillis }
                val h = c.get(Calendar.HOUR_OF_DAY)
                buckets[h]++
            }
            buckets.toList()
        }
    }

    private fun dayBounds(millis: Long): Pair<Long, Long> {
        val c = Calendar.getInstance().apply { timeInMillis = millis }
        c.set(Calendar.HOUR_OF_DAY, 0)
        c.set(Calendar.MINUTE, 0)
        c.set(Calendar.SECOND, 0)
        c.set(Calendar.MILLISECOND, 0)
        val start = c.timeInMillis
        c.add(Calendar.DAY_OF_MONTH, 1)
        val end = c.timeInMillis
        return start to end
    }
}
