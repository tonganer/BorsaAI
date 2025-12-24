package com.borsaai.zerocost.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.borsaai.zerocost.data.local.entity.SignalHistoryEntity

@Dao
interface SignalHistoryDao {

    @Insert
    suspend fun insert(entity: SignalHistoryEntity)

    @Query("SELECT * FROM signal_history WHERE symbol = :symbol ORDER BY timestamp DESC")
    suspend fun getHistory(symbol: String): List<SignalHistoryEntity>
}
