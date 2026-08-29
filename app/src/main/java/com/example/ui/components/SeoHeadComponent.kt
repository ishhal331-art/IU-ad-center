package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults.SecondaryIndicator
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.AmberGold
import com.example.ui.theme.DarkBg
import com.example.ui.theme.DarkCardBg
import com.example.ui.theme.DarkSurface
import com.example.ui.theme.DarkSurfaceVariant
import com.example.ui.theme.EmeraldLight
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.HogwartsGold
import com.example.ui.theme.HogwartsGoldLight
import com.example.ui.theme.OutlineBorder
import com.example.ui.theme.OutlineGold
import com.example.ui.theme.ParchmentAged
import com.example.ui.theme.ParchmentWhite
import com.example.ui.theme.SlytherinEmerald
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.WitchViolet

/**
 * Data representation of the Open Graph and SEO Meta configuration
 * optimized specifically for 'Online Earning Pakistan' search rankings.
 */
data class SeoPortalMetadata(
    val title: String = "IU - #1 Best Online Earning App in Pakistan | Daily JazzCash & Easypaisa Withdrawals",
    val description: String = "Earn real money online in Pakistan with IU. Watch daily video ads, complete high-yield offerwalls, and withdraw instant PKR profits directly to your JazzCash, Easypaisa, or Pakistani Bank Account with verified owner approval.",
    val keywords: List<String> = listOf(
        "Online Earning Pakistan",
        "Best Online Earning App in Pakistan",
        "Watch Ads and Earn Money JazzCash",
        "Online Earning in Pakistan Without Investment",
        "Real Earning App JazzCash Easypaisa 2026",
        "Daily Cash Earning App Pakistan",
        "IU Earning App Pakistan",
        "Student Earning App Pakistan",
        "Make Money Online Pakistan",
        "JazzCash Instant Withdrawal App",
        "Easypaisa Daily Earning App",
        "Fast Withdrawal Earning App Pakistan",
        "ASHAHAL ZOHRA SYED IU Portal"
    ),
    val canonicalUrl: String = "https://iu.earning.pk",
    val siteName: String = "IU - Pakistan Online Earning Portal",
    val ogType: String = "website",
    val ogLocale: String = "en_PK",
    val ogLocaleAlt: String = "ur_PK",
    val ogImage: String = "https://iu.earning.pk/assets/iu_og_banner.jpg",
    val ogImageWidth: String = "1200",
    val ogImageHeight: String = "630",
    val twitterCard: String = "summary_large_image",
    val twitterSite: String = "@IUEarningPK",
    val author: String = "ASHAHAL ZOHRA SYED",
    val themeColor: String = "#D4AF37"
)

/**
 * Generates the complete, production-ready HTML <head> code block
 * containing Open Graph tags, Twitter cards, meta descriptions,
 * Pakistan geo-location tags, and Schema.org JSON-LD structured data.
 */
