package com.example.pieguesser.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val LightColors = lightColorScheme(
    primary = BakeryOrange,
    onPrimary = BakeryCream,
    secondary = BakeryBrown,
    background = BakeryCream,
    onBackground = BakeryDarkText,
    surface = BakeryCream,
    onSurface = BakeryDarkText
)

@Composable
fun BakeryTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = BakeryTypography,
        content = content
    )
}
