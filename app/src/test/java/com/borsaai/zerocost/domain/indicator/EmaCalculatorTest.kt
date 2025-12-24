package com.borsaai.zerocost.domain.indicator

import org.junit.Assert.assertEquals
import org.junit.Test

class EmaCalculatorTest {

    @Test
    fun `EMA calculation returns expected last value`() {
        val prices = listOf(
            10.0, 11.0, 12.0, 13.0, 14.0,
            15.0, 16.0, 17.0, 18.0, 19.0
        )

        val calculator = EmaCalculator()

        // period = 5
        val emaValues = calculator.calculate(period = 5, prices = prices)
        val lastEma = emaValues.last()

        // Expected value is approximate
        assertEquals(17.0, lastEma, 0.5)
    }
}
