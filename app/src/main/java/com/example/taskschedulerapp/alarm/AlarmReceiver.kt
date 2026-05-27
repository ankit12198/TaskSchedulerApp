package com.example.taskschedulerapp.alarm

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.taskschedulerapp.notification.NotificationHelper
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class AlarmReceiver : BroadcastReceiver() {

    @Inject
    lateinit var notificationHelper: NotificationHelper

    override fun onReceive(context: Context?, intent: Intent?) {
        val message = intent?.getStringExtra("EXTRA_MESSAGE") ?: return
        notificationHelper.showNotification(
            channelId = NotificationHelper.REMINDER_CHANNEL_ID,
            title = "Reminder",
            message = message,
            notificationId = 1
        )
    }
}
