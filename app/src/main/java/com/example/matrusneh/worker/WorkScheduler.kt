package com.example.matrusneh.worker

import android.content.Context
import androidx.work.BackoffPolicy
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.workDataOf
import dagger.hilt.android.qualifiers.ApplicationContext
import java.util.Calendar
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class WorkScheduler @Inject constructor(
    @ApplicationContext private val context: Context,
) {
    private val wm get() = WorkManager.getInstance(context)

    fun schedulePeriodicCareReminders() {
        val nutrition = PeriodicWorkRequestBuilder<DailyNutritionWorker>(
            24,
            TimeUnit.HOURS,
        ).setBackoffCriteria(
            BackoffPolicy.LINEAR,
            15,
            TimeUnit.MINUTES,
        ).build()

        wm.enqueueUniquePeriodicWork(
            DailyNutritionWorker.UNIQUE_NAME,
            ExistingPeriodicWorkPolicy.KEEP,
            nutrition,
        )

        val kick = PeriodicWorkRequestBuilder<KickReminderWorker>(
            24,
            TimeUnit.HOURS,
        ).setBackoffCriteria(
            BackoffPolicy.LINEAR,
            15,
            TimeUnit.MINUTES,
        ).build()

        wm.enqueueUniquePeriodicWork(
            KickReminderWorker.UNIQUE_NAME,
            ExistingPeriodicWorkPolicy.KEEP,
            kick,
        )
    }

    /** Reminder at 09:00 local time one calendar day before the appointment date. */
    fun scheduleAppointmentDayBefore(appointmentMillis: Long) {
        wm.cancelUniqueWork(AppointmentReminderWorker.UNIQUE_NAME)
        val trigger = dayBeforeAtNine(appointmentMillis)
        val delay = trigger - System.currentTimeMillis()
        if (delay <= 0L) return

        val req = OneTimeWorkRequestBuilder<AppointmentReminderWorker>()
            .setInitialDelay(delay, TimeUnit.MILLISECONDS)
            .setInputData(
                workDataOf(AppointmentReminderWorker.KEY_APPOINTMENT_MILLIS to appointmentMillis),
            )
            .build()

        wm.enqueueUniqueWork(
            AppointmentReminderWorker.UNIQUE_NAME,
            ExistingWorkPolicy.REPLACE,
            req,
        )
    }

    fun cancelAppointmentReminder() {
        wm.cancelUniqueWork(AppointmentReminderWorker.UNIQUE_NAME)
    }

    private fun dayBeforeAtNine(appointmentMillis: Long): Long {
        val c = Calendar.getInstance().apply {
            timeInMillis = appointmentMillis
            add(Calendar.DAY_OF_MONTH, -1)
            set(Calendar.HOUR_OF_DAY, 9)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        return c.timeInMillis
    }
}
