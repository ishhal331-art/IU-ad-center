package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.model.BankAccount
import com.example.ui.theme.AmberGold
import com.example.ui.theme.DarkCardBg
import com.example.ui.theme.DarkSurface
import com.example.ui.theme.DarkSurfaceVariant
import com.example.ui.theme.EmeraldLight
import com.example.ui.theme.EmeraldPrimary

@Composable
fun PayoutConfirmDialog(
    availableBalancePkr: Double,
    bankAccounts: List<BankAccount>,
    defaultBank: BankAccount?,
    onConfirmPayout: (amountPkr: Double, bankAccount: BankAccount, transferType: String) -> Unit,
    onDismiss: () -> Unit
) {
    var selectedBank by remember { mutableStateOf(defaultBank ?: bankAccounts.firstOrNull()) }
    var isDay1EarlyMode by remember { mutableStateOf(availableBalancePkr < 500.0) }
    var payoutAmountText by remember {
        mutableStateOf(
            if (availableBalancePkr < 500.0) {
                maxOf(10.0, availableBalancePkr).toInt().toString()
            } else {
                "500"
            }
        )
    }
    val parsedAmount = payoutAmountText.toDoubleOrNull() ?: 0.0
    val minThreshold = if (isDay1EarlyMode) 10.0 else 500.0

    val isValid = selectedBank != null && parsedAmount >= minThreshold && parsedAmount <= availableBalancePkr

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
                .testTag("manual_payout_dialog"),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = DarkSurface),
            border = CardDefaults.outlinedCardBorder().copy(
                brush = androidx.compose.ui.graphics.SolidColor(Color(0xFF374151))
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                // Title Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(EmeraldPrimary.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.AccountBalance,
                                contentDescription = "Bank",
                                tint = EmeraldPrimary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "Request Withdrawal",
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    IconButton(onClick = onDismiss) {
                        Icon(imageVector = Icons.Default.Close, contentDescription = "Close", tint = Color(0xFF9CA3AF))
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Available Balance notice
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(DarkCardBg)
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Available Balance:", color = Color(0xFF9CA3AF), fontSize = 13.sp)
                    Text(
                        text = "${availableBalancePkr.toInt()} PKR",
                        color = EmeraldLight,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // DAY-1 FIRST DAY WITHDRAWAL TOGGLE CARD
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { isDay1EarlyMode = !isDay1EarlyMode },
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isDay1EarlyMode) AmberGold.copy(alpha = 0.15f) else DarkCardBg
                    ),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        if (isDay1EarlyMode) AmberGold else Color(0xFF374151)
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                            Icon(
                                imageVector = Icons.Default.FlashOn,
                                contentDescription = "Day 1",
                                tint = AmberGold,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(
                                    text = "🌟 Day-1 First Day Early Cashout",
                                    color = Color.White,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = if (isDay1EarlyMode) "Active: Min threshold lowered to 10 PKR!" else "Tap to enable Day-1 test withdrawal (Min 10 PKR)",
                                    color = if (isDay1EarlyMode) AmberGold else Color(0xFF9CA3AF),
                                    fontSize = 11.sp
                                )
                            }
                        }

                        Surface(
                            color = if (isDay1EarlyMode) AmberGold else Color(0xFF374151),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = if (isDay1EarlyMode) "ENABLED" else "OPT-IN",
                                color = if (isDay1EarlyMode) Color.Black else Color(0xFFD1D5DB),
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Amount input & Quick Chips
                Text(
                    text = if (isDay1EarlyMode) "Withdrawal Amount (Day-1 Min 10 PKR)" else "Withdrawal Amount (Standard Min 500 PKR)",
                    color = Color.White,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(6.dp))

                OutlinedTextField(
                    value = payoutAmountText,
                    onValueChange = { payoutAmountText = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("payout_amount_input"),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = if (isDay1EarlyMode) AmberGold else EmeraldPrimary,
                        unfocusedBorderColor = Color(0xFF4B5563),
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedContainerColor = DarkCardBg,
                        unfocusedContainerColor = DarkCardBg
                    ),
                    singleLine = true,
                    suffix = { Text("PKR", color = if (isDay1EarlyMode) AmberGold else EmeraldPrimary, fontWeight = FontWeight.Bold) }
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Amount Preset Chips (Adapted based on mode)
                val presetList = if (isDay1EarlyMode) listOf(10.0, 50.0, 100.0, 250.0, 500.0) else listOf(500.0, 1000.0, 2500.0, 5000.0)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    presetList.take(4).forEach { preset ->
                        FilterChip(
                            selected = parsedAmount == preset,
                            onClick = { payoutAmountText = preset.toInt().toString() },
                            label = { Text("${preset.toInt()}") },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = if (isDay1EarlyMode) AmberGold.copy(alpha = 0.25f) else EmeraldPrimary.copy(alpha = 0.25f),
                                selectedLabelColor = if (isDay1EarlyMode) AmberGold else EmeraldLight,
                                containerColor = DarkCardBg,
                                labelColor = Color(0xFFD1D5DB)
                            )
                        )
                    }
                    FilterChip(
                        selected = parsedAmount == availableBalancePkr && availableBalancePkr >= minThreshold,
                        onClick = { payoutAmountText = availableBalancePkr.toInt().toString() },
                        label = { Text("Max") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = if (isDay1EarlyMode) AmberGold.copy(alpha = 0.25f) else EmeraldPrimary.copy(alpha = 0.25f),
                            selectedLabelColor = if (isDay1EarlyMode) AmberGold else EmeraldLight,
                            containerColor = DarkCardBg,
                            labelColor = Color(0xFFD1D5DB)
                        )
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Payout Account Destination
                Text("Select Payout Account (JazzCash / Easypaisa / Bank)", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.height(6.dp))

                if (bankAccounts.isEmpty()) {
                    Text(
                        text = "No linked payout account. Please add a JazzCash, Easypaisa, or Bank account first.",
                        color = Color(0xFFEF4444),
                        fontSize = 12.sp
                    )
                } else {
                    bankAccounts.forEach { account ->
                        val isSelected = selectedBank?.id == account.id
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(if (isSelected) DarkSurfaceVariant else DarkCardBg)
                                .border(
                                    1.dp,
                                    if (isSelected) EmeraldPrimary else Color(0xFF374151),
                                    RoundedCornerShape(12.dp)
                                )
                                .clickable { selectedBank = account }
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = if (account.bankName.contains("Jazz", ignoreCase = true) || account.bankName.contains("Easy", ignoreCase = true)) Icons.Default.PhoneAndroid else Icons.Default.AccountBalance,
                                    contentDescription = "Bank",
                                    tint = if (isSelected) EmeraldPrimary else Color(0xFF9CA3AF),
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    Text(
                                        text = account.bankName,
                                        color = Color.White,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    Text(
                                        text = "${account.accountHolder} • ${account.accountNumberMasked}",
                                        color = Color(0xFF9CA3AF),
                                        fontSize = 11.sp
                                    )
                                }
                            }

                            if (isSelected) {
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = "Selected",
                                    tint = EmeraldPrimary,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // MANUAL APPROVAL NOTICE
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = DarkSurfaceVariant)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Shield,
                            contentDescription = "Security",
                            tint = AmberGold,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Admin Review: Request will enter Pending Status and requires Owner Approval before transfer.",
                            color = Color(0xFFD1D5DB),
                            fontSize = 11.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Submit Button
                Button(
                    onClick = {
                        selectedBank?.let { bank ->
                            val speed = if (isDay1EarlyMode) "DAY_1_FIRST_WITHDRAWAL" else "OWNER_APPROVAL_TRANSFER"
                            onConfirmPayout(parsedAmount, bank, speed)
                        }
                    },
                    enabled = isValid,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("submit_bank_payout_button"),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isDay1EarlyMode) AmberGold else EmeraldPrimary,
                        contentColor = Color.Black
                    ),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.FlashOn,
                        contentDescription = "Payout",
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (parsedAmount < minThreshold) "Minimum Payout is ${minThreshold.toInt()} PKR"
                        else if (parsedAmount > availableBalancePkr) "Insufficient Balance"
                        else if (isDay1EarlyMode) "Submit Day-1 Cashout (${parsedAmount.toInt()} PKR)"
                        else "Submit Withdrawal Request (${parsedAmount.toInt()} PKR)",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
