package com.borsaai.zerocost.worker

import android.content.Context
import androidx.work.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.NetworkType
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit
import androidx.work.OneTimeWorkRequestBuilder


object WorkScheduler {

    private const val COMPUTE_INDICATORS_WORK = "compute_indicators_work"

    fun scheduleIndicatorComputation(context: Context) {
        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.NOT_REQUIRED)
            .setRequiresBatteryNotLow(true)
            .build()

        val workRequest =
            PeriodicWorkRequestBuilder<ComputeIndicatorsWorker>(
                15,
                TimeUnit.MINUTES
            )
                .setConstraints(constraints)
                .build()

        WorkManager.getInstance(context)
            .enqueueUniquePeriodicWork(
                COMPUTE_INDICATORS_WORK,
                ExistingPeriodicWorkPolicy.KEEP,
                workRequest
            )
    }
    fun runNow(context: Context) {
        val request = OneTimeWorkRequestBuilder<ComputeIndicatorsWorker>().build()
        WorkManager.getInstance(context).enqueue(request)
    }
}


