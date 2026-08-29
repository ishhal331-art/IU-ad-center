package com.example.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.data.dao.AdEngagementDao
import com.example.data.dao.BankAccountDao
import com.example.data.dao.PayoutTransactionDao
import com.example.data.dao.UserSettingsDao
import com.example.data.model.AdEngagement
import com.example.data.model.BankAccount
import com.example.data.model.PayoutTransaction
import com.example.data.model.UserSettings
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [
        AdEngagement::class,
        BankAccount::class,
        PayoutTransaction::class,
        UserSettings::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun adEngagementDao(): AdEngagementDao
    abstract fun bankAccountDao(): BankAccountDao
    abstract fun payoutTransactionDao(): PayoutTransactionDao
    abstract fun userSettingsDao(): UserSettingsDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context, scope: CoroutineScope): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "iu_rewards_database"
                )
                .addCallback(DatabaseCallback(scope))
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }

        private class DatabaseCallback(
            private val scope: CoroutineScope
        ) : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                INSTANCE?.let { database ->
                    scope.launch(Dispatchers.IO) {
                        populateInitialData(database)
                    }
                }
            }
        }

        private suspend fun populateInitialData(db: AppDatabase) {
            val userSettingsDao = db.userSettingsDao()
            val bankAccountDao = db.bankAccountDao()
            val adEngagementDao = db.adEngagementDao()
            val payoutTransactionDao = db.payoutTransactionDao()

            // Seed user settings
            userSettingsDao.insertOrUpdate(
                UserSettings(
                    id = 1,
                    dailyGoalPkr = 500.0,
                    currentBalancePkr = 750.0, // Over 500 PKR threshold, ready for withdrawal request
                    totalLifetimeEarningsPkr = 6250.0,
                    totalDepositedPkr = 1500.0,
                    activeDailyPackageId = "TIER_STARTER_500",
                    activeOfferwallPackageId = "OFFERWALL_NONE",
                    dailyAdsWatchedToday = 6,
                    dailyStreak = 5,
                    multiplier = 1.5,
                    multiplierExpiresAt = System.currentTimeMillis() + 1800000L,
                    currencySymbol = "PKR",
                    securityVerificationPassed = true,
                    antiFraudAuditScore = 100,
                    isOwnerAdminMode = false
                )
            )

            // Seed primary payment accounts (JazzCash, Easypaisa, Meezan Bank)
            bankAccountDao.insertAccount(
                BankAccount(
                    bankName = "JazzCash",
                    accountHolder = "ASHAHAL ZOHRA SYED",
                    accountNumberMasked = "0321••••020",
                    rawAccountNumber = "03214432020",
                    accountType = "JazzCash Mobile Wallet",
                    isDefault = true,
                    isVerified = true
                )
            )

            bankAccountDao.insertAccount(
                BankAccount(
                    bankName = "Easypaisa",
                    accountHolder = "ASHAHAL ZOHRA SYED",
                    accountNumberMasked = "0321••••020",
                    rawAccountNumber = "03214432020",
                    accountType = "Easypaisa Mobile Account",
                    isDefault = false,
                    isVerified = true
                )
            )

            bankAccountDao.insertAccount(
                BankAccount(
                    bankName = "Meezan Bank Ltd",
                    accountHolder = "ASHAHAL ZOHRA SYED",
                    accountNumberMasked = "PK48MEZN••••0201",
                    rawAccountNumber = "01020304050607",
                    routingOrIban = "MEZNPKKA",
                    accountType = "Asaan Digital Account",
                    isDefault = false,
                    isVerified = true
                )
            )

            val now = System.currentTimeMillis()
            val oneHour = 3600000L

            // Seed recent ad engagements today
            adEngagementDao.insertEngagement(
                AdEngagement(
                    adTitle = "AlphaBroker: Zero Fee Stock Trading",
                    sponsorName = "AlphaBroker Financial",
                    adType = "REWARDED_VIDEO",
                    rewardAmount = 25.0,
                    ecpmRate = 95.0,
                    durationSeconds = 15,
                    timestamp = now - (3 * oneHour),
                    multiplierApplied = 1.0
                )
            )
            adEngagementDao.insertEngagement(
                AdEngagement(
                    adTitle = "NeuralCore Enterprise AI Copilot",
                    sponsorName = "NeuralCore AI",
                    adType = "REWARDED_VIDEO",
                    rewardAmount = 35.0,
                    ecpmRate = 110.0,
                    durationSeconds = 15,
                    timestamp = now - (2 * oneHour),
                    multiplierApplied = 1.0
                )
            )
            adEngagementDao.insertEngagement(
                AdEngagement(
                    adTitle = "BitLabs: Consumer Habits Survey",
                    sponsorName = "BitLabs Research Alliance",
                    adType = "SPONSOR_SURVEY",
                    rewardAmount = 350.0,
                    ecpmRate = 240.0,
                    durationSeconds = 20,
                    timestamp = now - (oneHour),
                    multiplierApplied = 1.0
                )
            )

            // Seed sample payout transactions: One PENDING APPROVAL (to show Admin Workflow) and one COMPLETED
            payoutTransactionDao.insertPayout(
                PayoutTransaction(
                    amountPkr = 500.00,
                    amountUsd = 1.78,
                    userName = "Tariq Mahmood",
                    userPhone = "0321-9876543",
                    payoutMethod = "JAZZCASH",
                    accountTitle = "Tariq Mahmood",
                    accountNumber = "0321-9876543",
                    bankName = "JazzCash Wallet",
                    status = "PENDING_APPROVAL",
                    referenceCode = "JC-REQ-948102",
                    timestamp = now - (15 * 60000L),
                    adminReviewerNotes = "Awaiting Owner Approval & Transfer"
                )
            )

            payoutTransactionDao.insertPayout(
                PayoutTransaction(
                    amountPkr = 500.00,
                    amountUsd = 1.78,
                    userName = "Ishhal Shah",
                    userPhone = "0301-8492214",
                    payoutMethod = "JAZZCASH",
                    accountTitle = "Ishhal Shah",
                    accountNumber = "0301-8492214",
                    bankName = "JazzCash Wallet",
                    status = "APPROVED_DISBURSED",
                    referenceCode = "JC-TX-89241908",
                    timestamp = now - (24 * oneHour),
                    approvedTimestamp = now - (23 * oneHour),
                    adminReviewerNotes = "Approved & Disbursed by Owner"
                )
            )
        }
    }
}
