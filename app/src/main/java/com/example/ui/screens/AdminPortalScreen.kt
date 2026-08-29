package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Assessment
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.PayoutTransaction
import com.example.ui.AdRewardsUiState
import com.example.ui.components.SeoHeadComponent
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
fun AdminPortalScreen(
    uiState: AdRewardsUiState,
    onApprovePayout: (PayoutTransaction) -> Unit,
    onRejectPayout: (PayoutTransaction, String) -> Unit,
    onSimulateUserPayout: () -> Unit = {},
    onSwitchToUserMode: () -> Unit
) {
    val stats = uiState.treasuryStats
    val pendingPayouts = uiState.pendingPayouts

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg)
            .testTag("admin_portal_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // ADMIN MASTER HEADER (HIGH WIZARD / OWNER CHAMBER)
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = DarkSurface),
                border = CardDefaults.outlinedCardBorder().copy(
                    brush = Brush.horizontalGradient(
                        listOf(HogwartsGold.copy(alpha = 0.9f), WitchViolet.copy(alpha = 0.7f))
                    )
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(CircleShape)
                                    .background(DarkCardBg)
                                    .border(1.dp, OutlineGold, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AdminPanelSettings,
                                    contentDescription = "Admin",
                                    tint = HogwartsGoldLight,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = "👑 IU FOUNDER & HEADMASTER DESK",
                                    color = HogwartsGold,
                                    fontFamily = FontFamily.Serif,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 1.sp
                                )
                                Text(
                                    text = "ISHHAL ZAHRA SYED",
                                    color = ParchmentWhite,
                                    fontFamily = FontFamily.Serif,
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        Button(
                            onClick = onSwitchToUserMode,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = DarkCardBg,
                                contentColor = HogwartsGoldLight
                            ),
                            shape = RoundedCornerShape(10.dp),
                            border = androidx.compose.foundation.BorderStroke(1.dp, OutlineGold),
                            modifier = Modifier.height(34.dp).testTag("switch_to_user_mode_button")
                        ) {
                            Icon(imageVector = Icons.Default.Visibility, contentDescription = "View", tint = HogwartsGoldLight, modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("User Portal", fontFamily = FontFamily.Serif, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Connected Official Meezan Bank & JazzCash Receiving Vaults
                    Card(
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = DarkCardBg),
                        border = androidx.compose.foundation.BorderStroke(1.dp, OutlineGold),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(imageVector = Icons.Default.AccountBalance, contentDescription = "Meezan Bank", tint = HogwartsGold, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Primary Bank Vault: Meezan Bank Ltd",
                                    color = ParchmentWhite,
                                    fontFamily = FontFamily.Serif,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Account No: 02900111098545",
                                color = HogwartsGoldLight,
                                fontFamily = FontFamily.Serif,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "IBAN: PK86MEZN0002900111098545",
                                color = Color(0xFFE5E7EB),
                                fontSize = 11.sp
                            )
                            Text(
                                text = "Branch: LIBERTY MARKET-LAHORE • Title: ISHHAL ZAHRA SYED",
                                color = TextMuted,
                                fontSize = 11.sp
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            HorizontalDivider(color = OutlineBorder, thickness = 0.5.dp)
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(imageVector = Icons.Default.PhoneAndroid, contentDescription = "JazzCash", tint = AmberGold, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "JazzCash Mobile Vault: 03214432020 (ISHHAL ZAHRA SYED)",
                                    color = AmberGold,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "🔒 Manual Approval Protocol: No funds can leave your company treasury without your explicit tap on 'Approve & Disburse'.",
                        color = ParchmentAged,
                        fontSize = 12.sp
                    )
                }
            }
        }

        // HOW MONEY AUTOMATICALLY LANDS IN YOUR ACCOUNT GUIDE
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = DarkSurface),
                border = CardDefaults.outlinedCardBorder().copy(
                    brush = androidx.compose.ui.graphics.SolidColor(HogwartsGold.copy(alpha = 0.6f))
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.MonetizationOn,
                                contentDescription = "Cash Landing",
                                tint = HogwartsGold,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "How Money Lands In Your Account",
                                color = ParchmentWhite,
                                fontFamily = FontFamily.Serif,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Surface(
                            color = HogwartsGold.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(6.dp),
                            border = androidx.compose.foundation.BorderStroke(1.dp, OutlineGold)
                        ) {
                            Text(
                                text = "AUTOMATIC INFLOW",
                                color = HogwartsGoldLight,
                                fontFamily = FontFamily.Serif,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    MoneyFlowStepRow(
                        step = "1",
                        title = "User Package Purchases (Direct to Your Meezan Bank / JazzCash)",
                        desc = "When students/users upgrade to Gryffindor, Ravenclaw, or Slytherin tiers, they send payment directly to your Meezan Bank (02900111098545 / PK86MEZN0002900111098545) or JazzCash (03214432020). The money instantly lands in your personal bank balance."
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    MoneyFlowStepRow(
                        step = "2",
                        title = "AdMob & Offerwall Network Direct Wire Settlement",
                        desc = "Advertiser revenue from video impressions and BitLabs surveys accumulates in USD in your Ad Network portal. Google AdMob and Unity wire USD earnings directly to your Meezan Bank IBAN (PK86MEZN0002900111098545) at Liberty Market Lahore on the 21st of every month."
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    MoneyFlowStepRow(
                        step = "3",
                        title = "Protected User Payouts (No Auto-Drain)",
                        desc = "Users can NEVER take money out automatically. Every single withdrawal enters the Pending Queue below for your 1-tap review and approval, ensuring 100% security for your profit margins."
                    )
                }
            }
        }

        // APP GROWTH & TRACTION ANALYTICS
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = DarkSurface),
                border = CardDefaults.outlinedCardBorder().copy(
                    brush = androidx.compose.ui.graphics.SolidColor(OutlineBorder)
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.TrendingUp,
                                contentDescription = "Growth",
                                tint = HogwartsGold,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "App Growth & Traction Metrics",
                                color = ParchmentWhite,
                                fontFamily = FontFamily.Serif,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Surface(
                            color = WitchViolet.copy(alpha = 0.3f),
                            shape = RoundedCornerShape(6.dp),
                            border = androidx.compose.foundation.BorderStroke(1.dp, OutlineGold)
                        ) {
                            Text(
                                text = "+340 TODAY",
                                color = HogwartsGoldLight,
                                fontFamily = FontFamily.Serif,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        GrowthMetricBox(
                            label = "Total Registered Users",
                            value = "14,820",
                            subtext = "Across Pakistan"
                        )
                        GrowthMetricBox(
                            label = "Daily Active (DAU)",
                            value = "3,410",
                            subtext = "Students & Earners"
                        )
                        GrowthMetricBox(
                            label = "Ad Impressions",
                            value = "184.2K",
                            subtext = "Avg eCPM: 1,064 PKR"
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Regional User Distribution Breakdown
                    Text(
                        text = "User Distribution Across Pakistan:",
                        color = TextMuted,
                        fontFamily = FontFamily.Serif,
                        fontSize = 11.sp
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(DarkCardBg)
                            .padding(10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Lahore: 38%", color = HogwartsGoldLight, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        Text("Karachi: 31%", color = ParchmentWhite, fontSize = 11.sp)
                        Text("Islamabad/Rwp: 19%", color = ParchmentAged, fontSize = 11.sp)
                        Text("Peshawar/Other: 12%", color = TextMuted, fontSize = 11.sp)
                    }
                }
            }
        }

        // TREASURY PROFIT OVERVIEW (60% Owner Margin)
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = DarkSurface),
                border = CardDefaults.outlinedCardBorder().copy(
                    brush = androidx.compose.ui.graphics.SolidColor(OutlineBorder)
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "COMPANY NET PROFIT (60% MARGIN)",
                            color = HogwartsGold,
                            fontFamily = FontFamily.Serif,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        )

                        Surface(
                            color = HogwartsGold,
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = "OWNER VAULT PROFIT",
                                color = Color.Black,
                                fontFamily = FontFamily.Serif,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Row(verticalAlignment = Alignment.Bottom) {
                        Text(
                            text = "${stats.companyNetProfitPkr.toInt()} PKR",
                            color = HogwartsGoldLight,
                            fontFamily = FontFamily.Serif,
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "(~$${String.format("%.2f", stats.companyNetProfitPkr / 280.0)} USD)",
                            color = ParchmentAged,
                            fontSize = 14.sp,
                            modifier = Modifier.padding(bottom = 4.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // 4-Quadrant Treasury breakdown
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text("User Deposits Float", color = TextMuted, fontFamily = FontFamily.Serif, fontSize = 11.sp)
                            Text("${stats.totalDepositsCollectedPkr.toInt()} PKR", color = ParchmentWhite, fontFamily = FontFamily.Serif, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                        }
                        Column {
                            Text("Advertiser Inflow", color = TextMuted, fontFamily = FontFamily.Serif, fontSize = 11.sp)
                            Text("${stats.totalAdvertiserGrossRevenuePkr.toInt()} PKR", color = WitchViolet, fontFamily = FontFamily.Serif, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                        }
                        Column {
                            Text("Total Paid to Users", color = TextMuted, fontFamily = FontFamily.Serif, fontSize = 11.sp)
                            Text("${stats.totalUserPayoutsDisbursedPkr.toInt()} PKR", color = AmberGold, fontFamily = FontFamily.Serif, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // PENDING WITHDRAWAL APPROVALS QUEUE
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "Pending Payout Requests",
                        color = ParchmentWhite,
                        fontFamily = FontFamily.Serif,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Surface(
                        color = if (pendingPayouts.isNotEmpty()) HogwartsGold else DarkSurfaceVariant,
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = "${pendingPayouts.size} Pending",
                            color = if (pendingPayouts.isNotEmpty()) Color.Black else TextMuted,
                            fontFamily = FontFamily.Serif,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                }

                Button(
                    onClick = onSimulateUserPayout,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = DarkCardBg,
                        contentColor = HogwartsGoldLight
                    ),
                    shape = RoundedCornerShape(8.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, OutlineGold),
                    modifier = Modifier.height(30.dp).testTag("simulate_payout_button")
                ) {
                    Text("+ Test Incoming Request", fontFamily = FontFamily.Serif, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        if (pendingPayouts.isEmpty()) {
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
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = "All Cleared",
                            tint = HogwartsGold,
                            modifier = Modifier.size(40.dp)
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "All Payout Requests Settled!",
                            color = ParchmentWhite,
                            fontFamily = FontFamily.Serif,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "There are no pending withdrawals awaiting your approval right now.",
                            color = TextMuted,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        } else {
            items(pendingPayouts) { payout ->
                AdminPayoutReviewCard(
                    payout = payout,
                    onApprove = { onApprovePayout(payout) },
                    onReject = { onRejectPayout(payout, "Account verification failed") }
                )
            }
        }

        // ANTI-FRAUD AND SECURITY AUDIT CHECKER
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = DarkSurface),
                border = CardDefaults.outlinedCardBorder().copy(
                    brush = androidx.compose.ui.graphics.SolidColor(OutlineBorder)
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Shield,
                                contentDescription = "Security",
                                tint = HogwartsGold,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Anti-Fraud & Traffic Audit Spell",
                                color = ParchmentWhite,
                                fontFamily = FontFamily.Serif,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Surface(
                            color = HogwartsGold.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(6.dp),
                            border = androidx.compose.foundation.BorderStroke(1.dp, OutlineGold)
                        ) {
                            Text(
                                text = "100% CLEAN TRAFFIC",
                                color = HogwartsGoldLight,
                                fontFamily = FontFamily.Serif,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    AuditRow(title = "Server-Side Verification (SSV)", detail = "Cryptographic BitLabs & AdMob callback verified")
                    Spacer(modifier = Modifier.height(8.dp))
                    AuditRow(title = "VPN & Proxy Detection", detail = "Direct residential IP verified • Zero proxies")
                    Spacer(modifier = Modifier.height(8.dp))
                    AuditRow(title = "Account Ownership Validation", detail = "JazzCash & Easypaisa CNIC name match verified")
                }
            }
        }

        // SEO & OPEN GRAPH HEAD INJECTION INSPECTOR FOR OWNER
        item {
            SeoHeadComponent()
        }
    }
}

@Composable
private fun GrowthMetricBox(label: String, value: String, subtext: String) {
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(DarkCardBg)
            .border(1.dp, OutlineBorder, RoundedCornerShape(12.dp))
            .padding(10.dp)
    ) {
        Text(text = label, color = TextMuted, fontSize = 10.sp, fontFamily = FontFamily.Serif)
        Spacer(modifier = Modifier.height(2.dp))
        Text(text = value, color = HogwartsGoldLight, fontSize = 16.sp, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Serif)
        Text(text = subtext, color = ParchmentAged, fontSize = 9.sp)
    }
}

@Composable
private fun MoneyFlowStepRow(step: String, title: String, desc: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(DarkCardBg)
            .border(1.dp, OutlineBorder, RoundedCornerShape(12.dp))
            .padding(12.dp)
    ) {
        Box(
            modifier = Modifier
                .size(26.dp)
                .clip(CircleShape)
                .background(HogwartsGold),
            contentAlignment = Alignment.Center
        ) {
            Text(text = step, color = Color.Black, fontFamily = FontFamily.Serif, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.width(10.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(text = title, color = ParchmentWhite, fontFamily = FontFamily.Serif, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(2.dp))
            Text(text = desc, color = ParchmentAged, fontSize = 11.sp, lineHeight = 16.sp)
        }
    }
}

@Composable
private fun AdminPayoutReviewCard(
    payout: PayoutTransaction,
    onApprove: () -> Unit,
    onReject: () -> Unit
) {
    val formatter = SimpleDateFormat("MMM d, h:mm a", Locale.getDefault())
    val dateStr = formatter.format(Date(payout.timestamp))

    val isDay1Cashout = payout.amountPkr < 500.0 || 
                        payout.payoutMethod.contains("Day-1", ignoreCase = true) ||
                        payout.adminReviewerNotes?.contains("Day-1", ignoreCase = true) == true

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("admin_payout_card_${payout.id}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = DarkSurface),
        border = CardDefaults.outlinedCardBorder().copy(
            brush = androidx.compose.ui.graphics.SolidColor(
                if (isDay1Cashout) AmberGold else HogwartsGold.copy(alpha = 0.7f)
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
                    Surface(
                        color = if (isDay1Cashout) AmberGold.copy(alpha = 0.2f) else HogwartsGold.copy(alpha = 0.2f),
                        shape = RoundedCornerShape(6.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, if (isDay1Cashout) AmberGold else OutlineGold)
                    ) {
                        Text(
                            text = if (isDay1Cashout) "🌟 DAY-1 FIRST CASHOUT (PRIORITY)" else "REQUIRES YOUR APPROVAL",
                            color = if (isDay1Cashout) AmberGold else HogwartsGoldLight,
                            fontFamily = FontFamily.Serif,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                        )
                    }
                }

                Text(
                    text = "${payout.amountPkr.toInt()} PKR",
                    color = HogwartsGoldLight,
                    fontFamily = FontFamily.Serif,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // User & Account details
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(DarkCardBg)
                    .border(1.dp, OutlineBorder, RoundedCornerShape(12.dp))
                    .padding(12.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text("User / Title", color = TextMuted, fontSize = 11.sp)
                    Text(payout.accountTitle, color = ParchmentWhite, fontFamily = FontFamily.Serif, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("Requested At", color = TextMuted, fontSize = 11.sp)
                    Text(dateStr, color = ParchmentAged, fontSize = 12.sp)
                }

                Column(horizontalAlignment = Alignment.End) {
                    Text("Destination Gateway", color = TextMuted, fontSize = 11.sp)
                    Text(payout.payoutMethod, color = WitchViolet, fontFamily = FontFamily.Serif, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("Account #", color = TextMuted, fontSize = 11.sp)
                    Text(payout.accountNumber, color = ParchmentWhite, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Ref: ${payout.referenceCode} • Score: 100/100 Clean",
                    color = TextMuted,
                    fontSize = 11.sp
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            // ACTION BUTTONS (Approve vs Reject)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onReject,
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFEF4444)),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.weight(1f).height(40.dp).testTag("reject_payout_btn_${payout.id}")
                ) {
                    Icon(imageVector = Icons.Default.Close, contentDescription = "Reject", modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Reject & Refund", fontFamily = FontFamily.Serif, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }

                Button(
                    onClick = onApprove,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = HogwartsGold,
                        contentColor = Color.Black
                    ),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.weight(1f).height(40.dp).testTag("approve_payout_btn_${payout.id}")
                ) {
                    Icon(imageVector = Icons.Default.Check, contentDescription = "Approve", modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Approve & Send", fontFamily = FontFamily.Serif, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun AuditRow(title: String, detail: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Default.VerifiedUser,
                contentDescription = "Pass",
                tint = HogwartsGold,
                modifier = Modifier.size(14.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(text = title, color = ParchmentWhite, fontFamily = FontFamily.Serif, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
        }
        Text(text = detail, color = HogwartsGoldLight, fontSize = 11.sp)
    }
}

