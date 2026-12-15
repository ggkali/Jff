package com.example.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

// Brand & Semantic Palette derived from DevMartZone design tokens
val LightBgBody = Color(0xFFEEF1F7)
val LightBgCard = Color(0xFFFFFFFF)
val LightBgCardElevated = Color(0xFFFAFBFD)
val LightBgPlaceholder = Color(0xFFF1F3F9)
val LightTextHeading = Color(0xFF111827)
val LightTextMain = Color(0xFF374151)
val LightTextMuted = Color(0xFF6B7280)
val LightIndigo = Color(0xFF6366F1)
val LightPink = Color(0xFFEC4899)
val LightPriceRose = Color(0xFFE11D48)
val LightBorderSubtle = Color(0x14111827)

val DarkBgBody = Color(0xFF0B0D12)
val DarkBgCard = Color(0xFF151822)
val DarkBgCardElevated = Color(0xFF1A1E2A)
val DarkBgPlaceholder = Color(0xFF1F2430)
val DarkTextHeading = Color(0xFFF9FAFB)
val DarkTextMain = Color(0xFFD1D5DB)
val DarkTextMuted = Color(0xFF9CA3AF)
val DarkIndigo = Color(0xFF818CF8)
val DarkPink = Color(0xFFF472B6)
val DarkPriceRose = Color(0xFFFB7185)
val DarkBorderSubtle = Color(0x14FFFFFF)

val EmeraldBuy = Color(0xFF10B981)
val EmeraldBuyDark = Color(0xFF059669)
val EmeraldGlowBgStart = Color(0xFF062825)
val EmeraldGlowBgEnd = Color(0xFF093B35)
val EmeraldTextLight = Color(0xFF34D399)
val EmeraldIconLight = Color(0xFF6EE7B7)
val SunGold = Color(0xFFF59E0B)
val SunGoldDark = Color(0xFFFBBF24)
val WhatsAppGreenStart = Color(0xFF25D366)
val WhatsAppGreenEnd = Color(0xFF1EBE57)
val TikTokCyan = Color(0xFF25F4EE)
val TikTokPink = Color(0xFFFE2C55)

@Immutable
data class DevMartColors(
    val isDark: Boolean,
    val bgBody: Color,
    val bgCard: Color,
    val bgCardElevated: Color,
    val bgPlaceholder: Color,
    val textHeading: Color,
    val textMain: Color,
    val textMuted: Color,
    val accentIndigo: Color,
    val accentPink: Color,
    val priceColor: Color,
    val buyGreen: Color,
    val borderSubtle: Color,
    val topBarBg: Color,
    val bottomNavBg: Color,
    val sunColor: Color,
    val moonColor: Color
)

val LightDevMartColors = DevMartColors(
    isDark = false,
    bgBody = LightBgBody,
    bgCard = LightBgCard,
    bgCardElevated = LightBgCardElevated,
    bgPlaceholder = LightBgPlaceholder,
    textHeading = LightTextHeading,
    textMain = LightTextMain,
    textMuted = LightTextMuted,
    accentIndigo = LightIndigo,
    accentPink = LightPink,
    priceColor = LightPriceRose,
    buyGreen = EmeraldBuy,
    borderSubtle = LightBorderSubtle,
    topBarBg = Color(0xEBEEF1F7),
    bottomNavBg = Color(0xF0FFFFFF),
    sunColor = SunGold,
    moonColor = LightIndigo
)

val DarkDevMartColors = DevMartColors(
    isDark = true,
    bgBody = DarkBgBody,
    bgCard = DarkBgCard,
    bgCardElevated = DarkBgCardElevated,
    bgPlaceholder = DarkBgPlaceholder,
    textHeading = DarkTextHeading,
    textMain = DarkTextMain,
    textMuted = DarkTextMuted,
    accentIndigo = DarkIndigo,
    accentPink = DarkPink,
    priceColor = DarkPriceRose,
    buyGreen = EmeraldBuy,
    borderSubtle = DarkBorderSubtle,
    topBarBg = Color(0xEB0B0D12),
    bottomNavBg = Color(0xF0151822),
    sunColor = SunGoldDark,
    moonColor = DarkIndigo
)

val LocalDevMartColors = staticCompositionLocalOf { LightDevMartColors }
