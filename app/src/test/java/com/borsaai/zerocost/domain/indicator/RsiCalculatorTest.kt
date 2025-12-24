package com.borsaai.zerocost.domain.indicator

import org.junit.Assert.assertTrue
import org.junit.Test

class RsiCalculatorTest {

    @Test
    fun `RSI calculation returns value between 0 and 100`() {
        // Upward trending prices
        val prices = listOf(
            10.0, 11.0, 12.0, 13.0, 14.0,
            15.0, 16.0, 17.0, 18.0, 19.0,
            20.0, 21.0, 22.0, 23.0, 24.0
        )

        val calculator = RsiCalculator()

        val rsiValues = calculator.calculate(prices = prices)
        val lastRsi = rsiValues.last()

        assertTrue(lastRsi in 0.0..100.0)
        assertTrue("RSI should be bullish (>50)", lastRsi > 50)
    }
}
