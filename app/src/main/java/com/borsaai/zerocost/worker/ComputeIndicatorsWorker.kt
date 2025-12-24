package com.borsaai.zerocost.worker

import android.content.Context
import android.util.Log
import androidx.room.Room
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import androidx.work.ListenableWorker
import androidx.work.ListenableWorker.Result as WorkResult
import com.borsaai.zerocost.data.local.db.AppDatabase
import com.borsaai.zerocost.data.local.entity.SignalHistoryEntity
import com.borsaai.zerocost.data.repository.MarketDataRepositoryImpl
import com.borsaai.zerocost.domain.usecase.ComputeFinalScoreUseCase
import com.borsaai.zerocost.domain.usecase.ComputeTrendScoreUseCase


class ComputeIndicatorsWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): ListenableWorker.Result {

        Log.d("BIST_WORKER", "doWork() STARTED")

        val repository = MarketDataRepositoryImpl()
        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "borsa_ai.db"
        ).build()

        val candles = repository.getBistDailyCandles("ASELS")
        android.util.Log.d(
            "BIST_WORKER",
            "ASELS candles size = ${candles.size}"
        )

        val prices = candles.map { it.close }

        val trendUseCase = ComputeTrendScoreUseCase()
        val scoreUseCase = ComputeFinalScoreUseCase()

        val trendResult = trendUseCase.execute(prices)
        val scoreResult = scoreUseCase.execute(prices)

        val entity = SignalHistoryEntity(
            symbol = "ASELS",
            trend = trendResult,
            score = scoreResult.score,
            timestamp = System.currentTimeMillis()
        )
        db.signalHistoryDao().insert(entity)

        return if (scoreResult.score in 0..100) {
            WorkResult.success()
        } else {
            WorkResult.failure()
        }
    }
}
