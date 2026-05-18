package com.example.matrusneh.data.repository

import com.example.matrusneh.data.local.dao.SymptomDao
import com.example.matrusneh.data.local.entity.SymptomEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SymptomRepository @Inject constructor(
    private val symptomDao: SymptomDao,
) {
    fun recentSymptoms(limit: Int = 20): Flow<List<SymptomEntity>> = symptomDao.recent(limit)

    suspend fun logSymptom(symptomKey: String, atMillis: Long = System.currentTimeMillis()) {
        symptomDao.insert(SymptomEntity(symptomKey = symptomKey, reportedAtMillis = atMillis))
    }
}
