package com.borsaai.zerocost.domain.usecase

import com.borsaai.zerocost.domain.indicator.EmaCalculator
import com.borsaai.zerocost.domain.indicator.RsiCalculator
import com.borsaai.zerocost.domain.indicator.MacdCalculator
import com.borsaai.zerocost.domain.model.ScoreResult

/**
 * Calculates final score (0–100) based on:
 * - EMA50 / EMA200
 * - RSI14
 * - MACD Histogram
 *
 * This use case does NOT determine trend direction.
 */
class ComputeFinalScoreUseCase(
    private val emaCalculator: EmaCalculator = EmaCalculator(),
    private val rsiCalculator: RsiCalculator = RsiCalculator(),
    private val macdCalculator: MacdCalculator = MacdCalculator()
) {

    fun execute(closingPrices: List<Double>): ScoreResult {
        require(closingPrices.size >= 200) {
            "Not enough price data to calculate final score"
        }

        // --- EMA SCORE ---
        val ema50 = emaCalculator.calculate(50, closingPrices).last()
        val ema200 = emaCalculator.calculate(200, closingPrices).last()
        val emaScore = when {
            ema50 > ema200 -> 1.0
            ema50 < ema200 -> -1.0
            else -> 0.0
        }

        // --- RSI SCORE ---
        val rsi14 = rsiCalculator.calculate(prices = closingPrices).last()
        val rsiScore = when {
            rsi14 > 55 -> 1.0
            rsi14 < 45 -> -1.0
            else -> 0.0
        }

        // --- MACD SCORE ---
        val macd = macdCalculator.calculate(closingPrices)
        val macdHistogram = macd.histogram.last()
        val macdScore = when {
            macdHistogram > 0 -> 1.0
            macdHistogram < 0 -> -1.0
            else -> 0.0
        }

        // --- WEIGHTED RAW SCORE ---
        val rawScore =
            (emaScore * 0.45) +
                    (rsiScore * 0.275) +
                    (macdScore * 0.275)

        // --- NORMALIZE TO 0–100 ---
        val finalScore = ((rawScore + 1) * 50).coerceIn(0.0, 100.0)

        return ScoreResult(
            score = finalScore.toInt(),
            emaScore = emaScore,
            rsiScore = rsiScore,
            macdScore = macdScore
        )
    }
}
