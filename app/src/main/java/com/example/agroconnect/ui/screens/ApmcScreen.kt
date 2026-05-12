package com.example.agroconnect.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.agroconnect.ui.components.GlowBackground
import com.example.agroconnect.viewmodel.AgroUiState

@Composable
fun ApmcScreen(state: AgroUiState, nav: NavController) {
    Scaffold(containerColor = Color.Transparent) { padding ->
        GlowBackground {
            LazyColumn(Modifier.padding(padding).padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                item { ScreenHeader("APMC Stats", "Sample mandi price dashboard", nav) }
                item { PriceWaveCard() }
                items(state.prices) { p -> PriceMiniCard(p.crop, p.market, p.price, p.trend) }
            }
        }
    }
}

@Composable
fun PriceWaveCard() {
    val infinite = rememberInfiniteTransition(label = "wave")
    val phase by infinite.animateFloat(0f, 1f, infiniteRepeatable(tween(1800), RepeatMode.Restart), label = "phase")
    Card(shape = RoundedCornerShape(30.dp), colors = CardDefaults.cardColors(Color(0xFFE8F5E9)), elevation = CardDefaults.cardElevation(8.dp), modifier = Modifier.fillMaxWidth().height(190.dp)) {
        Column(Modifier.padding(18.dp)) {
            Text("Market Activity", fontSize = 21.sp, fontWeight = FontWeight.Black, color = Color(0xFF123D18))
            Text("Animated sample chart for crop price movement", color = Color(0xFF607D68))
            Canvas(Modifier.fillMaxWidth().height(115.dp).padding(top = 12.dp)) {
                val points = List(7) { i ->
                    Offset(x = i * size.width / 6f, y = size.height * (.65f - .25f * kotlin.math.sin((i + phase * 4) * 1.2f)).toFloat())
                }
                for (i in 0 until points.lastIndex) drawLine(Color(0xFF2E7D32), points[i], points[i + 1], strokeWidth = 8f)
                points.forEach { drawCircle(Color(0xFFFFB300), 10f, it) }
            }
        }
    }
}
