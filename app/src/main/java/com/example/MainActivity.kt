package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Loyalty
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material.icons.outlined.AdminPanelSettings
import androidx.compose.material.icons.outlined.Dashboard
import androidx.compose.material.icons.outlined.Loyalty
import androidx.compose.material.icons.outlined.PlayCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.DailyAdPackage
import com.example.data.model.OfferwallPackage
import com.example.data.model.OfferwallTask
import com.example.data.model.SampleCampaigns
import com.example.ui.AdRewardsViewModel
import com.example.ui.components.AddBankDialog
import com.example.ui.components.AdPlayerDialog
import com.example.ui.components.GoalSettingDialog
import com.example.ui.components.OfferwallPlayerDialog
import com.example.ui.components.PackageUpgradeDialog
import com.example.ui.components.PayoutConfirmDialog
import com.example.ui.components.SecretAdminDialog
import com.example.ui.screens.AdCampaignsScreen
import com.example.ui.screens.AdminPortalScreen
import com.example.ui.screens.BankPayoutsScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.PackagesScreen
import com.example.ui.theme.DarkBg
import com.example.ui.theme.DarkSurface
import com.example.ui.theme.EmeraldLight
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {

    private val viewModel: AdRewardsViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme(darkTheme = true) {
                AdRewardsApp(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun AdRewardsApp(viewModel: AdRewardsViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val activeAdSession by viewModel.activeAdSession.collectAsStateWithLifecycle()
    val selectedTab by viewModel.selectedTab.collectAsStateWithLifecycle()
    val showManualPayoutDialog by viewModel.showManualPayoutDialog.collectAsStateWithLifecycle()
    val showAddBankDialog by viewModel.showAddBankDialog.collectAsStateWithLifecycle()
    val showGoalSettingDialog by viewModel.showGoalSettingDialog.collectAsStateWithLifecycle()
    val showSecretAdminDialog by viewModel.showSecretAdminLoginDialog.collectAsStateWithLifecycle()
    val isOwnerAdminUnlocked by viewModel.isOwnerAdminUnlocked.collectAsStateWithLifecycle()
    val snackbarMsg by viewModel.snackbarMessage.collectAsStateWithLifecycle()

    var activeOfferwallTask by remember { mutableStateOf<OfferwallTask?>(null) }
    var selectedUpgradeDailyPkg by remember { mutableStateOf<DailyAdPackage?>(null) }
    var selectedUpgradeOfferwallPkg by remember { mutableStateOf<OfferwallPackage?>(null) }

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(snackbarMsg) {
        snackbarMsg?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearSnackbar()
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = DarkBg,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        bottomBar = {
            NavigationBar(
                containerColor = DarkSurface,
                tonalElevation = 8.dp,
                modifier = Modifier
                    .windowInsetsPadding(WindowInsets.navigationBars)
                    .testTag("main_bottom_nav")
            ) {
                val navItems = listOf(
                    Triple("Dashboard", Icons.Filled.Dashboard, Icons.Outlined.Dashboard),
                    Triple("Watch & Earn", Icons.Filled.PlayCircle, Icons.Outlined.PlayCircle),
                    Triple("Packages", Icons.Filled.Loyalty, Icons.Outlined.Loyalty),
                    Triple("Withdraw", Icons.Filled.AccountBalance, Icons.Outlined.AccountBalance),
                    Triple(
                        if (isOwnerAdminUnlocked) "Owner Desk" else "Admin Access",
                        Icons.Filled.AdminPanelSettings,
                        Icons.Outlined.AdminPanelSettings
                    )
                )

                navItems.forEachIndexed { index, (label, filledIcon, outlinedIcon) ->
                    val isSelected = selectedTab == index
                    NavigationBarItem(
                        selected = isSelected,
                        onClick = {
                            if (index == 4 && !isOwnerAdminUnlocked) {
                                viewModel.openSecretAdminDialog()
                            } else {
                                viewModel.selectTab(index)
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = if (isSelected) filledIcon else outlinedIcon,
                                contentDescription = label
                            )
                        },
                        label = {
                            Text(
                                text = label,
                                fontSize = 10.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color.Black,
                            selectedTextColor = EmeraldLight,
                            indicatorColor = EmeraldPrimary,
                            unselectedIconColor = Color(0xFF9CA3AF),
                            unselectedTextColor = Color(0xFF9CA3AF)
                        ),
                        modifier = Modifier.testTag("nav_tab_$index")
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (selectedTab) {
                0 -> DashboardScreen(
                    uiState = uiState,
                    onWatchQuickAd = {
                        val firstVideo = SampleCampaigns.allCampaigns.firstOrNull { it.type == "VIDEO" }
                            ?: SampleCampaigns.allCampaigns.first()
                        viewModel.startAdWatchSession(firstVideo)
                    },
                    onClaimDailyStreak = { viewModel.claimDailyStreakBonus() },
                    onOpenManualCashout = { viewModel.openManualPayoutDialog() },
                    onNavigateToCampaigns = { viewModel.selectTab(1) },
                    onNavigateToPackages = { viewModel.selectTab(2) },
                    onNavigateToBank = { viewModel.selectTab(3) },
                    onOpenAdminPortal = {
                        if (isOwnerAdminUnlocked) {
                            viewModel.selectTab(4)
                        } else {
                            viewModel.openSecretAdminDialog()
                        }
                    },
                    onOpenGoalSettings = { viewModel.openGoalSettingDialog() }
                )
                1 -> AdCampaignsScreen(
                    uiState = uiState,
                    onStartCampaign = { campaign ->
                        viewModel.startAdWatchSession(campaign)
                    },
                    onStartOfferwallTask = { task ->
                        activeOfferwallTask = task
                    },
                    onActivateTurboMultiplier = {
                        viewModel.activateTurboBoost()
                    }
                )
                2 -> PackagesScreen(
                    uiState = uiState,
                    onSelectDailyPackage = { pkg ->
                        selectedUpgradeDailyPkg = pkg
                        selectedUpgradeOfferwallPkg = null
                    },
                    onSelectOfferwallPackage = { pkg ->
                        selectedUpgradeOfferwallPkg = pkg
                        selectedUpgradeDailyPkg = null
                    }
                )
                3 -> BankPayoutsScreen(
                    uiState = uiState,
                    onOpenManualCashout = { viewModel.openManualPayoutDialog() },
                    onOpenAddBank = { viewModel.openAddBankDialog() },
                    onSetDefaultBank = { accountId ->
                        viewModel.setDefaultBank(accountId)
                    },
                    onDeleteBank = { account ->
                        viewModel.deleteBank(account)
                    },
                    onOpenAdminPortal = {
                        if (isOwnerAdminUnlocked) {
                            viewModel.selectTab(4)
                        } else {
                            viewModel.openSecretAdminDialog()
                        }
                    }
                )
                4 -> AdminPortalScreen(
                    uiState = uiState,
                    onApprovePayout = { payout ->
                        viewModel.adminApprovePayout(payout)
                    },
                    onRejectPayout = { payout, reason ->
                        viewModel.adminRejectPayout(payout, reason)
                    },
                    onSimulateUserPayout = { viewModel.simulateIncomingUserPayoutRequest() },
                    onSwitchToUserMode = { viewModel.logoutAdmin() }
                )
            }
        }

        // Active Ad Session Player Dialog
        activeAdSession?.let { session ->
            AdPlayerDialog(
                session = session,
                onClaimReward = { viewModel.claimAdReward() },
                onFastSkip = { viewModel.fastSkipForTesting() },
                onClose = { viewModel.cancelAdSession() }
            )
        }

        // Active Offerwall Survey/Mission Player Dialog
        activeOfferwallTask?.let { task ->
            OfferwallPlayerDialog(
                task = task,
                multiplier = uiState.activeOfferwallPackage.surveyMultiplier,
                onCompleteTask = { completedTask, rewardPkr ->
                    viewModel.completeOfferwallTask(completedTask, rewardPkr)
                    activeOfferwallTask = null
                },
                onDismiss = { activeOfferwallTask = null }
            )
        }

        // Package Upgrade Dialog
        if (selectedUpgradeDailyPkg != null || selectedUpgradeOfferwallPkg != null) {
            PackageUpgradeDialog(
                dailyPackage = selectedUpgradeDailyPkg,
                offerwallPackage = selectedUpgradeOfferwallPkg,
                onConfirmUpgrade = { packageId, isOfferwall, trxId ->
                    if (isOfferwall) {
                        viewModel.upgradeOfferwallPackage(packageId, trxId)
                    } else {
                        viewModel.upgradeDailyPackage(packageId, trxId)
                    }
                    selectedUpgradeDailyPkg = null
                    selectedUpgradeOfferwallPkg = null
                },
                onDismiss = {
                    selectedUpgradeDailyPkg = null
                    selectedUpgradeOfferwallPkg = null
                }
            )
        }

        // Manual Payout Request Dialog (Min 500 PKR, enters Pending Owner Approval)
        if (showManualPayoutDialog) {
            PayoutConfirmDialog(
                availableBalancePkr = uiState.availableBalancePkr,
                bankAccounts = uiState.bankAccounts,
                defaultBank = uiState.defaultBank,
                onConfirmPayout = { amountPkr, bank, speed ->
                    viewModel.triggerManualCashout(amountPkr, bank, speed)
                },
                onDismiss = { viewModel.closeManualPayoutDialog() }
            )
        }

        // Add Payout Account Dialog (JazzCash / Easypaisa / Bank)
        if (showAddBankDialog) {
            AddBankDialog(
                onAddBank = { bankName, holder, accountNum, routing, type ->
                    viewModel.addNewBankAccount(bankName, holder, accountNum, routing, type)
                },
                onDismiss = { viewModel.closeAddBankDialog() }
            )
        }

        // Goal Setting Dialog
        if (showGoalSettingDialog) {
            GoalSettingDialog(
                currentGoalPkr = uiState.dailyGoalPkr,
                onSaveGoal = { goal ->
                    viewModel.setDailyGoal(goal)
                },
                onDismiss = { viewModel.closeGoalSettingDialog() }
            )
        }

        // Secret Admin Authentication Dialog
        if (showSecretAdminDialog) {
            SecretAdminDialog(
                onUnlockAdmin = { passcode ->
                    viewModel.authenticateSecretAdmin(passcode)
                },
                onDismiss = { viewModel.closeSecretAdminDialog() }
            )
        }
    }
}