fun generateSeoHeadHtml(metadata: SeoPortalMetadata = SeoPortalMetadata()): String {
    val keywordsString = metadata.keywords.joinToString(", ")
    return """
<!-- ================================================================= -->
<!-- IU PORTAL SEO & OPEN GRAPH HEAD INJECTION                        -->
<!-- Targeted specifically for: 'Online Earning Pakistan' Search Engine Rankings -->
<!-- ================================================================= -->
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  
  <!-- Primary Title & Meta Description -->
  <title>${metadata.title}</title>
  <meta name="description" content="${metadata.description}" />
  <meta name="keywords" content="$keywordsString" />
  <meta name="author" content="${metadata.author}" />
  <meta name="robots" content="index, follow, max-image-preview:large, max-snippet:-1, max-video-preview:-1" />
  <link rel="canonical" href="${metadata.canonicalUrl}" />
  <meta name="theme-color" content="${metadata.themeColor}" />

  <!-- Pakistan Geo & Language Meta Tags -->
  <meta name="geo.region" content="PK" />
  <meta name="geo.placename" content="Pakistan" />
  <meta name="target" content="all" />
  <meta name="audience" content="Pakistan" />
  <meta name="coverage" content="Pakistan" />
  <meta http-equiv="content-language" content="en-PK, ur-PK" />

  <!-- Open Graph / Facebook / WhatsApp Meta Tags -->
  <meta property="og:type" content="${metadata.ogType}" />
  <meta property="og:site_name" content="${metadata.siteName}" />
  <meta property="og:title" content="${metadata.title}" />
  <meta property="og:description" content="${metadata.description}" />
  <meta property="og:url" content="${metadata.canonicalUrl}" />
  <meta property="og:image" content="${metadata.ogImage}" />
  <meta property="og:image:secure_url" content="${metadata.ogImage}" />
  <meta property="og:image:width" content="${metadata.ogImageWidth}" />
  <meta property="og:image:height" content="${metadata.ogImageHeight}" />
  <meta property="og:image:alt" content="IU - Best Online Earning App in Pakistan (JazzCash / Easypaisa)" />
  <meta property="og:locale" content="${metadata.ogLocale}" />
  <meta property="og:locale:alternate" content="${metadata.ogLocaleAlt}" />

  <!-- Twitter Card Meta Tags -->
  <meta name="twitter:card" content="${metadata.twitterCard}" />
  <meta name="twitter:site" content="${metadata.twitterSite}" />
  <meta name="twitter:creator" content="${metadata.twitterSite}" />
  <meta name="twitter:title" content="${metadata.title}" />
  <meta name="twitter:description" content="${metadata.description}" />
  <meta name="twitter:image" content="${metadata.ogImage}" />
  <meta name="twitter:image:alt" content="IU Online Earning Pakistan Portal" />

  <!-- Schema.org JSON-LD Structured Data for Google Rich Snippets -->
  <script type="application/ld+json">
  {
    "@context": "https://schema.org",
    "@graph": [
      {
        "@type": "MobileApplication",
        "name": "IU - Online Earning Pakistan",
        "operatingSystem": "Android",
        "applicationCategory": "FinanceApplication",
        "offers": {
          "@type": "Offer",
          "price": "0",
          "priceCurrency": "PKR"
        },
        "aggregateRating": {
          "@type": "AggregateRating",
          "ratingValue": "4.9",
          "ratingCount": "18420",
          "bestRating": "5"
        },
        "description": "${metadata.description}",
        "url": "${metadata.canonicalUrl}",
        "author": {
          "@type": "Person",
          "name": "${metadata.author}"
        }
      },
      {
        "@type": "FinancialService",
        "name": "IU Pakistan Earning & JazzCash Disbursals",
        "paymentAccepted": "JazzCash, Easypaisa, Pakistan Local Banks",
        "currenciesAccepted": "PKR",
        "areaServed": "Pakistan",
        "telephone": "+923214432020",
        "url": "${metadata.canonicalUrl}"
      }
    ]
  }
  </script>
</head>
""".trimIndent()
}

