package com.example.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.model.AdEngagement
import kotlinx.coroutines.flow.Flow

@Dao
interface AdEngagementDao {
    @Query("SELECT * FROM ad_engagements ORDER BY timestamp DESC")
    fun getAllEngagements(): Flow<List<AdEngagement>>

    @Query("SELECT * FROM ad_engagements WHERE timestamp >= :startOfDayTimestamp ORDER BY timestamp DESC")
    fun getTodayEngagements(startOfDayTimestamp: Long): Flow<List<AdEngagement>>

    @Query("SELECT SUM(rewardAmount) FROM ad_engagements WHERE timestamp >= :startOfDayTimestamp")
    fun getTodayTotalEarnings(startOfDayTimestamp: Long): Flow<Double?>

    @Query("SELECT COUNT(*) FROM ad_engagements WHERE timestamp >= :startOfDayTimestamp")
    fun getTodayAdCount(startOfDayTimestamp: Long): Flow<Int>

    @Query("SELECT AVG(ecpmRate) FROM ad_engagements WHERE timestamp >= :startOfDayTimestamp")
    fun getTodayAvgEcpm(startOfDayTimestamp: Long): Flow<Double?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEngagement(engagement: AdEngagement): Long

    @Query("DELETE FROM ad_engagements")
    suspend fun clearAll()
}
