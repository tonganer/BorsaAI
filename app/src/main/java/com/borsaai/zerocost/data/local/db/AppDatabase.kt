package com.borsaai.zerocost.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.borsaai.zerocost.data.local.converter.Converters
import com.borsaai.zerocost.data.local.dao.SignalHistoryDao
import com.borsaai.zerocost.data.local.entity.SignalHistoryEntity

@Database(
    entities = [SignalHistoryEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {

    abstract fun signalHistoryDao(): SignalHistoryDao
}