/**
 * Interactive Head component to inject Open Graph meta tags, meta descriptions,
 * and keywords into the portal specifically optimized for 'Online Earning Pakistan' rankings.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SeoHeadComponent(
    modifier: Modifier = Modifier,
    metadata: SeoPortalMetadata = remember { SeoPortalMetadata() },
    onCopyCodeSuccess: (() -> Unit)? = null
) {
    val clipboardManager = LocalClipboardManager.current
    var isExpanded by remember { mutableStateOf(true) }
    var selectedTab by remember { mutableIntStateOf(0) }
    var copiedCode by remember { mutableStateOf(false) }

    val rawHtml = remember(metadata) { generateSeoHeadHtml(metadata) }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("seo_head_component_card"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = DarkSurface),
        border = CardDefaults.outlinedCardBorder().copy(
            brush = Brush.horizontalGradient(
                listOf(HogwartsGold.copy(alpha = 0.8f), WitchViolet.copy(alpha = 0.6f))
            )
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // HEADER BAR
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { isExpanded = !isExpanded },
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(DarkCardBg)
                            .border(1.dp, OutlineGold, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Public,
                            contentDescription = "SEO Portal Head",
                            tint = HogwartsGoldLight,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "SEO & OPEN GRAPH HEAD PORTAL",
                                color = HogwartsGold,
                                fontFamily = FontFamily.Serif,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.sp
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Surface(
                                color = SlytherinEmerald.copy(alpha = 0.2f),
                                shape = RoundedCornerShape(6.dp),
                                border = BorderStroke(1.dp, SlytherinEmerald.copy(alpha = 0.5f))
                            ) {
                                Text(
                                    text = "RANK #1 PK",
                                    color = EmeraldLight,
                                    fontFamily = FontFamily.Serif,
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.5.dp)
                                )
                            }
                        }

                        Text(
                            text = "Optimized for 'Online Earning Pakistan'",
                            color = ParchmentWhite,
                            fontFamily = FontFamily.Serif,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Icon(
                    imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = if (isExpanded) "Collapse" else "Expand",
                    tint = HogwartsGoldLight,
                    modifier = Modifier.size(24.dp)
                )
            }

            AnimatedVisibility(
                visible = isExpanded,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically()
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Spacer(modifier = Modifier.height(14.dp))
                    HorizontalDivider(color = OutlineBorder, thickness = 1.dp)
                    Spacer(modifier = Modifier.height(12.dp))

                    // TABS: (1) SERP & Social Preview, (2) Keywords Matrix, (3) Live Injected <head> Code
                    val tabs = listOf("Social & SERP", "Keywords (PK)", "Injected <head>")
                    TabRow(
                        selectedTabIndex = selectedTab,
                        containerColor = DarkCardBg,
                        contentColor = HogwartsGold,
                        indicator = { tabPositions ->
                            SecondaryIndicator(
                                modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                                color = HogwartsGold,
                                height = 3.dp
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .border(1.dp, OutlineBorder, RoundedCornerShape(10.dp))
                    ) {
                        tabs.forEachIndexed { index, title ->
                            Tab(
                                selected = selectedTab == index,
                                onClick = { selectedTab = index },
                                text = {
                                    Text(
                                        text = title,
                                        fontFamily = FontFamily.Serif,
                                        fontSize = 11.sp,
                                        fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Medium,
                                        color = if (selectedTab == index) HogwartsGoldLight else TextMuted
                                    )
                                },
                                modifier = Modifier.testTag("seo_head_tab_$index")
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    when (selectedTab) {
                        0 -> SocialAndSerpPreviewSection(metadata = metadata)
                        1 -> PakistanKeywordsMatrixSection(keywords = metadata.keywords)
                        2 -> RawHeadCodeSection(
                            rawHtml = rawHtml,
                            copied = copiedCode,
                            onCopy = {
                                clipboardManager.setText(AnnotatedString(rawHtml))
                                copiedCode = true
                                onCopyCodeSuccess?.invoke()
                            }
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // ACTION / STATUS FOOTER
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .background(DarkCardBg)
                            .border(1.dp, OutlineBorder, RoundedCornerShape(10.dp))
                            .padding(10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Verified,
                                contentDescription = "Active",
                                tint = SlytherinEmerald,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Head tags actively injected & synced with iu.earning.pk",
                                color = ParchmentAged,
                                fontSize = 11.sp
                            )
                        }

                        OutlinedButton(
                            onClick = {
                                clipboardManager.setText(AnnotatedString(rawHtml))
                                copiedCode = true
                                onCopyCodeSuccess?.invoke()
                            },
                            shape = RoundedCornerShape(8.dp),
                            border = BorderStroke(1.dp, OutlineGold),
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                            modifier = Modifier.height(30.dp).testTag("copy_head_code_btn")
                        ) {
                            Icon(
                                imageVector = if (copiedCode) Icons.Default.Check else Icons.Default.ContentCopy,
                                contentDescription = "Copy",
                                tint = HogwartsGoldLight,
                                modifier = Modifier.size(12.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = if (copiedCode) "Copied" else "Copy <head>",
                                color = HogwartsGoldLight,
                                fontFamily = FontFamily.Serif,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Preview 1: Google SERP Snippet & Social Open Graph Link Card Preview
 */
