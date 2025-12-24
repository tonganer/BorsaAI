package com.borsaai.zerocost.domain.indicator

/**
 * Relative Strength Index (RSI) calculator.
 *
 * period: RSI period (default: 14)
 * prices: closing prices ordered from oldest -> newest
 */
class RsiCalculator {

    fun calculate(period: Int = 14, prices: List<Double>): List<Double> {
        require(period > 0) { "RSI period must be greater than zero" }
        require(prices.size > period) { "Not enough price data to calculate RSI" }

        val rsiValues = mutableListOf<Double>()

        var gains = 0.0
        var losses = 0.0

        // Step 1: initial average gain/loss
        for (i in 1..period) {
            val delta = prices[i] - prices[i - 1]
            if (delta >= 0) gains += delta else losses -= delta
        }

        var averageGain = gains / period
        var averageLoss = losses / period

        // Step 2: calculate first RSI
        val rs = if (averageLoss == 0.0) Double.POSITIVE_INFINITY else averageGain / averageLoss
        rsiValues.add(100 - (100 / (1 + rs)))

        // Step 3: calculate remaining RSI values
        for (i in period + 1 until prices.size) {
            val delta = prices[i] - prices[i - 1]
            val gain = if (delta > 0) delta else 0.0
            val loss = if (delta < 0) -delta else 0.0

            averageGain = ((averageGain * (period - 1)) + gain) / period
            averageLoss = ((averageLoss * (period - 1)) + loss) / period

            val rsNext =
                if (averageLoss == 0.0) Double.POSITIVE_INFINITY
                else averageGain / averageLoss

            val rsi = 100 - (100 / (1 + rsNext))
            rsiValues.add(rsi)
        }

        return rsiValues
    }
}
