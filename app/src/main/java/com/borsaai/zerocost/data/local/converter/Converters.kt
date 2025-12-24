package com.borsaai.zerocost.data.local.converter

import androidx.room.TypeConverter
import com.borsaai.zerocost.domain.model.TrendResult

class Converters {

    @TypeConverter
    fun fromTrendResult(value: TrendResult): String {
        return value.name
    }

    @TypeConverter
    fun toTrendResult(value: String): TrendResult {
        return TrendResult.valueOf(value)
    }
}