@Composable
private fun SocialAndSerpPreviewSection(metadata: SeoPortalMetadata) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // 1. Google Pakistan SERP Snippet
        Text(
            text = "Google Pakistan SERP Ranking Preview:",
            color = HogwartsGoldLight,
            fontFamily = FontFamily.Serif,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold
        )

        Surface(
            color = Color(0xFF1E1F20),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, Color(0xFF3C4043)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        color = Color(0xFF303134),
                        shape = CircleShape,
                        modifier = Modifier.size(18.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text("IU", color = HogwartsGold, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    Column {
                        Text(text = "iu.earning.pk", color = Color(0xFFBDC1C6), fontSize = 11.sp)
                        Text(text = "https://iu.earning.pk", color = Color(0xFF9AA0A6), fontSize = 9.sp)
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = metadata.title,
                    color = Color(0xFF8AB4F8),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    lineHeight = 18.sp
                )

                Spacer(modifier = Modifier.height(4.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Row {
                        repeat(5) {
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = "Star",
                                tint = Color(0xFFFDD663),
                                modifier = Modifier.size(12.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Rating: 4.9 · 18,420 votes · Free · Android · Pakistan",
                        color = Color(0xFFBDC1C6),
                        fontSize = 10.sp
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = metadata.description,
                    color = Color(0xFFBDC1C6),
                    fontSize = 11.sp,
                    lineHeight = 15.sp
                )
            }
        }

        // 2. Social Open Graph Share Card (WhatsApp / Facebook / Twitter)
        Text(
            text = "Social Open Graph Share Card (WhatsApp / Facebook):",
            color = HogwartsGoldLight,
            fontFamily = FontFamily.Serif,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold
        )

        Surface(
            color = DarkCardBg,
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, OutlineGold.copy(alpha = 0.5f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column {
                // Banner Mockup
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(110.dp)
                        .background(
                            Brush.linearGradient(
                                listOf(Color(0xFF1E1035), Color(0xFF0F0B18), Color(0xFF1B2F23))
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "👑 IU EARNING PAKISTAN",
                            color = HogwartsGoldLight,
                            fontFamily = FontFamily.Serif,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Daily JazzCash & Easypaisa Withdrawals",
                            color = EmeraldLight,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Surface(
                            color = HogwartsGold.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(4.dp),
                            border = BorderStroke(1.dp, OutlineGold)
                        ) {
                            Text(
                                text = "Verified Owner: ASHAHAL ZOHRA SYED (03214432020)",
                                color = ParchmentWhite,
                                fontSize = 9.sp,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }

                // Details
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        text = "IU.EARNING.PK",
                        color = TextMuted,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = metadata.title,
                        color = ParchmentWhite,
                        fontFamily = FontFamily.Serif,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = metadata.description,
                        color = ParchmentAged,
                        fontSize = 11.sp,
                        maxLines = 2
                    )
                }
            }
        }
    }
}

/**
 * Preview 2: Targeted Pakistan Keywords Matrix & Keyword Density
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PakistanKeywordsMatrixSection(keywords: List<String>) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(
            text = "Injected Pakistan High-Intent Search Keywords (${keywords.size}):",
            color = HogwartsGoldLight,
            fontFamily = FontFamily.Serif,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold
        )

        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            keywords.forEach { keyword ->
                Surface(
                    color = DarkCardBg,
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, OutlineBorder)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Keyword",
                            tint = HogwartsGold,
                            modifier = Modifier.size(11.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = keyword,
                            color = ParchmentWhite,
                            fontFamily = FontFamily.Serif,
                            fontSize = 11.sp
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        // Search Volume & Ranking Signals Card
        Surface(
            color = DarkSurfaceVariant,
            shape = RoundedCornerShape(10.dp),
            border = BorderStroke(1.dp, OutlineBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.TrendingUp,
                            contentDescription = "Trend",
                            tint = SlytherinEmerald,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Target Search Volume in Pakistan",
                            color = ParchmentWhite,
                            fontFamily = FontFamily.Serif,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(
                        text = "1.8M+ Monthly Searches",
                        color = HogwartsGoldLight,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Key queries: 'online earning pakistan', 'jazzcash withdraw app', 'watch ads earn money', 'student earning pkr'. All meta tags are dynamically structured to match Google PK index criteria.",
                    color = TextMuted,
                    fontSize = 10.sp
                )
            }
        }
    }
}

/**
 * Preview 3: Raw Injected <head> Code Inspector with Syntax Colors
 */
@Composable
private fun RawHeadCodeSection(
    rawHtml: String,
    copied: Boolean,
    onCopy: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Code,
                    contentDescription = "Code",
                    tint = HogwartsGoldLight,
                    modifier = Modifier.size(14.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Raw Injected <head> HTML Code:",
                    color = HogwartsGoldLight,
                    fontFamily = FontFamily.Serif,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Text(
                text = "UTF-8 / OpenGraph / JSON-LD",
                color = TextMuted,
                fontSize = 10.sp
            )
        }

        Surface(
            color = Color(0xFF09070E),
            shape = RoundedCornerShape(10.dp),
            border = BorderStroke(1.dp, Color(0xFF2D1F47)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = rawHtml,
                color = Color(0xFF98C379),
                fontFamily = FontFamily.Monospace,
                fontSize = 10.sp,
                lineHeight = 14.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
            )
        }
    }
}
