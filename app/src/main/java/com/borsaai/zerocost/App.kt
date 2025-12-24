package com.borsaai.zerocost

import android.app.Application
import com.borsaai.zerocost.worker.WorkScheduler

class App : Application() {

    override fun onCreate() {
        super.onCreate()

        // Schedule periodic indicator computation
        WorkScheduler.scheduleIndicatorComputation(this)

    }
}
