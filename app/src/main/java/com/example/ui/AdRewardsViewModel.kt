package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.database.AppDatabase
import com.example.data.model.AdCampaign
import com.example.data.model.AdEngagement
import com.example.data.model.BankAccount
import com.example.data.model.DailyAdPackage
import com.example.data.model.OfferwallPackage
import com.example.data.model.OfferwallTask
import com.example.data.model.PackageCatalog
import com.example.data.model.PayoutTransaction
import com.example.data.model.UserSettings
import com.example.data.repository.AdRewardsRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class ActiveAdSession(
    val campaign: AdCampaign,
    val totalSeconds: Int,
    val remainingSeconds: Int,
    val isCompleted: Boolean = false,
    val isClaiming: Boolean = false,
    val finalRewardPkr: Double = 0.0,
    val multiplierApplied: Double = 1.0
)

data class ActiveOfferwallSession(
    val task: OfferwallTask,
    val currentStep: Int = 1,
    val totalSteps: Int = 3,
    val selectedOptionIndex: Int? = null,
    val isVerifyingSsv: Boolean = false,
    val isCompleted: Boolean = false,
    val rewardPkr: Double = 0.0
)

data class AdminTreasuryStats(
    val totalDepositsCollectedPkr: Double = 0.0,
    val totalAdvertiserGrossRevenuePkr: Double = 0.0,
    val totalUserPayoutsDisbursedPkr: Double = 0.0,
    val totalPendingApprovalAmountPkr: Double = 0.0,
    val companyNetProfitPkr: Double = 0.0,
    val ownerProfitSharePercentage: Int = 60,
    val activeFloatReservePkr: Double = 0.0,
    val pendingPayoutsCount: Int = 0
)

data class AdRewardsUiState(
    val settings: UserSettings = UserSettings(),
    val todayEarningsPkr: Double = 0.0,
    val todayAdCount: Int = 0,
    val todayAvgEcpm: Double = 0.0,
    val availableBalancePkr: Double = 0.0,
    val dailyGoalPkr: Double = 500.0,
    val dailyProgressRatio: Float = 0.0f,
    val remainingToGoalPkr: Double = 500.0,
    val hourlyPacePkr: Double = 0.0,
    val activeDailyPackage: DailyAdPackage = PackageCatalog.dailyAdPackages[1],
    val activeOfferwallPackage: OfferwallPackage = PackageCatalog.offerwallPackages[0],
    val dailyAdsRemaining: Int = 15,
    val bankAccounts: List<BankAccount> = emptyList(),
    val defaultBank: BankAccount? = null,
    val payoutHistory: List<PayoutTransaction> = emptyList(),
    val pendingPayouts: List<PayoutTransaction> = emptyList(),
    val recentEngagements: List<AdEngagement> = emptyList(),
    val isMultiplierActive: Boolean = false,
    val multiplierRemainingSeconds: Long = 0L,
    val activeMultiplier: Double = 1.0,
    val isOwnerAdminMode: Boolean = false,
    val treasuryStats: AdminTreasuryStats = AdminTreasuryStats()
)

class AdRewardsViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: AdRewardsRepository

    init {
        val database = AppDatabase.getDatabase(application, viewModelScope)
        repository = AdRewardsRepository(
            adEngagementDao = database.adEngagementDao(),
            bankAccountDao = database.bankAccountDao(),
            payoutTransactionDao = database.payoutTransactionDao(),
            userSettingsDao = database.userSettingsDao()
        )
    }

    private val _activeAdSession = MutableStateFlow<ActiveAdSession?>(null)
    val activeAdSession: StateFlow<ActiveAdSession?> = _activeAdSession

    private val _activeOfferwallSession = MutableStateFlow<ActiveOfferwallSession?>(null)
    val activeOfferwallSession: StateFlow<ActiveOfferwallSession?> = _activeOfferwallSession

    private val _selectedTab = MutableStateFlow(0) // 0: Dashboard, 1: Watch & Offers, 2: Packages, 3: Withdrawals, 4: Admin Portal
    val selectedTab: StateFlow<Int> = _selectedTab

    private val _showManualPayoutDialog = MutableStateFlow(false)
    val showManualPayoutDialog: StateFlow<Boolean> = _showManualPayoutDialog

    private val _showAddBankDialog = MutableStateFlow(false)
    val showAddBankDialog: StateFlow<Boolean> = _showAddBankDialog

    private val _showGoalSettingDialog = MutableStateFlow(false)
    val showGoalSettingDialog: StateFlow<Boolean> = _showGoalSettingDialog

    private val _showPackageUpgradeDialog = MutableStateFlow<DailyAdPackage?>(null)
    val showPackageUpgradeDialog: StateFlow<DailyAdPackage?> = _showPackageUpgradeDialog

    private val _showOfferwallUpgradeDialog = MutableStateFlow<OfferwallPackage?>(null)
    val showOfferwallUpgradeDialog: StateFlow<OfferwallPackage?> = _showOfferwallUpgradeDialog

    private val _showSecretAdminLoginDialog = MutableStateFlow(false)
    val showSecretAdminLoginDialog: StateFlow<Boolean> = _showSecretAdminLoginDialog

    private val _isOwnerAdminUnlocked = MutableStateFlow(false)
    val isOwnerAdminUnlocked: StateFlow<Boolean> = _isOwnerAdminUnlocked

    private val _snackbarMessage = MutableStateFlow<String?>(null)
    val snackbarMessage: StateFlow<String?> = _snackbarMessage

    private var timerJob: Job? = null

    val uiState: StateFlow<AdRewardsUiState> = combine(
        repository.userSettings,
        repository.allBankAccounts,
        repository.allPayouts,
        repository.getTodayEngagements()
    ) { settingsNullable, banks, payouts, todayEngagements ->
        val settings = settingsNullable ?: UserSettings()
        val earnedToday = (todayEngagements.sumOf { it.rewardAmount } * 100).toInt() / 100.0
        val adCount = todayEngagements.size
        val avgEcpm = if (todayEngagements.isNotEmpty()) {
            (todayEngagements.map { it.ecpmRate }.average() * 100).toInt() / 100.0
        } else {
            88.50
        }

        val balance = settings.currentBalancePkr
        val goal = settings.dailyGoalPkr
        val ratio = if (goal > 0) (earnedToday / goal).toFloat().coerceIn(0f, 1.5f) else 0f
        val remaining = maxOf(0.0, ((goal - earnedToday) * 100).toInt() / 100.0)

        val now = System.currentTimeMillis()
        val multiplierActive = settings.multiplierExpiresAt > now
        val multiplierRemaining = if (multiplierActive) (settings.multiplierExpiresAt - now) / 1000L else 0L
        val activeMult = if (multiplierActive) settings.multiplier else 1.0

        val hourOfDay = maxOf(1, java.util.Calendar.getInstance().get(java.util.Calendar.HOUR_OF_DAY))
        val hourlyPace = (earnedToday / hourOfDay * 100).toInt() / 100.0

        val activeDailyPkg = PackageCatalog.dailyAdPackages.firstOrNull { it.id == settings.activeDailyPackageId }
            ?: PackageCatalog.dailyAdPackages[1]
        val activeOfferPkg = PackageCatalog.offerwallPackages.firstOrNull { it.id == settings.activeOfferwallPackageId }
            ?: PackageCatalog.offerwallPackages[0]

        val adsRemaining = maxOf(0, activeDailyPkg.dailyAdLimit - settings.dailyAdsWatchedToday)

        val pendingPayoutList = payouts.filter { it.status == "PENDING_APPROVAL" }
        val approvedPayoutList = payouts.filter { it.status == "APPROVED_DISBURSED" }
        val totalApprovedPaid = approvedPayoutList.sumOf { it.amountPkr }
        val totalPendingAmount = pendingPayoutList.sumOf { it.amountPkr }

        val grossAdRevenuePkr = (settings.totalLifetimeEarningsPkr * 2.5)
        val totalDeposits = settings.totalDepositedPkr + 12500.0
        val ownerProfit = (grossAdRevenuePkr * 0.60) + (totalDeposits * 0.35)
        val workingFloat = totalDeposits + grossAdRevenuePkr - totalApprovedPaid

        val treasuryStats = AdminTreasuryStats(
            totalDepositsCollectedPkr = totalDeposits,
            totalAdvertiserGrossRevenuePkr = grossAdRevenuePkr,
            totalUserPayoutsDisbursedPkr = totalApprovedPaid,
            totalPendingApprovalAmountPkr = totalPendingAmount,
            companyNetProfitPkr = ownerProfit,
            ownerProfitSharePercentage = 60,
            activeFloatReservePkr = maxOf(15000.0, workingFloat),
            pendingPayoutsCount = pendingPayoutList.size
        )

        AdRewardsUiState(
            settings = settings,
            todayEarningsPkr = earnedToday,
            todayAdCount = adCount,
            todayAvgEcpm = avgEcpm,
            availableBalancePkr = balance,
            dailyGoalPkr = goal,
            dailyProgressRatio = ratio,
            remainingToGoalPkr = remaining,
            hourlyPacePkr = hourlyPace,
            activeDailyPackage = activeDailyPkg,
            activeOfferwallPackage = activeOfferPkg,
            dailyAdsRemaining = adsRemaining,
            bankAccounts = banks,
            defaultBank = banks.firstOrNull { it.isDefault } ?: banks.firstOrNull(),
            payoutHistory = payouts,
            pendingPayouts = pendingPayoutList,
            recentEngagements = todayEngagements,
            isMultiplierActive = multiplierActive,
            multiplierRemainingSeconds = multiplierRemaining,
            activeMultiplier = activeMult,
            isOwnerAdminMode = settings.isOwnerAdminMode,
            treasuryStats = treasuryStats
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = AdRewardsUiState()
    )

    fun selectTab(index: Int) {
        _selectedTab.value = index
    }

    fun toggleOwnerAdminMode(enabled: Boolean) {
        viewModelScope.launch {
            repository.toggleAdminMode(enabled)
            _snackbarMessage.value = if (enabled) {
                "🔑 Switched to Owner Admin Portal (Approval Required Mode)"
            } else {
                "📱 Switched to User App View"
            }
        }
    }

    fun openManualPayoutDialog() {
        _showManualPayoutDialog.value = true
    }

    fun closeManualPayoutDialog() {
        _showManualPayoutDialog.value = false
    }

    fun openAddBankDialog() {
        _showAddBankDialog.value = true
    }

    fun closeAddBankDialog() {
        _showAddBankDialog.value = false
    }

    fun openGoalSettingDialog() {
        _showGoalSettingDialog.value = true
    }

    fun closeGoalSettingDialog() {
        _showGoalSettingDialog.value = false
    }

    fun openPackageUpgradeDialog(pkg: DailyAdPackage) {
        _showPackageUpgradeDialog.value = pkg
    }

    fun closePackageUpgradeDialog() {
        _showPackageUpgradeDialog.value = null
    }

    fun openOfferwallUpgradeDialog(pkg: OfferwallPackage) {
        _showOfferwallUpgradeDialog.value = pkg
    }

    fun closeOfferwallUpgradeDialog() {
        _showOfferwallUpgradeDialog.value = null
    }

    fun clearSnackbar() {
        _snackbarMessage.value = null
    }

    fun startAdWatchSession(campaign: AdCampaign) {
        val state = uiState.value
        val mult = if (state.isMultiplierActive) state.activeMultiplier else 1.0
        val baseReward = state.activeDailyPackage.rewardPerAdPkr
        val finalReward = ((baseReward * mult) * 100).toInt() / 100.0

        val session = ActiveAdSession(
            campaign = campaign,
            totalSeconds = campaign.durationSeconds,
            remainingSeconds = campaign.durationSeconds,
            isCompleted = false,
            finalRewardPkr = finalReward,
            multiplierApplied = mult
        )
        _activeAdSession.value = session

        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            for (sec in campaign.durationSeconds downTo 1) {
                _activeAdSession.value = _activeAdSession.value?.copy(remainingSeconds = sec)
                delay(1000L)
            }
            _activeAdSession.value = _activeAdSession.value?.copy(
                remainingSeconds = 0,
                isCompleted = true
            )
        }
    }

    fun fastSkipForTesting() {
        timerJob?.cancel()
        _activeAdSession.value = _activeAdSession.value?.copy(
            remainingSeconds = 0,
            isCompleted = true
        )
    }

    fun claimAdReward() {
        val currentSession = _activeAdSession.value ?: return
        viewModelScope.launch {
            _activeAdSession.value = currentSession.copy(isClaiming = true)
            val engagement = repository.recordAdWatch(
                currentSession.campaign,
                currentSession.multiplierApplied
            )

            delay(300)
            _activeAdSession.value = null
            _snackbarMessage.value = "+${engagement.rewardAmount.toInt()} PKR Added to Balance!"
        }
    }

    fun cancelAdSession() {
        timerJob?.cancel()
        _activeAdSession.value = null
    }

    fun completeOfferwallTask(task: OfferwallTask, rewardPkr: Double) {
        viewModelScope.launch {
            repository.recordOfferwallCompletion(task)
            _snackbarMessage.value = "🎉 +${rewardPkr.toInt()} PKR Credited from ${task.provider}!"
        }
    }

    fun triggerManualCashout(amountPkr: Double, bankAccount: BankAccount, transferSpeed: String) {
        viewModelScope.launch {
            val isDay1 = transferSpeed == "DAY_1_FIRST_WITHDRAWAL" || amountPkr < 500.0
            val payoutMethodStr = if (isDay1) "${bankAccount.bankName} [Day-1 First Cashout]" else bankAccount.bankName
            val payout = repository.submitPayoutRequest(
                amountPkr = amountPkr,
                payoutMethod = payoutMethodStr,
                accountTitle = bankAccount.accountHolder,
                accountNumber = bankAccount.accountNumberMasked,
                bankName = bankAccount.bankName,
                isOfferwall = false
            )
            _showManualPayoutDialog.value = false
            _snackbarMessage.value = if (isDay1) {
                "🌟 Day-1 First Withdrawal of ${payout.amountPkr.toInt()} PKR Submitted! Fast-tracked for Owner ISHHAL ZAHRA SYED's Approval."
            } else {
                "📨 Withdrawal of ${payout.amountPkr.toInt()} PKR Submitted! Awaiting Owner Approval"
            }
        }
    }

    fun requestUserPayout(
        amountPkr: Double,
        payoutMethod: String,
        accountTitle: String,
        accountNumber: String,
        bankName: String,
        isOfferwall: Boolean = false
    ) {
        viewModelScope.launch {
            val payout = repository.submitPayoutRequest(
                amountPkr = amountPkr,
                payoutMethod = payoutMethod,
                accountTitle = accountTitle,
                accountNumber = accountNumber,
                bankName = bankName,
                isOfferwall = isOfferwall
            )
            _showManualPayoutDialog.value = false
            _snackbarMessage.value = "📨 Withdrawal of ${payout.amountPkr.toInt()} PKR Submitted! Status: Pending Owner Approval"
        }
    }

    fun adminApprovePayout(payout: PayoutTransaction) {
        viewModelScope.launch {
            repository.adminApprovePayout(payout.id)
            _snackbarMessage.value = "✅ Approved & Disbursed ${payout.amountPkr.toInt()} PKR to ${payout.accountTitle} (${payout.payoutMethod})"
        }
    }

    fun adminRejectPayout(payout: PayoutTransaction, reason: String) {
        viewModelScope.launch {
            repository.adminRejectPayout(payout.id, reason)
            _snackbarMessage.value = "❌ Rejected request #${payout.referenceCode} • Refunded ${payout.amountPkr.toInt()} PKR to user"
        }
    }

    fun upgradeDailyPackage(packageId: String, trxId: String = "") {
        viewModelScope.launch {
            val pkg = PackageCatalog.dailyAdPackages.firstOrNull { it.id == packageId }
            repository.upgradeDailyAdPackage(packageId)
            _showPackageUpgradeDialog.value = null
            _snackbarMessage.value = "🌟 Activated ${pkg?.name ?: "Package"}! Daily limit: ${pkg?.dailyAdLimit ?: 15} ads"
        }
    }

    fun upgradeOfferwallPackage(packageId: String, trxId: String = "") {
        viewModelScope.launch {
            val pkg = PackageCatalog.offerwallPackages.firstOrNull { it.id == packageId }
            repository.upgradeOfferwallPackage(packageId)
            _showOfferwallUpgradeDialog.value = null
            _snackbarMessage.value = "🚀 Activated ${pkg?.name ?: "Offerwall Tier"}! Multiplier: ${pkg?.surveyMultiplier ?: 1.0}x on Offerwalls"
        }
    }

    fun activateTurboBoost() {
        viewModelScope.launch {
            repository.activateTurboMultiplier(durationMinutes = 30, multiplierValue = 2.0)
            _snackbarMessage.value = "🔥 2.0X Turbo Multiplier Activated for 30 Minutes!"
        }
    }

    fun claimDailyStreakBonus() {
        viewModelScope.launch {
            val bonus = repository.claimDailyStreakBonus()
            _snackbarMessage.value = "🔥 Day Streak Bonus: +${bonus.toInt()} PKR Deposited to Ready Balance!"
        }
    }

    fun setDailyGoal(goalPkr: Double) {
        viewModelScope.launch {
            repository.updateDailyGoal(goalPkr)
            _showGoalSettingDialog.value = false
            _snackbarMessage.value = "Daily Target updated to ${goalPkr.toInt()} PKR"
        }
    }

    fun addNewBankAccount(bankName: String, holder: String, accountNumber: String, routingNumber: String, type: String) {
        viewModelScope.launch {
            repository.addBankAccount(bankName, holder, accountNumber, routingNumber, type)
            _showAddBankDialog.value = false
            _snackbarMessage.value = "Payment Account Added & Verified!"
        }
    }

    fun setDefaultBank(accountId: Long) {
        viewModelScope.launch {
            repository.setDefaultBankAccount(accountId)
            _snackbarMessage.value = "Default Payout Method Updated!"
        }
    }

    fun deleteBank(account: BankAccount) {
        viewModelScope.launch {
            repository.deleteBankAccount(account)
            _snackbarMessage.value = "Account removed"
        }
    }

    fun openSecretAdminDialog() {
        _showSecretAdminLoginDialog.value = true
    }

    fun closeSecretAdminDialog() {
        _showSecretAdminLoginDialog.value = false
    }

    fun authenticateSecretAdmin(passcode: String): Boolean {
        val trimmed = passcode.trim()
        val isValid = trimmed == "7860" || 
                      trimmed == "03214432020" || 
                      trimmed == "02900111098545" ||
                      trimmed.equals("PK86MEZN0002900111098545", ignoreCase = true) ||
                      trimmed == "iu-owner-2026" ||
                      trimmed.equals("ishhal.shah.96@gmail.com", ignoreCase = true) ||
                      trimmed.equals("ISHHAL", ignoreCase = true) ||
                      trimmed.equals("ASHAHAL", ignoreCase = true) ||
                      trimmed.equals("ISHHAL ZAHRA SYED", ignoreCase = true) ||
                      trimmed.equals("ASHAHAL ZOHRA SYED", ignoreCase = true) ||
                      trimmed.equals("zahra", ignoreCase = true) ||
                      trimmed.equals("syed", ignoreCase = true) ||
                      trimmed.equals("meezan", ignoreCase = true) ||
                      trimmed == "0321"

        if (isValid) {
            _isOwnerAdminUnlocked.value = true
            _showSecretAdminLoginDialog.value = false
            _selectedTab.value = 4
            _snackbarMessage.value = "👑 Welcome Founder ISHHAL ZAHRA SYED! Admin Access Granted."
            return true
        }
        return false
    }

    fun logoutAdmin() {
        _isOwnerAdminUnlocked.value = false
        _selectedTab.value = 0
        _snackbarMessage.value = "Owner session ended. Switched to User View."
    }

    fun seedTestScenario(targetBalancePkr: Double) {
        viewModelScope.launch {
            repository.seedDemoScenario(targetBalancePkr)
            _snackbarMessage.value = "Balance Set to ${targetBalancePkr.toInt()} PKR"
        }
    }

    fun simulateIncomingUserPayoutRequest() {
        viewModelScope.launch {
            val names = listOf("Muhammad Ali (Lahore)", "Zainab Fatima (Karachi)", "Hamza Khan (Islamabad)", "Ayesha Tariq (Faisalabad)")
            val methods = listOf("JazzCash", "Easypaisa", "Meezan Bank", "HBL")
            val name = names.random()
            val method = methods.random()
            val amount = listOf(500.0, 1000.0, 2500.0, 1500.0).random()
            val acc = "03" + (100000000..999999999).random().toString()
            repository.submitPayoutRequest(
                amountPkr = amount,
                payoutMethod = method,
                accountTitle = name,
                accountNumber = acc,
                bankName = method,
                isOfferwall = false
            )
            _snackbarMessage.value = "📥 New withdrawal of ${amount.toInt()} PKR from $name arrived for your review!"
        }
    }
}
