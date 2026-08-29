package com.example.data.repository

import com.example.data.dao.AdEngagementDao
import com.example.data.dao.BankAccountDao
import com.example.data.dao.PayoutTransactionDao
import com.example.data.dao.UserSettingsDao
import com.example.data.model.AdCampaign
import com.example.data.model.AdEngagement
import com.example.data.model.BankAccount
import com.example.data.model.OfferwallTask
import com.example.data.model.PackageCatalog
import com.example.data.model.PayoutTransaction
import com.example.data.model.UserSettings
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import java.util.Calendar
import java.util.UUID

class AdRewardsRepository(
    private val adEngagementDao: AdEngagementDao,
    private val bankAccountDao: BankAccountDao,
    private val payoutTransactionDao: PayoutTransactionDao,
    private val userSettingsDao: UserSettingsDao
) {
    val userSettings: Flow<UserSettings?> = userSettingsDao.getUserSettings()
    val allBankAccounts: Flow<List<BankAccount>> = bankAccountDao.getAllAccounts()
    val defaultBankAccount: Flow<BankAccount?> = bankAccountDao.getDefaultAccount()
    val allPayouts: Flow<List<PayoutTransaction>> = payoutTransactionDao.getAllPayouts()
    val pendingPayouts: Flow<List<PayoutTransaction>> = payoutTransactionDao.getPendingPayouts()
    val allEngagements: Flow<List<AdEngagement>> = adEngagementDao.getAllEngagements()

    fun getTodayStartTimestamp(): Long {
        val calendar = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        return calendar.timeInMillis
    }

    fun getTodayEngagements(): Flow<List<AdEngagement>> {
        return adEngagementDao.getTodayEngagements(getTodayStartTimestamp())
    }

    fun getTodayTotalEarnings(): Flow<Double?> {
        return adEngagementDao.getTodayTotalEarnings(getTodayStartTimestamp())
    }

    fun getTodayAdCount(): Flow<Int> {
        return adEngagementDao.getTodayAdCount(getTodayStartTimestamp())
    }

    fun getTodayAvgEcpm(): Flow<Double?> {
        return adEngagementDao.getTodayAvgEcpm(getTodayStartTimestamp())
    }

    suspend fun recordAdWatch(
        campaign: AdCampaign,
        overrideMultiplier: Double? = null
    ): AdEngagement {
        var currentSettings = userSettingsDao.getUserSettingsDirect() ?: UserSettings()
        val now = System.currentTimeMillis()

        val activeMultiplier = overrideMultiplier ?: if (currentSettings.multiplierExpiresAt > now) {
            currentSettings.multiplier
        } else {
            1.0
        }

        // Check if user has active package that modifies reward rate
        val activePkg = PackageCatalog.dailyAdPackages.firstOrNull { it.id == currentSettings.activeDailyPackageId }
        val baseReward = activePkg?.rewardPerAdPkr ?: campaign.rewardPkr
        val calculatedReward = ((baseReward * activeMultiplier) * 100).toInt() / 100.0

        val engagement = AdEngagement(
            adTitle = campaign.title,
            sponsorName = campaign.sponsor,
            adType = campaign.type,
            rewardAmount = calculatedReward,
            ecpmRate = campaign.ecpmEstimateUsd,
            durationSeconds = campaign.durationSeconds,
            timestamp = now,
            status = "CLAIMED",
            multiplierApplied = activeMultiplier
        )

        adEngagementDao.insertEngagement(engagement)

        val newBalance = ((currentSettings.currentBalancePkr + calculatedReward) * 100).toInt() / 100.0
        val newLifetime = ((currentSettings.totalLifetimeEarningsPkr + calculatedReward) * 100).toInt() / 100.0
        val newAdsWatched = currentSettings.dailyAdsWatchedToday + 1

        val updatedSettings = currentSettings.copy(
            currentBalancePkr = newBalance,
            totalLifetimeEarningsPkr = newLifetime,
            dailyAdsWatchedToday = newAdsWatched
        )

        userSettingsDao.insertOrUpdate(updatedSettings)
        return engagement
    }

    suspend fun recordOfferwallCompletion(task: OfferwallTask): AdEngagement {
        val currentSettings = userSettingsDao.getUserSettingsDirect() ?: UserSettings()
        val now = System.currentTimeMillis()

        val activeOfferwallPkg = PackageCatalog.offerwallPackages.firstOrNull { it.id == currentSettings.activeOfferwallPackageId }
        val mult = activeOfferwallPkg?.surveyMultiplier ?: 1.0
        val finalReward = ((task.rewardPkr * mult) * 100).toInt() / 100.0

        val engagement = AdEngagement(
            adTitle = "[${task.provider}] ${task.title}",
            sponsorName = task.provider,
            adType = "OFFERWALL",
            rewardAmount = finalReward,
            ecpmRate = 220.0,
            durationSeconds = task.durationMinutes * 60,
            timestamp = now,
            status = "CLAIMED",
            multiplierApplied = mult
        )

        adEngagementDao.insertEngagement(engagement)

        val newBalance = ((currentSettings.currentBalancePkr + finalReward) * 100).toInt() / 100.0
        val newLifetime = ((currentSettings.totalLifetimeEarningsPkr + finalReward) * 100).toInt() / 100.0

        userSettingsDao.insertOrUpdate(
            currentSettings.copy(
                currentBalancePkr = newBalance,
                totalLifetimeEarningsPkr = newLifetime
            )
        )

        return engagement
    }

    suspend fun submitPayoutRequest(
        amountPkr: Double,
        payoutMethod: String,
        accountTitle: String,
        accountNumber: String,
        bankName: String,
        isOfferwall: Boolean = false
    ): PayoutTransaction {
        val currentSettings = userSettingsDao.getUserSettingsDirect() ?: UserSettings()
        val now = System.currentTimeMillis()

        val finalAmount = minOf(amountPkr, currentSettings.currentBalancePkr)
        val remainingBalance = ((currentSettings.currentBalancePkr - finalAmount) * 100).toInt() / 100.0

        val refCode = "REQ-" + UUID.randomUUID().toString().take(8).uppercase()
        val payout = PayoutTransaction(
            amountPkr = finalAmount,
            amountUsd = (finalAmount / 280.0 * 100).toInt() / 100.0,
            userName = accountTitle,
            userPhone = accountNumber,
            payoutMethod = payoutMethod,
            accountTitle = accountTitle,
            accountNumber = accountNumber,
            bankName = bankName,
            status = "PENDING_APPROVAL", // Always requires Owner's Approval!
            referenceCode = refCode,
            timestamp = now,
            approvedTimestamp = null,
            isOfferwallSettlement = isOfferwall,
            adminReviewerNotes = "Awaiting Owner Approval & Transfer"
        )

        payoutTransactionDao.insertPayout(payout)
        userSettingsDao.insertOrUpdate(
            currentSettings.copy(currentBalancePkr = remainingBalance)
        )
        return payout
    }

    suspend fun adminApprovePayout(payoutId: Long) {
        val now = System.currentTimeMillis()
        payoutTransactionDao.approvePayout(payoutId, now)
    }

    suspend fun adminRejectPayout(payoutId: Long, reason: String) {
        val payout = payoutTransactionDao.getPayoutById(payoutId) ?: return
        payoutTransactionDao.rejectPayout(payoutId, reason)

        // Refund the balance back to user
        val current = userSettingsDao.getUserSettingsDirect() ?: UserSettings()
        userSettingsDao.insertOrUpdate(
            current.copy(
                currentBalancePkr = current.currentBalancePkr + payout.amountPkr
            )
        )
    }

    suspend fun upgradeDailyAdPackage(packageId: String) {
        val current = userSettingsDao.getUserSettingsDirect() ?: UserSettings()
        val pkg = PackageCatalog.dailyAdPackages.firstOrNull { it.id == packageId } ?: return
        userSettingsDao.insertOrUpdate(
            current.copy(
                activeDailyPackageId = packageId,
                totalDepositedPkr = current.totalDepositedPkr + pkg.pricePkr,
                dailyAdsWatchedToday = 0
            )
        )
    }

    suspend fun upgradeOfferwallPackage(packageId: String) {
        val current = userSettingsDao.getUserSettingsDirect() ?: UserSettings()
        val pkg = PackageCatalog.offerwallPackages.firstOrNull { it.id == packageId } ?: return
        userSettingsDao.insertOrUpdate(
            current.copy(
                activeOfferwallPackageId = packageId,
                totalDepositedPkr = current.totalDepositedPkr + pkg.pricePkr
            )
        )
    }

    suspend fun toggleAdminMode(isAdmin: Boolean) {
        val current = userSettingsDao.getUserSettingsDirect() ?: UserSettings()
        userSettingsDao.insertOrUpdate(
            current.copy(isOwnerAdminMode = isAdmin)
        )
    }

    suspend fun activateTurboMultiplier(durationMinutes: Int = 30, multiplierValue: Double = 2.0) {
        val current = userSettingsDao.getUserSettingsDirect() ?: UserSettings()
        val expiresAt = System.currentTimeMillis() + (durationMinutes * 60 * 1000L)
        userSettingsDao.insertOrUpdate(
            current.copy(
                multiplier = multiplierValue,
                multiplierExpiresAt = expiresAt
            )
        )
    }

    suspend fun updateDailyGoal(goalPkr: Double) {
        val current = userSettingsDao.getUserSettingsDirect() ?: UserSettings()
        userSettingsDao.insertOrUpdate(
            current.copy(dailyGoalPkr = goalPkr)
        )
    }

    suspend fun addBankAccount(
        bankName: String,
        holder: String,
        accountNumber: String,
        routingNumber: String,
        type: String
    ): Long {
        val last4 = if (accountNumber.length >= 4) accountNumber.takeLast(4) else accountNumber
        val masked = if (accountNumber.length == 11 && accountNumber.startsWith("03")) {
            "${accountNumber.take(4)}••••${accountNumber.takeLast(3)}"
        } else {
            "•••• $last4"
        }
        val isFirst = bankAccountDao.getAllAccounts().firstOrNull().isNullOrEmpty()

        val account = BankAccount(
            bankName = bankName,
            accountHolder = holder,
            accountNumberMasked = masked,
            rawAccountNumber = accountNumber,
            routingOrIban = routingNumber,
            accountType = type,
            isDefault = isFirst,
            isVerified = true
        )
        return bankAccountDao.insertAccount(account)
    }

    suspend fun setDefaultBankAccount(accountId: Long) {
        bankAccountDao.resetAllDefaults()
        bankAccountDao.setDefault(accountId)
    }

    suspend fun deleteBankAccount(account: BankAccount) {
        bankAccountDao.deleteAccount(account)
    }

    suspend fun claimDailyStreakBonus(): Double {
        val currentSettings = userSettingsDao.getUserSettingsDirect() ?: UserSettings()
        val now = System.currentTimeMillis()
        val bonus = 100.0 + (currentSettings.dailyStreak * 25.0)

        val engagement = AdEngagement(
            adTitle = "🔥 Daily Login Streak Bonus (Day ${currentSettings.dailyStreak + 1})",
            sponsorName = "Loyalty Rewards Alliance",
            adType = "STREAK_BONUS",
            rewardAmount = bonus,
            ecpmRate = 250.0,
            durationSeconds = 0,
            timestamp = now,
            status = "CLAIMED",
            multiplierApplied = 1.0
        )
        adEngagementDao.insertEngagement(engagement)

        val newBalance = ((currentSettings.currentBalancePkr + bonus) * 100).toInt() / 100.0
        val newLifetime = ((currentSettings.totalLifetimeEarningsPkr + bonus) * 100).toInt() / 100.0

        userSettingsDao.insertOrUpdate(
            currentSettings.copy(
                currentBalancePkr = newBalance,
                totalLifetimeEarningsPkr = newLifetime,
                dailyStreak = currentSettings.dailyStreak + 1
            )
        )
        return bonus
    }

    suspend fun seedDemoScenario(targetBalancePkr: Double) {
        val current = userSettingsDao.getUserSettingsDirect() ?: UserSettings()
        userSettingsDao.insertOrUpdate(
            current.copy(
                currentBalancePkr = targetBalancePkr,
                totalLifetimeEarningsPkr = maxOf(current.totalLifetimeEarningsPkr, targetBalancePkr + 2000.0)
            )
        )
    }
}
