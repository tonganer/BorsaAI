package com.borsaai.zerocost.domain.usecase

import com.borsaai.zerocost.domain.model.TrendResult
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ComputeTrendAndScoreUseCaseTest {

    @Test
    fun `upward price trend produces UP trend and high score`() {
        // Strong and consistent upward trend
        val prices = (1..250).map { it.toDouble() * it }


        val trendUseCase = ComputeTrendScoreUseCase()
        val scoreUseCase = ComputeFinalScoreUseCase()

        val trendResult = trendUseCase.execute(prices)
        val scoreResult = scoreUseCase.execute(prices)

        assertEquals(
            "Trend should be UP for strong upward prices",
            TrendResult.Up,
            trendResult
        )

        assertTrue(
            "Final score should be high for strong upward trend",
            scoreResult.score >= 70
        )
    }
}
