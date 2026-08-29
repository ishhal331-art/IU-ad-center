package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "ad_engagements")
data class AdEngagement(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val adTitle: String,
    val sponsorName: String,
    val adType: String, // "REWARDED_VIDEO", "SPONSOR_SURVEY", "OFFERWALL", "MILESTONE_BONUS", "RAPID_IMPRESSION"
    val rewardAmount: Double,
    val ecpmRate: Double,
    val durationSeconds: Int,
    val timestamp: Long = System.currentTimeMillis(),
    val status: String = "CLAIMED",
    val multiplierApplied: Double = 1.0
)
