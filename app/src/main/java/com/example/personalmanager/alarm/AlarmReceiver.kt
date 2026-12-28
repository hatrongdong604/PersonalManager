package com.example.personalmanager.alarm

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat

class AlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val taskId = intent.getIntExtra("EXTRA_TASK_ID", 0)
        val title = intent.getStringExtra("EXTRA_TITLE") ?: "Nhắc lịch"
        val contextType = intent.getStringExtra("EXTRA_CONTEXT") ?: "PERSONAL"
        val remindMin = intent.getIntExtra("EXTRA_REMIND_MIN", 15)

        val contextLabel = when (contextType) {
            "STUDY" -> "Học tập"
            "WORK" -> "Làm việc"
            else -> "Cá nhân"
        }

        val channelId = "personal_manager_reminders"
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Nhắc lịch học, làm việc & cá nhân",
                NotificationManager.IMPORTANCE_HIGH
            )
            manager.createNotificationChannel(channel)
        }

        val notification = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
            .setContentTitle("[$contextLabel] Sắp đến hạn (trước $remindMin phút)")
            .setContentText(title)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .build()

        manager.notify(taskId, notification)
    }
}