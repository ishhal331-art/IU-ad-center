package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.HourglassTop
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.BankAccount
import com.example.data.model.PayoutTransaction
import com.example.ui.AdRewardsUiState
import com.example.ui.theme.AmberGold
import com.example.ui.theme.DarkBg
import com.example.ui.theme.DarkCardBg
import com.example.ui.theme.DarkSurface
import com.example.ui.theme.DarkSurfaceVariant
import com.example.ui.theme.EmeraldContainer
import com.example.ui.theme.EmeraldLight
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.HogwartsGold
import com.example.ui.theme.HogwartsGoldLight
import com.example.ui.theme.IndigoAccent
import com.example.ui.theme.OutlineBorder
import com.example.ui.theme.OutlineGold
import com.example.ui.theme.ParchmentAged
import com.example.ui.theme.ParchmentWhite
import com.example.ui.theme.SlytherinEmerald
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.WitchViolet
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun BankPayoutsScreen(
    uiState: AdRewardsUiState,
    onOpenManualCashout: () -> Unit,
    onOpenAddBank: () -> Unit,
    onSetDefaultBank: (Long) -> Unit,
    onDeleteBank: (BankAccount) -> Unit,
    onOpenAdminPortal: () -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg)
            .testTag("bank_payouts_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // BALANCE & CASHOUT HERO (GRINGOTTS VAULT TREASURY)
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = DarkSurface),
                border = CardDefaults.outlinedCardBorder().copy(
                    brush = Brush.linearGradient(
                        listOf(HogwartsGold.copy(alpha = 0.8f), WitchViolet.copy(alpha = 0.6f))
                    )
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "🪙 GRINGOTTS VAULT TREASURY",
                            color = HogwartsGold,
                            fontFamily = FontFamily.Serif,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        )

                        Surface(
                            color = HogwartsGold.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(8.dp),
                            border = androidx.compose.foundation.BorderStroke(1.dp, OutlineGold)
                        ) {
                            Text(
                                text = if (uiState.availableBalancePkr < 500.0) "DAY-1 PASS: 10 PKR" else "MIN 500 PKR",
                                color = HogwartsGoldLight,
                                fontFamily = FontFamily.Serif,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(verticalAlignment = Alignment.Bottom) {
                        Text(
                            text = "${uiState.availableBalancePkr.toInt()} PKR",
                            color = HogwartsGoldLight,
                            fontFamily = FontFamily.Serif,
                            fontSize = 36.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "(~$${String.format("%.2f", uiState.availableBalancePkr / 280.0)} USD)",
                            color = ParchmentAged,
                            fontSize = 14.sp,
                            modifier = Modifier.padding(bottom = 6.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Button(
                        onClick = onOpenManualCashout,
                        enabled = uiState.availableBalancePkr >= 10.0,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = HogwartsGold,
                            contentColor = Color.Black
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("instant_bank_cashout_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = "Withdraw",
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (uiState.availableBalancePkr >= 500.0) {
                                "Disburse to JazzCash / Easypaisa / Bank"
                            } else if (uiState.availableBalancePkr >= 10.0) {
                                "⚡ Request Day-1 Early Cashout (${uiState.availableBalancePkr.toInt()} PKR)"
                            } else {
                                "Earn Min 10 PKR for Day-1 Cashout"
                            },
                            fontFamily = FontFamily.Serif,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        // DAY-1 FIRST-TIME USER INSTANT CASHOUT OPTION CARD
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("day_1_cashout_card"),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = DarkSurface),
                border = CardDefaults.outlinedCardBorder().copy(
                    brush = Brush.linearGradient(
                        listOf(AmberGold.copy(alpha = 0.8f), EmeraldPrimary.copy(alpha = 0.6f))
                    )
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.FlashOn,
                                contentDescription = "Day 1 Cashout",
                                tint = AmberGold,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "⚡ DAY-1 FIRST-DAY CASHOUT PASS",
                                color = AmberGold,
                                fontFamily = FontFamily.Serif,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 0.5.sp
                            )
                        }

                        Surface(
                            color = AmberGold.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = "SPECIAL PRIVILEGE",
                                color = AmberGold,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "New Earner? Withdraw On Your Very First Day!",
                        color = ParchmentWhite,
                        fontFamily = FontFamily.Serif,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "You don't need to accumulate 500 PKR to test withdrawals! Any student on their 1st day can request an early cashout starting from just 10 PKR to directly verify payment arrival in JazzCash, Easypaisa, or Meezan Bank.",
                        color = ParchmentAged,
                        fontSize = 11.sp,
                        lineHeight = 16.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedButton(
                        onClick = onOpenManualCashout,
                        enabled = uiState.availableBalancePkr >= 10.0,
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = AmberGold
                        ),
                        border = androidx.compose.foundation.BorderStroke(1.dp, AmberGold),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(40.dp)
                            .testTag("request_day1_cashout_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Verified,
                            contentDescription = "Day-1 Cashout",
                            tint = AmberGold,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Request Day-1 First Cashout (Min 10 PKR)",
                            fontFamily = FontFamily.Serif,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        // OWNER APPROVAL PROTOCOL EXPLANATION
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = DarkSurfaceVariant),
                border = CardDefaults.outlinedCardBorder().copy(
                    brush = androidx.compose.ui.graphics.SolidColor(OutlineBorder)
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Shield,
                        contentDescription = "Security",
                        tint = HogwartsGold,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Admin Vault Approval Protocol",
                            color = ParchmentWhite,
                            fontFamily = FontFamily.Serif,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Withdrawals enter 'Pending Approval' for direct verification by owner ISHHAL ZAHRA SYED before transfer to JazzCash, Easypaisa, or Meezan Bank.",
                            color = ParchmentAged,
                            fontSize = 11.sp
                        )
                    }
                }
            }
        }

        // LINKED WALLETS & BANK ACCOUNTS
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Disbursal Methods (JazzCash / Bank)",
                    color = ParchmentWhite,
                    fontFamily = FontFamily.Serif,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )

                OutlinedButton(
                    onClick = onOpenAddBank,
                    modifier = Modifier.height(34.dp).testTag("open_add_bank_button"),
                    border = androidx.compose.foundation.BorderStroke(1.dp, OutlineGold),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Icon(imageVector = Icons.Default.Add, contentDescription = "Add", tint = HogwartsGoldLight, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Add Method", color = HogwartsGoldLight, fontFamily = FontFamily.Serif, fontSize = 12.sp)
                }
            }
        }

        if (uiState.bankAccounts.isEmpty()) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = DarkSurface),
                    border = CardDefaults.outlinedCardBorder().copy(
                        brush = androidx.compose.ui.graphics.SolidColor(OutlineBorder)
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "No payout account registered yet",
                            color = TextMuted,
                            fontFamily = FontFamily.Serif,
                            fontSize = 13.sp
                        )
                    }
                }
            }
        } else {
            items(uiState.bankAccounts) { account ->
                BankAccountCard(
                    account = account,
                    onSetDefault = { onSetDefaultBank(account.id) },
                    onDelete = { onDeleteBank(account) }
                )
            }
        }

        // WITHDRAWAL HISTORY LEDGER
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Vault Transaction Grimoire",
                    color = ParchmentWhite,
                    fontFamily = FontFamily.Serif,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )

                Icon(
                    imageVector = Icons.Default.ReceiptLong,
                    contentDescription = "Ledger",
                    tint = HogwartsGold
                )
            }
        }

        if (uiState.payoutHistory.isEmpty()) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = DarkSurface),
                    border = CardDefaults.outlinedCardBorder().copy(
                        brush = androidx.compose.ui.graphics.SolidColor(OutlineBorder)
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "No payout requests recorded in grimoire yet",
                            color = TextMuted,
                            fontFamily = FontFamily.Serif,
                            fontSize = 13.sp
                        )
                    }
                }
            }
        } else {
            items(uiState.payoutHistory) { payout ->
                PayoutTransactionCard(payout = payout)
            }
        }
    }
}

