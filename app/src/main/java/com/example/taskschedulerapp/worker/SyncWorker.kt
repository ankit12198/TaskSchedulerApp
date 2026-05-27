package com.example.taskschedulerapp.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.taskschedulerapp.notification.NotificationHelper
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.delay

@HiltWorker
class SyncWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted workerParams: WorkerParameters,
    private val notificationHelper: NotificationHelper
) : CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result {
        // Simulate data sync
        delay(3000)

        notificationHelper.showNotification(
            channelId = NotificationHelper.SYNC_CHANNEL_ID,
            title = "Data Sync",
            message = "Background data sync completed successfully.",
            notificationId = 2
        )

        return Result.success()
    }
}
