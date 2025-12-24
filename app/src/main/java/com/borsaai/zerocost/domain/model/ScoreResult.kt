package com.borsaai.zerocost.domain.model

data class ScoreResult(
    val score: Int,
    val emaScore: Double,
    val rsiScore: Double,
    val macdScore: Double
)