@Composable
private fun BankAccountCard(
    account: BankAccount,
    onSetDefault: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = DarkSurface),
        border = CardDefaults.outlinedCardBorder().copy(
            brush = if (account.isDefault) androidx.compose.ui.graphics.SolidColor(HogwartsGold)
            else androidx.compose.ui.graphics.SolidColor(OutlineBorder)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(CircleShape)
                        .background(if (account.isDefault) DarkCardBg else DarkSurfaceVariant)
                        .border(1.dp, if (account.isDefault) OutlineGold else OutlineBorder, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (account.bankName.contains("Jazz", ignoreCase = true) || account.bankName.contains("Easy", ignoreCase = true)) Icons.Default.PhoneAndroid else Icons.Default.AccountBalance,
                        contentDescription = "Bank",
                        tint = if (account.isDefault) HogwartsGoldLight else TextSecondary,
                        modifier = Modifier.size(22.dp)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = account.bankName,
                            color = ParchmentWhite,
                            fontFamily = FontFamily.Serif,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                        if (account.isDefault) {
                            Spacer(modifier = Modifier.width(6.dp))
                            Surface(
                                color = HogwartsGold,
                                shape = RoundedCornerShape(4.dp)
                            ) {
                                Text(
                                    text = "PRIMARY",
                                    color = Color.Black,
                                    fontFamily = FontFamily.Serif,
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(2.dp))

                    Text(
                        text = "${account.accountType} • ${account.accountNumberMasked}",
                        color = TextSecondary,
                        fontSize = 12.sp
                    )

                    Text(
                        text = "Title: ${account.accountHolder}",
                        color = TextMuted,
                        fontSize = 11.sp
                    )
                }
            }

            if (!account.isDefault) {
                OutlinedButton(
                    onClick = onSetDefault,
                    modifier = Modifier.height(32.dp),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Select", color = HogwartsGoldLight, fontSize = 10.sp)
                }
            } else {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = "Default",
                    tint = HogwartsGold,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

@Composable
private fun PayoutTransactionCard(payout: PayoutTransaction) {
    val formatter = SimpleDateFormat("MMM d, h:mm a", Locale.getDefault())
    val dateStr = formatter.format(Date(payout.timestamp))

    val isPending = payout.status == "PENDING_APPROVAL"
    val isApproved = payout.status == "APPROVED_DISBURSED"

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = DarkSurface),
        border = CardDefaults.outlinedCardBorder().copy(
            brush = if (isPending) androidx.compose.ui.graphics.SolidColor(AmberGold.copy(alpha = 0.5f))
            else androidx.compose.ui.graphics.SolidColor(OutlineBorder)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = if (isPending) Icons.Default.HourglassTop else Icons.Default.CheckCircle,
                        contentDescription = "Status",
                        tint = if (isPending) AmberGold else HogwartsGoldLight,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isPending) "PENDING OWNER APPROVAL" else "APPROVED & TRANSFERRED",
                        color = if (isPending) AmberGold else HogwartsGoldLight,
                        fontFamily = FontFamily.Serif,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Text(
                    text = "-${payout.amountPkr.toInt()} PKR",
                    color = ParchmentWhite,
                    fontFamily = FontFamily.Serif,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "${payout.payoutMethod}: ${payout.accountTitle} (${payout.accountNumber})",
                color = ParchmentAged,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(4.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Ref: ${payout.referenceCode}",
                    color = TextMuted,
                    fontSize = 11.sp
                )
                Text(
                    text = dateStr,
                    color = TextSecondary,
                    fontSize = 11.sp
                )
            }
        }
    }
}

