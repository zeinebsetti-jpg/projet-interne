package com.evently.app.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

val Navy = Color(0xFF1B1F4B)
val NavyDark = Color(0xFF14173A)
val Violet = Color(0xFF7C3AED)
val VioletLight = Color(0xFFEDE9FE)
val Blue = Color(0xFF3B5BDB)
val Bg = Color(0xFFF6F6FB)
val TextDark = Color(0xFF14173A)
val TextGray = Color(0xFF6B7280)
val Green = Color(0xFF16A34A)
val GreenLight = Color(0xFFDCFCE7)
val Red = Color(0xFFDC2626)
val RedLight = Color(0xFFFEE2E2)

val HeaderGradient = Brush.linearGradient(listOf(NavyDark, Navy, Color(0xFF5B2DB5)))
val ButtonGradient = Brush.horizontalGradient(listOf(Violet, Color(0xFF5B21B6)))

@Composable
fun EventlyTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Violet, onPrimary = Color.White,
            background = Bg, surface = Color.White, onBackground = TextDark, onSurface = TextDark
        ),
        content = content
    )
}
