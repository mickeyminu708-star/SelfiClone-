package com.selficlone.app

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build

class SelfiCloneApp : Application() {

    companion object {
        const val CHANNEL_DRIVING = "driving_mode"
        const val CHANNEL_CLONE = "clone_activity"
    }

    override fun onCreate() {
        super.onCreate()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val manager = getSystemService(NotificationManager::class.java)

            manager.createNotificationChannel(
                NotificationChannel(CHANNEL_DRIVING, "Driving Mode", NotificationManager.IMPORTANCE_LOW)
            )
            manager.createNotificationChannel(
                NotificationChannel(CHANNEL_CLONE, "Clone Activity", NotificationManager.IMPORTANCE_HIGH)
            )
        }
    }
}
