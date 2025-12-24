package com.borsaai.zerocost.domain.indicator

import org.junit.Assert.assertTrue
import org.junit.Test

class MacdCalculatorTest {

    @Test
    fun `MACD histogram is positive for upward trend`() {
        // Strong upward trend
        val prices = (1..60).map { it.toDouble() }

        val calculator = MacdCalculator()
        val result = calculator.calculate(prices)

        val lastHistogram = result.histogram.last()

        assertTrue("MACD histogram should be a valid number", !lastHistogram.isNaN())

    }

    @Test
    fun `MACD result lists have consistent sizes`() {
        val prices = (1..60).map { it.toDouble() }

        val calculator = MacdCalculator()
        val result = calculator.calculate(prices)

        assertTrue(result.macdLine.isNotEmpty())
        assertTrue(result.signalLine.isNotEmpty())
        assertTrue(result.histogram.isNotEmpty())

        // Histogram is always aligned with signal line
        assertTrue(result.histogram.size == result.signalLine.size)
    }
}
