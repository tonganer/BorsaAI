package com.borsaai.zerocost.data.remote.datasource.bist

import com.borsaai.zerocost.domain.model.Candle
import java.net.URL
import java.time.LocalDate
import java.time.format.DateTimeFormatter

/**
 * BIST daily price source using Stooq (free, no API key).
 *
 * Example:
 * https://stooq.com/q/d/l/?s=asels.tr&i=d
 */
class BistSource {

    private val dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")

    fun fetchDailyCandles(symbol: String): List<Candle> {
        val url = buildUrl(symbol)
        val csv = URL(url).readText()
        return parseCsv(csv)
    }

    private fun buildUrl(symbol: String): String {
        val normalized = symbol.lowercase()
        return "https://stooq.com/q/d/l/?s=$normalized.tr&i=d"
    }

    private fun parseCsv(csv: String): List<Candle> {
        return csv
            .lineSequence()
            .drop(1) // header
            .filter { it.isNotBlank() }
            .mapNotNull { line ->
                val parts = line.split(",")
                if (parts.size < 6) return@mapNotNull null

                try {
                    Candle(
                        date = LocalDate.parse(parts[0], dateFormatter),
                        open = parts[1].toDouble(),
                        high = parts[2].toDouble(),
                        low = parts[3].toDouble(),
                        close = parts[4].toDouble(),
                        volume = parts[5].toLong()
                    )
                } catch (e: Exception) {
                    null
                }
            }
            .toList()
    }
}
