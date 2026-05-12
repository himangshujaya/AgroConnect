package com.example.agroconnect.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val AgroGreen = Color(0xFF2E7D32)
val AgroDarkGreen = Color(0xFF123D18)
val AgroCream = Color(0xFFFFFBF0)
val AgroCard = Color(0xFFFFFFFF)
val AgroYellow = Color(0xFFFFB300)

@Composable
fun AgroConnectTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = AgroGreen,
            secondary = AgroYellow,
            background = AgroCream,
            surface = AgroCard,
            onPrimary = Color.White,
            onBackground = AgroDarkGreen,
            onSurface = Color(0xFF203124)
        ),
        typography = Typography(),
        content = content
    )
}
