package com.example.matrusneh.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.matrusneh.notifications.NotificationHelper
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class KickReminderWorker @AssistedInject constructor(
    @Assisted private val appContext: Context,
    @Assisted private val workerParams: WorkerParameters,
) : CoroutineWorker(appContext, workerParams) {
    override suspend fun doWork(): Result {
        NotificationHelper.show(
            appContext,
            NOTIFICATION_ID,
            "Baby movement check",
            "Take a quiet moment to notice kicks and record them in the app.",
        )
        return Result.success()
    }

    companion object {
        const val NOTIFICATION_ID = 702
        const val UNIQUE_NAME = "kick_evening"
    }
}
