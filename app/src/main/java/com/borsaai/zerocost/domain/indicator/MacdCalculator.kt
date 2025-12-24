package com.borsaai.zerocost.domain.indicator

/**
 * MACD (Moving Average Convergence Divergence) calculator.
 *
 * fastPeriod: EMA fast period (default: 12)
 * slowPeriod: EMA slow period (default: 26)
 * signalPeriod: EMA signal period (default: 9)
 *
 * prices: closing prices ordered from oldest -> newest
 */
class MacdCalculator(
    private val emaCalculator: EmaCalculator = EmaCalculator()
) {

    data class MacdResult(
        val macdLine: List<Double>,
        val signalLine: List<Double>,
        val histogram: List<Double>
    )

    fun calculate(
        prices: List<Double>,
        fastPeriod: Int = 12,
        slowPeriod: Int = 26,
        signalPeriod: Int = 9
    ): MacdResult {

        require(prices.size >= slowPeriod + signalPeriod) {
            "Not enough price data to calculate MACD"
        }

        // Step 1: calculate EMAs
        val fastEma = emaCalculator.calculate(fastPeriod, prices)
        val slowEma = emaCalculator.calculate(slowPeriod, prices)

        // Align EMA lists (slow EMA starts later)
        val diff = fastEma.size - slowEma.size
        require(diff >= 0) { "Fast EMA must be longer than slow EMA" }

        val alignedFastEma = fastEma.drop(diff)


        // Step 2: MACD line = fast EMA - slow EMA
        val macdLine = alignedFastEma.zip(slowEma) { fast, slow ->
            fast - slow
        }

        // Step 3: Signal line (EMA of MACD line)
        val signalLine = emaCalculator.calculate(signalPeriod, macdLine)

        // Step 4: Histogram = MACD - Signal
        val histogramOffset = macdLine.size - signalLine.size
        val alignedMacdForHistogram = macdLine.drop(histogramOffset)

        val histogram = alignedMacdForHistogram.zip(signalLine) { macd, signal ->
            macd - signal
        }

        return MacdResult(
            macdLine = macdLine,
            signalLine = signalLine,
            histogram = histogram
        )
    }
}
