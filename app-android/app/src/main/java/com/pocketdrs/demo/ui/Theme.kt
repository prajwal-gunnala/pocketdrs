package com.pocketdrs.demo.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

object Brand {
    val Navy = Color(0xFF0F172A)
    val Teal = Color(0xFF0D9488)
    val Orange = Color(0xFFEA580C)
    val Slate = Color(0xFF334155)
    val Background = Color(0xFFF8FAFC)
}

private val scheme = lightColorScheme(
    primary = Brand.Teal,
    secondary = Brand.Orange,
    tertiary = Brand.Slate,
    background = Brand.Background,
    surface = Color.White,
    onBackground = Brand.Navy,
    onSurface = Brand.Navy,
)

@Composable
fun PocketDrsTheme(content: @Composable () -> Unit) =
    MaterialTheme(colorScheme = scheme, content = content)
