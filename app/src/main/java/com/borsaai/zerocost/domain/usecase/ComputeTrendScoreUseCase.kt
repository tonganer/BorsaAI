package com.borsaai.zerocost.domain.usecase

import com.borsaai.zerocost.domain.indicator.EmaCalculator
import com.borsaai.zerocost.domain.indicator.RsiCalculator
import com.borsaai.zerocost.domain.indicator.MacdCalculator
import com.borsaai.zerocost.domain.model.TrendResult

/**
 * Determines trend direction using EMA50 / EMA200,
 * RSI14 and MACD histogram.
 *
 * NOTE:
 * - This use case only determines TREND direction.
 * - Final score (0–100) is calculated in a separate use case.
 */
class ComputeTrendScoreUseCase(
    private val emaCalculator: EmaCalculator = EmaCalculator(),
    private val rsiCalculator: RsiCalculator = RsiCalculator(),
    private val macdCalculator: MacdCalculator = MacdCalculator()
) {

    fun execute(closingPrices: List<Double>): TrendResult {
        require(closingPrices.size >= 200) {
            "Not enough price data to determine trend"
        }

        // EMA50 & EMA200
        val ema50 = emaCalculator.calculate(50, closingPrices).last()
        val ema200 = emaCalculator.calculate(200, closingPrices).last()

        // RSI14
        val rsi14 = rsiCalculator.calculate(prices = closingPrices).last()

        // MACD Histogram
        val macd = macdCalculator.calculate(closingPrices)
        val macdHistogram = macd.histogram.last()

        return when {
            ema50 > ema200 && rsi14 > 55 && macdHistogram > 0 ->
                TrendResult.Up

            ema50 < ema200 && rsi14 < 45 && macdHistogram < 0 ->
                TrendResult.Down

            else ->
                TrendResult.Sideways
        }
    }
}
