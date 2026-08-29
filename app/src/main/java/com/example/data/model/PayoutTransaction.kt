package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "payout_transactions")
data class PayoutTransaction(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val amountPkr: Double,
    val amountUsd: Double = amountPkr / 280.0,
    val userName: String = "Ishhal Shah",
    val userPhone: String = "0301-8492014",
    val payoutMethod: String = "JAZZCASH", // "JAZZCASH", "EASYPAISA", "BANK_TRANSFER", "PAYPAL"
    val accountTitle: String,
    val accountNumber: String,
    val bankName: String = "JazzCash Mobile Wallet",
    val status: String = "PENDING_APPROVAL", // "PENDING_APPROVAL", "APPROVED_DISBURSED", "REJECTED"
    val referenceCode: String,
    val timestamp: Long = System.currentTimeMillis(),
    val approvedTimestamp: Long? = null,
    val rejectionReason: String? = null,
    val isOfferwallSettlement: Boolean = false,
    val antiFraudAuditScore: Int = 100,
    val adminReviewerNotes: String = "Pending Owner Authorization"
)
