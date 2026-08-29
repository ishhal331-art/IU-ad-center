package com.example.data.model

data class AdCampaign(
    val id: String,
    val title: String,
    val sponsor: String,
    val category: String, // "FinTech", "Cloud AI", "Gaming", "Luxury", "E-Commerce", "Health", "Survey", "Mission"
    val rewardPkr: Double,
    val rewardUsd: Double,
    val durationSeconds: Int,
    val type: String, // "VIDEO", "SURVEY", "OFFERWALL", "MILESTONE"
    val ecpmEstimateUsd: Double,
    val sponsorTagline: String,
    val iconDescription: String,
    val accentHex: Long = 0xFF10B981,
    val interactivePrompt: String = "Watch to earn reward"
)

object SampleCampaigns {
    val allCampaigns = listOf(
        AdCampaign(
            id = "ad_fintech_1",
            title = "AlphaBroker: Zero Fee Stock & ETF Trading",
            sponsor = "AlphaBroker Financial",
            category = "FinTech",
            rewardPkr = 50.0,
            rewardUsd = 0.18,
            durationSeconds = 15,
            type = "VIDEO",
            ecpmEstimateUsd = 145.00,
            sponsorTagline = "Experience ultra-fast execution with zero commissions.",
            iconDescription = "Showcase of real-time stock ticker and gold card",
            accentHex = 0xFF10B981,
            interactivePrompt = "Tap to claim your 50 PKR reward!"
        ),
        AdCampaign(
            id = "ad_ai_1",
            title = "NeuralCore Enterprise AI Copilot",
            sponsor = "NeuralCore AI",
            category = "Cloud AI",
            rewardPkr = 75.0,
            rewardUsd = 0.27,
            durationSeconds = 15,
            type = "VIDEO",
            ecpmEstimateUsd = 180.00,
            sponsorTagline = "Deploy next-generation multimodal LLMs at enterprise scale.",
            iconDescription = "AI neural mesh network with glowing synaptic nodes",
            accentHex = 0xFF6366F1,
            interactivePrompt = "Complete video to claim 75 PKR"
        ),
        AdCampaign(
            id = "ad_card_1",
            title = "Titanium Black Rewards & Airport Lounges",
            sponsor = "Titanium Financial",
            category = "Luxury",
            rewardPkr = 45.0,
            rewardUsd = 0.16,
            durationSeconds = 12,
            type = "VIDEO",
            ecpmEstimateUsd = 135.00,
            sponsorTagline = "Unlimited 5% cashback on global travel & fine dining.",
            iconDescription = "Matte black metallic card reflecting golden light",
            accentHex = 0xFFF59E0B,
            interactivePrompt = "Claim 45 PKR Direct Deposit Reward"
        ),
        AdCampaign(
            id = "ad_cloud_1",
            title = "Quantum Kubernetes Cloud Hosting",
            sponsor = "Quantum Cloud Global",
            category = "Cloud AI",
            rewardPkr = 60.0,
            rewardUsd = 0.21,
            durationSeconds = 15,
            type = "VIDEO",
            ecpmEstimateUsd = 160.00,
            sponsorTagline = "99.999% uptime serverless infrastructure with worldwide CDN.",
            iconDescription = "Holographic server racks and globe data flow",
            accentHex = 0xFF06B6D4,
            interactivePrompt = "Claim 60 PKR Instant Reward"
        ),
        AdCampaign(
            id = "ad_ev_1",
            title = "Apex GT: Autonomous High-Performance EV",
            sponsor = "Apex Motors",
            category = "Automotive",
            rewardPkr = 45.0,
            rewardUsd = 0.16,
            durationSeconds = 10,
            type = "VIDEO",
            ecpmEstimateUsd = 125.00,
            sponsorTagline = "0-60 in 2.1 seconds with 600 miles ultra-fast charge.",
            iconDescription = "Sleek aerodynamic electric hypercar at sunset",
            accentHex = 0xFFEC4899,
            interactivePrompt = "Claim 45 PKR Reward"
        ),
        AdCampaign(
            id = "ad_game_1",
            title = "CyberRealm: Cross-Platform Open World RPG",
            sponsor = "Epic Realm Games",
            category = "Gaming",
            rewardPkr = 40.0,
            rewardUsd = 0.14,
            durationSeconds = 10,
            type = "VIDEO",
            ecpmEstimateUsd = 115.00,
            sponsorTagline = "Explore towering cyberpunk metropolises with ray tracing.",
            iconDescription = "Cyberpunk warrior wielding neon laser blade",
            accentHex = 0xFF8B5CF6,
            interactivePrompt = "Claim 40 PKR Reward"
        )
    )
}
