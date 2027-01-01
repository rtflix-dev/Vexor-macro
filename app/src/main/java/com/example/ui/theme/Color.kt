package com.example.ui.theme

import androidx.compose.ui.graphics.Color

enum class AccentPreset(
    val id: String,
    val label: String,
    val primary: Color,
    val primaryDark: Color,
    val accentGlow: Color,
    val darkBg: Color,
    val darkSurface: Color,
    val darkSurfaceVariant: Color,
    val darkOutline: Color,
    val lightBg: Color,
    val lightSurface: Color,
    val lightSurfaceVariant: Color
) {
    EMERALD(
        id = "emerald",
        label = "Emerald",
        primary = Color(0xFF10B981),
        primaryDark = Color(0xFF059669),
        accentGlow = Color(0xFF34D399),
        darkBg = Color(0xFF090F0D),
        darkSurface = Color(0xFF111B18),
        darkSurfaceVariant = Color(0xFF172521),
        darkOutline = Color(0xFF213731),
        lightBg = Color(0xFFF3F8F6),
        lightSurface = Color(0xFFFFFFFF),
        lightSurfaceVariant = Color(0xFFE4F2EC)
    ),
    BLUE(
        id = "blue",
        label = "Blue",
        primary = Color(0xFF2563EB),
        primaryDark = Color(0xFF1D4ED8),
        accentGlow = Color(0xFF60A5FA),
        darkBg = Color(0xFF080D16),
        darkSurface = Color(0xFF101827),
        darkSurfaceVariant = Color(0xFF162236),
        darkOutline = Color(0xFF223452),
        lightBg = Color(0xFFF3F7FC),
        lightSurface = Color(0xFFFFFFFF),
        lightSurfaceVariant = Color(0xFFE3ECFA)
    ),
    CYAN(
        id = "cyan",
        label = "Cyan",
        primary = Color(0xFF06B6D4),
        primaryDark = Color(0xFF0891B2),
        accentGlow = Color(0xFF22D3EE),
        darkBg = Color(0xFF071012),
        darkSurface = Color(0xFF0E1D21),
        darkSurfaceVariant = Color(0xFF14292E),
        darkOutline = Color(0xFF1E3C44),
        lightBg = Color(0xFFF2F9FA),
        lightSurface = Color(0xFFFFFFFF),
        lightSurfaceVariant = Color(0xFFDEF1F5)
    ),
    CRIMSON(
        id = "crimson",
        label = "Crimson",
        primary = Color(0xFFE53935),
        primaryDark = Color(0xFFC62828),
        accentGlow = Color(0xFFFF6E6A),
        darkBg = Color(0xFF110B0B),
        darkSurface = Color(0xFF1B1313),
        darkSurfaceVariant = Color(0xFF261A1A),
        darkOutline = Color(0xFF3B2626),
        lightBg = Color(0xFFFAF4F4),
        lightSurface = Color(0xFFFFFFFF),
        lightSurfaceVariant = Color(0xFFF7E5E5)
    );

    companion object {
        fun fromId(id: String): AccentPreset = entries.firstOrNull { it.id == id } ?: EMERALD
    }
}

val OverlayPaletteColors = listOf(
    Color(0xFF10B981), // Emerald Leaf
    Color(0xFF00E676), // Neon Mint
    Color(0xFF22D3EE), // Cyan
    Color(0xFF2563EB), // Electric Blue
    Color(0xFF38BDF8), // Sky Blue
    Color(0xFFFFFFFF), // Pure White
    Color(0xFFFACC15), // Tactical Yellow
    Color(0xFFFB923C), // Amber Orange
    Color(0xFFFF3B30), // Crimson Red
    Color(0xFFEC4899), // Hot Pink
    Color(0xFFA855F7), // Vivid Purple
    Color(0xFF84CC16), // Lime
    Color(0xFF14B8A6), // Teal
    Color(0xFF94A3B8)  // Slate Silver
)
