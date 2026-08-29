package com.example.data.model

data class DailyAdPackage(
    val id: String,
    val name: String,
    val pricePkr: Double,
    val dailyAdLimit: Int,
    val rewardPerAdPkr: Double,
    val dailyEarningPotentialPkr: Double,
    val payoutCycle: String = "Fast (Upon 500 PKR Threshold)",
    val badge: String? = null,
    val accentColorHex: Long = 0xFF10B981,
    val isPopular: Boolean = false,
    val description: String
)

data class OfferwallPackage(
    val id: String,
    val name: String,
    val pricePkr: Double,
    val allowedProviders: List<String>, // "BitLabs", "CPX Research", "Revlum", "Tapjoy"
    val surveyMultiplier: Double,
    val minEarningPerTaskPkr: Double,
    val maxEarningPerTaskPkr: Double,
    val payoutCycle: String = "Net-7 (Weekly Admin Settlement Review)",
    val badge: String? = null,
    val accentColorHex: Long = 0xFF6366F1,
    val description: String
)

object PackageCatalog {
    val dailyAdPackages = listOf(
        DailyAdPackage(
            id = "TIER_FREE",
            name = "Free Explorer",
            pricePkr = 0.0,
            dailyAdLimit = 8,
            rewardPerAdPkr = 25.0,
            dailyEarningPotentialPkr = 200.0,
            payoutCycle = "Fast (Min 500 PKR)",
            description = "Standard ad tier with zero deposit. Watch 8 sponsored videos daily to earn 200 PKR/day.",
            accentColorHex = 0xFF6B7280
        ),
        DailyAdPackage(
            id = "TIER_STARTER_500",
            name = "Starter Booster",
            pricePkr = 500.0,
            dailyAdLimit = 15,
            rewardPerAdPkr = 40.0,
            dailyEarningPotentialPkr = 600.0,
            payoutCycle = "Fast (Min 500 PKR)",
            badge = "120% DAILY ROI",
            isPopular = true,
            description = "15 high-eCPM videos daily. Earn 600 PKR/day (recovers deposit on Day 1!) with 18,000 PKR/month potential.",
            accentColorHex = 0xFF10B981
        ),
        DailyAdPackage(
            id = "TIER_BASIC_1000",
            name = "Silver Daily",
            pricePkr = 1000.0,
            dailyAdLimit = 25,
            rewardPerAdPkr = 65.0,
            dailyEarningPotentialPkr = 1625.0,
            payoutCycle = "Fast Daily Threshold",
            badge = "BEST SELLER",
            description = "25 premium videos daily. Earn 1,625 PKR daily (48,750 PKR/month) with fast owner approval.",
            accentColorHex = 0xFF3B82F6
        ),
        DailyAdPackage(
            id = "TIER_PRO_2500",
            name = "Gold Executive",
            pricePkr = 2500.0,
            dailyAdLimit = 40,
            rewardPerAdPkr = 110.0,
            dailyEarningPotentialPkr = 4400.0,
            payoutCycle = "Priority Fast Approval",
            badge = "HIGH RETURN",
            description = "40 top-tier international video ads daily. Yields 4,400 PKR/day (132,000 PKR/month potential).",
            accentColorHex = 0xFFF59E0B
        ),
        DailyAdPackage(
            id = "TIER_ELITE_5000",
            name = "Diamond Elite",
            pricePkr = 5000.0,
            dailyAdLimit = 60,
            rewardPerAdPkr = 175.0,
            dailyEarningPotentialPkr = 10500.0,
            payoutCycle = "VIP Fast Approval",
            badge = "MAX PROFIT",
            description = "60 high-yield sponsor campaigns daily. Yields 10,500 PKR/day (315,000 PKR/month potential).",
            accentColorHex = 0xFF8B5CF6
        )
    )

    val offerwallPackages = listOf(
        OfferwallPackage(
            id = "OFFERWALL_NONE",
            name = "Basic Offerwall",
            pricePkr = 0.0,
            allowedProviders = listOf("BitLabs (Limited)"),
            surveyMultiplier = 1.0,
            minEarningPerTaskPkr = 250.0,
            maxEarningPerTaskPkr = 500.0,
            payoutCycle = "Standard Admin Review",
            description = "Access standard market surveys with 250 - 500 PKR payouts per completed response.",
            accentColorHex = 0xFF6B7280
        ),
        OfferwallPackage(
            id = "OFFERWALL_STARTER_1000",
            name = "BitLabs & CPX Survey Pro",
            pricePkr = 1000.0,
            allowedProviders = listOf("BitLabs Surveys", "CPX Research"),
            surveyMultiplier = 1.5,
            minEarningPerTaskPkr = 650.0,
            maxEarningPerTaskPkr = 1800.0,
            payoutCycle = "Net-7 (Weekly Approval Clearance)",
            badge = "1.5X BOOST",
            description = "Access global FMCG & market research surveys. Earn 650 - 1,800 PKR per task with 1.5x multiplier.",
            accentColorHex = 0xFF6366F1
        ),
        OfferwallPackage(
            id = "OFFERWALL_PRO_3000",
            name = "Revlum & Tapjoy App Tester",
            pricePkr = 3000.0,
            allowedProviders = listOf("BitLabs", "CPX Research", "Revlum Offers", "Tapjoy Games"),
            surveyMultiplier = 2.0,
            minEarningPerTaskPkr = 1500.0,
            maxEarningPerTaskPkr = 4500.0,
            payoutCycle = "Weekly Priority Review",
            badge = "2.0X BOOST",
            description = "Test fintech apps, play sponsor game milestones (1,500 - 4,500 PKR / task). Requires admin verification.",
            accentColorHex = 0xFFEC4899
        ),
        OfferwallPackage(
            id = "OFFERWALL_ELITE_6000",
            name = "Global Multi-Network Master",
            pricePkr = 6000.0,
            allowedProviders = listOf("BitLabs", "CPX Research", "Revlum", "Tapjoy", "TheoremReach VIP"),
            surveyMultiplier = 3.0,
            minEarningPerTaskPkr = 3000.0,
            maxEarningPerTaskPkr = 10000.0,
            payoutCycle = "VIP Net-7 Settlement",
            badge = "3.0X MAX YIELD",
            description = "Full unthrottled access to Tier-1 international offerwalls. High-ticket sponsor missions up to 10,000 PKR each.",
            accentColorHex = 0xFFF59E0B
        )
    )
}
