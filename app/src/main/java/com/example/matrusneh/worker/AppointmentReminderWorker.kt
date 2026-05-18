package com.example.matrusneh.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.matrusneh.notifications.NotificationHelper
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class AppointmentReminderWorker @AssistedInject constructor(
    @Assisted private val appContext: Context,
    @Assisted private val workerParams: WorkerParameters,
) : CoroutineWorker(appContext, workerParams) {
    override suspend fun doWork(): Result {
        val appt = workerParams.inputData.getLong(KEY_APPOINTMENT_MILLIS, 0L)
        NotificationHelper.show(
            appContext,
            NOTIFICATION_ID,
            "Visit tomorrow",
            "Your doctor appointment is coming up. Rest well and carry your card.",
        )
        // Extra context if appointment timestamp present
        if (appt == 0L) {
            return Result.success()
        }
        return Result.success()
    }

    companion object {
        const val KEY_APPOINTMENT_MILLIS = "appointment_millis"
        const val NOTIFICATION_ID = 703
        const val UNIQUE_NAME = "appointment_day_before"
    }
}
