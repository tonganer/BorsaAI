package com.borsaai.zerocost.domain.repository

import com.borsaai.zerocost.domain.model.Candle

interface MarketDataRepository {
    fun getBistDailyCandles(symbol: String): List<Candle>
}
