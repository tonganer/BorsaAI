package com.borsaai.zerocost.data.repository

import com.borsaai.zerocost.data.remote.datasource.bist.BistSource
import com.borsaai.zerocost.domain.model.Candle
import com.borsaai.zerocost.domain.repository.MarketDataRepository

class MarketDataRepositoryImpl(
    private val bistSource: BistSource = BistSource()
) : MarketDataRepository {

    override fun getBistDailyCandles(symbol: String): List<Candle> {
        return bistSource.fetchDailyCandles(symbol)
    }
}
