package com.example.agroconnect.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.agroconnect.ui.components.FloatingEmoji
import com.example.agroconnect.ui.components.GlowBackground
import com.example.agroconnect.viewmodel.AgroUiState

@Composable
fun WeatherScreen(state: AgroUiState, nav: NavController) {
    Scaffold(bottomBar = { BottomNav(nav, "weather") }, containerColor = Color.Transparent) { padding ->
        GlowBackground {
            Column(Modifier.padding(padding).padding(18.dp)) {
                ScreenHeader("Weather", "Forecast and crop advice", nav)
                Spacer(Modifier.height(18.dp))
                Card(shape = RoundedCornerShape(34.dp), colors = CardDefaults.cardColors(Color(0xFFE8F5E9)), elevation = CardDefaults.cardElevation(10.dp), modifier = Modifier.fillMaxWidth().height(260.dp)) {
                    Column(Modifier.fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                        FloatingEmoji("☀️", 72)
                        Text(state.temperature, fontSize = 54.sp, fontWeight = FontWeight.Black, color = Color(0xFF123D18))
                        Text(state.weatherStatus, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2E7D32))
                        Text(state.weatherAdvice, fontSize = 15.sp, color = Color(0xFF607D68))
                    }
                }
                Spacer(Modifier.height(18.dp))
                listOf("Humidity" to "62%", "Wind" to "11 km/h", "Rain Chance" to "8%", "Best Work Time" to "6 AM - 10 AM").forEach { item ->
                    Card(Modifier.fillMaxWidth().padding(vertical = 6.dp), shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(Color.White), elevation = CardDefaults.cardElevation(5.dp)) {
                        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(item.first, Modifier.weight(1f), fontWeight = FontWeight.Bold)
                            Text(item.second, color = Color(0xFF2E7D32), fontWeight = FontWeight.Black)
                        }
                    }
                }
            }
        }
    }
}
