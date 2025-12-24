package com.borsaai.zerocost.domain.indicator

/**
 * Exponential Moving Average (EMA) calculator.
 *
 * period: EMA period (e.g. 50, 200)
 * prices: closing prices ordered from oldest -> newest
 */
class EmaCalculator {

    fun calculate(period: Int, prices: List<Double>): List<Double> {
        require(period > 0) { "EMA period must be greater than zero" }
        require(prices.size >= period) { "Not enough price data to calculate EMA" }

        val emaValues = mutableListOf<Double>()
        val multiplier = 2.0 / (period + 1)

        // Step 1: start with SMA for the first EMA value
        val sma = prices.take(period).average()
        emaValues.add(sma)

        // Step 2: calculate EMA values
        for (i in period until prices.size) {
            val previousEma = emaValues.last()
            val price = prices[i]
            val ema = (price - previousEma) * multiplier + previousEma
            emaValues.add(ema)
        }

        return emaValues
    }
}
