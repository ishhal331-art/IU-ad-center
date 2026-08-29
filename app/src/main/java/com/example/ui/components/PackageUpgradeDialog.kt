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
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import com.example.data.model.DailyAdPackage
import com.example.data.model.OfferwallPackage
import com.example.ui.theme.AmberGold
import com.example.ui.theme.DarkCardBg
import com.example.ui.theme.DarkSurface
import com.example.ui.theme.DarkSurfaceVariant
import com.example.ui.theme.EmeraldLight
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.IndigoAccent

@Composable
fun PackageUpgradeDialog(
    dailyPackage: DailyAdPackage?,
    offerwallPackage: OfferwallPackage?,
    onConfirmUpgrade: (packageId: String, isOfferwall: Boolean, trxId: String) -> Unit,
    onDismiss: () -> Unit
) {
    val pkgName = dailyPackage?.name ?: offerwallPackage?.name ?: "Package"
    val pkgPricePkr = dailyPackage?.pricePkr ?: offerwallPackage?.pricePkr ?: 0.0
    val isOfferwall = offerwallPackage != null
    val pkgId = dailyPackage?.id ?: offerwallPackage?.id ?: ""

    var paymentMethod by remember { mutableStateOf("JazzCash") }
    var transactionId by remember { mutableStateOf("") }

    data class OwnerAccountInfo(
        val accountNumber: String,
        val title: String,
        val ibanOrNote: String,
        val branch: String? = null
    )

    val ownerAccounts = mapOf(
        "Meezan Bank" to OwnerAccountInfo(
            accountNumber = "02900111098545",
            title = "ISHHAL ZAHRA SYED",
            ibanOrNote = "IBAN: PK86MEZN0002900111098545",
            branch = "Branch: LIBERTY MARKET-LAHORE"
        ),
        "JazzCash" to OwnerAccountInfo(
            accountNumber = "03214432020",
            title = "ISHHAL ZAHRA SYED",
            ibanOrNote = "Official Mobile Money Vault (Instant 1-Tap)"
        ),
        "Easypaisa" to OwnerAccountInfo(
            accountNumber = "03214432020",
            title = "ISHHAL ZAHRA SYED",
            ibanOrNote = "Easypaisa Direct Mobile Transfer"
        )
    )

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
                .testTag("package_upgrade_dialog"),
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
                                .background(if (isOfferwall) IndigoAccent.copy(alpha = 0.2f) else AmberGold.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = "Package",
                                tint = if (isOfferwall) IndigoAccent else AmberGold,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "Upgrade Package",
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    IconButton(onClick = onDismiss) {
                        Icon(imageVector = Icons.Default.Close, contentDescription = "Close", tint = Color(0xFF9CA3AF))
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Selected Package Info
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(DarkCardBg)
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = pkgName,
                            color = Color.White,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isOfferwall) "BitLabs & CPX Net-7 Multiplier" else "Daily Rewarded Ad Limit Booster",
                            color = Color(0xFF9CA3AF),
                            fontSize = 12.sp
                        )
                    }

                    Text(
                        text = if (pkgPricePkr == 0.0) "FREE" else "${pkgPricePkr.toInt()} PKR",
                        color = EmeraldLight,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }

                if (pkgPricePkr > 0.0) {
                    Spacer(modifier = Modifier.height(14.dp))

                    Text("Deposit Directly to Owner Account:", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                    Spacer(modifier = Modifier.height(8.dp))

                    // Payment Method selector
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf("JazzCash", "Easypaisa", "Meezan Bank").forEach { method ->
                            val isSelected = paymentMethod == method
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(if (isSelected) DarkSurfaceVariant else DarkCardBg)
                                    .border(
                                        1.dp,
                                        if (isSelected) EmeraldPrimary else Color(0xFF374151),
                                        RoundedCornerShape(10.dp)
                                    )
                                    .clickable { paymentMethod = method }
                                    .padding(8.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = method,
                                    color = if (isSelected) EmeraldLight else Color(0xFF9CA3AF),
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Owner account display card
                    val accountInfo = ownerAccounts[paymentMethod]
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = DarkSurfaceVariant)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(text = "Send ${pkgPricePkr.toInt()} PKR to Owner Account:", color = Color(0xFF9CA3AF), fontSize = 11.sp)
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = accountInfo?.accountNumber ?: "",
                                color = EmeraldLight,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.ExtraBold
                            )
                            Text(
                                text = "Title: ${accountInfo?.title ?: ""}",
                                color = Color.White,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                            if (!accountInfo?.ibanOrNote.isNullOrBlank()) {
                                Text(
                                    text = accountInfo?.ibanOrNote ?: "",
                                    color = Color(0xFFD1D5DB),
                                    fontSize = 11.sp
                                )
                            }
                            if (!accountInfo?.branch.isNullOrBlank()) {
                                Text(
                                    text = accountInfo?.branch ?: "",
                                    color = Color(0xFF9CA3AF),
                                    fontSize = 11.sp
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = transactionId,
                        onValueChange = { transactionId = it },
                        label = { Text("Enter Sender TRX ID / Reference") },
                        placeholder = { Text("e.g. TRX98271034") },
                        modifier = Modifier.fillMaxWidth().testTag("upgrade_trx_input"),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = EmeraldPrimary,
                            unfocusedBorderColor = Color(0xFF4B5563),
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            focusedContainerColor = DarkCardBg,
                            unfocusedContainerColor = DarkCardBg
                        ),
                        singleLine = true
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                Button(
                    onClick = {
                        val trx = if (transactionId.isBlank()) "FREE_ACTIVATION" else transactionId
                        onConfirmUpgrade(pkgId, isOfferwall, trx)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("confirm_package_upgrade_button"),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = EmeraldPrimary,
                        contentColor = Color.Black
                    ),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(imageVector = Icons.Default.Check, contentDescription = "Upgrade", modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (pkgPricePkr == 0.0) "Activate Free Starter" else "Confirm & Activate Package",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
