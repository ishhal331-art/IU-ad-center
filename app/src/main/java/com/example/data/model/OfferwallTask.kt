package com.example.data.model

data class OfferwallTask(
    val id: String,
    val provider: String, // "BitLabs", "CPX Research", "Revlum", "Tapjoy", "TheoremReach"
    val title: String,
    val description: String,
    val rewardPkr: Double,
    val rewardUsd: Double,
    val durationMinutes: Int,
    val category: String, // "SURVEY", "APP_INSTALL", "GAME_LEVEL", "FREE_TRIAL"
    val requiredPackageId: String = "OFFERWALL_NONE",
    val questionsCount: Int = 3,
    val accentHex: Long = 0xFF6366F1
)

object SampleOfferwallTasks {
    val tasks = listOf(
        OfferwallTask(
            id = "task_bitlabs_fintech",
            provider = "BitLabs",
            title = "Digital Banking & Crypto Adoption Survey",
            description = "Share consumer opinions on mobile wallets, JazzCash/Easypaisa usage & cross-border remittances.",
            rewardPkr = 850.0,
            rewardUsd = 3.05,
            durationMinutes = 4,
            category = "SURVEY",
            requiredPackageId = "OFFERWALL_NONE",
            questionsCount = 4,
            accentHex = 0xFF10B981
        ),
        OfferwallTask(
            id = "task_cpx_ecommerce",
            provider = "CPX Research",
            title = "Global Online Shopping & Delivery Habits",
            description = "Answer 5 questions regarding your frequency of eCommerce delivery purchases & preferred payment gateways.",
            rewardPkr = 1250.0,
            rewardUsd = 4.45,
            durationMinutes = 5,
            category = "SURVEY",
            requiredPackageId = "OFFERWALL_STARTER_1000",
            questionsCount = 5,
            accentHex = 0xFF3B82F6
        ),
        OfferwallTask(
            id = "task_revlum_app",
            provider = "Revlum",
            title = "Install & Register on Trading Simulator App",
            description = "Download the sponsor app, complete basic account setup, and open one demo stock trade.",
            rewardPkr = 2400.0,
            rewardUsd = 8.55,
            durationMinutes = 6,
            category = "APP_INSTALL",
            requiredPackageId = "OFFERWALL_PRO_3000",
            questionsCount = 2,
            accentHex = 0xFFEC4899
        ),
        OfferwallTask(
            id = "task_tapjoy_game",
            provider = "Tapjoy",
            title = "Reach Castle Level 5 in Realm of Legends",
            description = "Install the sponsored game and upgrade your central citadel to Level 5 within 24 hours.",
            rewardPkr = 3600.0,
            rewardUsd = 12.85,
            durationMinutes = 10,
            category = "GAME_LEVEL",
            requiredPackageId = "OFFERWALL_PRO_3000",
            questionsCount = 1,
            accentHex = 0xFF8B5CF6
        ),
        OfferwallTask(
            id = "task_bitlabs_enterprise",
            provider = "BitLabs",
            title = "Cloud Infrastructure & AI Tools Market Study",
            description = "High-paying B2B IT developer survey on cloud providers, serverless computing and AI copilots.",
            rewardPkr = 5500.0,
            rewardUsd = 19.65,
            durationMinutes = 8,
            category = "SURVEY",
            requiredPackageId = "OFFERWALL_ELITE_6000",
            questionsCount = 6,
            accentHex = 0xFFF59E0B
        )
    )
}
