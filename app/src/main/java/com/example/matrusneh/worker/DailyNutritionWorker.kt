package com.example.matrusneh.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.matrusneh.notifications.NotificationHelper
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class DailyNutritionWorker @AssistedInject constructor(
    @Assisted private val appContext: Context,
    @Assisted private val workerParams: WorkerParameters,
) : CoroutineWorker(appContext, workerParams) {
    override suspend fun doWork(): Result {
        NotificationHelper.show(
            appContext,
            NOTIFICATION_ID,
            "Nutrition reminder",
            "Include ragi, greens, pulses, fruit, and dairy today for you and baby.",
        )
        return Result.success()
    }

    companion object {
        const val NOTIFICATION_ID = 701
        const val UNIQUE_NAME = "daily_nutrition"
    }
}
