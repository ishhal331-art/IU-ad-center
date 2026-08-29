package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bank_accounts")
data class BankAccount(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val bankName: String, // e.g. "JazzCash", "Easypaisa", "Meezan Bank", "HBL", "SadaPay", "Chase Bank"
    val accountHolder: String,
    val accountNumberMasked: String, // e.g. "•••• 8421" or "0301••••214"
    val rawAccountNumber: String = "",
    val routingOrIban: String = "",
    val accountType: String, // "JazzCash Wallet", "Easypaisa Wallet", "Bank Transfer", "Checking"
    val isDefault: Boolean = false,
    val isVerified: Boolean = true,
    val addedTimestamp: Long = System.currentTimeMillis()
)
