package com.jeiu.gymlog

import android.app.Application
import com.jeiu.gymlog.data.database.AppDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

class GymLogApplication : Application() {

    val applicationScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onCreate() {
        super.onCreate()
        // Pre-build Room DB off the main thread
        applicationScope.launch {
            AppDatabase.getInstance(this@GymLogApplication)
        }
    }
}
