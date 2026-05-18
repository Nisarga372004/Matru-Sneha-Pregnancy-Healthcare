package com.example.matrusneh.ui.appointment

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.matrusneh.data.repository.AppointmentRepository
import com.example.matrusneh.util.PregnancyCalculator
import com.example.matrusneh.worker.WorkScheduler
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AppointmentUi(
    val millis: Long?,
    val daysRemaining: Long?,
)

@HiltViewModel
class AppointmentViewModel @Inject constructor(
    private val appointmentRepository: AppointmentRepository,
    private val workScheduler: WorkScheduler,
) : ViewModel() {

    val ui = appointmentRepository.observeNext().map { entity ->
        val ms = entity?.appointmentDateMillis
        val days = ms?.let { PregnancyCalculator.daysUntil(it) }
        AppointmentUi(ms, days)
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        AppointmentUi(null, null),
    )

    fun saveAppointment(dateMillis: Long) {
        viewModelScope.launch {
            appointmentRepository.saveNextAppointment(dateMillis)
            workScheduler.scheduleAppointmentDayBefore(dateMillis)
        }
    }

    fun clearAppointment() {
        viewModelScope.launch {
            appointmentRepository.clear()
            workScheduler.cancelAppointmentReminder()
        }
    }
}
