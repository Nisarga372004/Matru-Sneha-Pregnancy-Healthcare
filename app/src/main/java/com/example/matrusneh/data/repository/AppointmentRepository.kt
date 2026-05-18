package com.example.matrusneh.data.repository

import com.example.matrusneh.data.local.dao.AppointmentDao
import com.example.matrusneh.data.local.entity.AppointmentEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppointmentRepository @Inject constructor(
    private val appointmentDao: AppointmentDao,
) {
    fun observeNext(): Flow<AppointmentEntity?> = appointmentDao.observeNext()

    suspend fun getNext(): AppointmentEntity? = appointmentDao.getNext()

    suspend fun saveNextAppointment(dateMillis: Long, title: String = "Doctor visit") {
        appointmentDao.upsert(
            AppointmentEntity(
                id = 1,
                appointmentDateMillis = dateMillis,
                title = title,
            ),
        )
    }

    suspend fun clear() {
        appointmentDao.clear()
    }
}
