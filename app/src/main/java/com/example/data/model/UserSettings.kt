package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_settings")
data class UserSettings(
    @PrimaryKey
    val id: Int = 1,
    val dailyGoalPkr: Double = 500.0,
    val currentBalancePkr: Double = 650.0,
    val totalLifetimeEarningsPkr: Double = 4250.0,
    val totalDepositedPkr: Double = 1500.0,
    val activeDailyPackageId: String = "TIER_STARTER_500",
    val activeOfferwallPackageId: String = "OFFERWALL_NONE",
    val dailyAdsWatchedToday: Int = 4,
    val dailyStreak: Int = 4,
    val multiplier: Double = 1.5,
    val multiplierExpiresAt: Long = 0L,
    val currencySymbol: String = "PKR",
    val defaultBankAccountId: Long = 1L,
    val securityVerificationPassed: Boolean = true,
    val antiFraudAuditScore: Int = 100,
    val isOwnerAdminMode: Boolean = false // Toggle between User View and Owner Admin Portal
)
