package com.borsaai.zerocost.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.borsaai.zerocost.domain.model.TrendResult

@Entity(tableName = "signal_history")
data class SignalHistoryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val symbol: String,
    val trend: TrendResult,
    val score: Int,
    val timestamp: Long
)

