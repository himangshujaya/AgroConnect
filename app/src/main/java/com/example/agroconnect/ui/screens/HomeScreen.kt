package com.example.agroconnect.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.agroconnect.navigation.Routes
import com.example.agroconnect.ui.components.*
import com.example.agroconnect.viewmodel.AgroUiState
import kotlinx.coroutines.delay

@Composable
fun HomeScreen(state: AgroUiState, nav: NavController) {
    var show by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { delay(180); show = true }
    Scaffold(bottomBar = { BottomNav(nav, Routes.HOME) }, containerColor = Color.Transparent) { padding ->
        GlowBackground {
            Column(
                Modifier
                    .padding(padding)
                    .padding(18.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                AnimatedVisibility(show, enter = fadeIn() + slideInVertically { -80 }) {
                    PremiumTopBar("AgroConnect", "One stop application for farmers")
                }
                Spacer(Modifier.height(18.dp))
                WeatherHero(state, onClick = { nav.navigate(Routes.WEATHER) })
                Spacer(Modifier.height(22.dp))
                Text("Farmer Services", fontSize = 22.sp, fontWeight = FontWeight.Black, color = Color(0xFF123D18))
                Spacer(Modifier.height(12.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                    items(state.services) { s ->
                        AnimatedServiceCard(s.title, s.subtitle, s.icon, s.color) { nav.navigate(s.route) }
                    }
                }
                Spacer(Modifier.height(24.dp))
                SectionHeader("Mandi Price Highlights", "View all", { nav.navigate(Routes.APMC) })
                state.prices.take(3).forEach { p ->
                    PriceMiniCard(p.crop, p.market, p.price, p.trend)
                }
                Spacer(Modifier.height(80.dp))
            }
        }
    }
}

@Composable
fun WeatherHero(state: AgroUiState, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(32.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9)),
        elevation = CardDefaults.cardElevation(10.dp),
        modifier = Modifier.fillMaxWidth().height(172.dp)
    ) {
        Row(Modifier.fillMaxSize().padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("Namaste, ${state.farmerName} 👨‍🌾", fontSize = 22.sp, fontWeight = FontWeight.Black, color = Color(0xFF123D18))
                Text("${state.location} • ${state.temperature} • ${state.weatherStatus}", color = Color(0xFF33691E), fontSize = 14.sp)
                Spacer(Modifier.height(12.dp))
                Text(state.weatherAdvice, color = Color(0xFF1B5E20), fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(12.dp))
                AssistChip(onClick = onClick, label = { Text("Open forecast") }, leadingIcon = { Icon(Icons.Default.Cloud, null) })
            }
            FloatingEmoji("☀️", 58)
        }
    }
}

@Composable
fun SectionHeader(title: String, action: String, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text(title, modifier = Modifier.weight(1f), fontSize = 21.sp, fontWeight = FontWeight.Black, color = Color(0xFF123D18))
        TextButton(onClick) { Text(action) }
    }
}

@Composable
fun PriceMiniCard(crop: String, market: String, price: String, trend: String) {
    Card(Modifier.fillMaxWidth().padding(vertical = 6.dp), shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(Color.White), elevation = CardDefaults.cardElevation(5.dp)) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("🌾", fontSize = 30.sp)
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) { Text(crop, fontWeight = FontWeight.Bold, fontSize = 17.sp); Text(market, color = Color.Gray) }
            Column(horizontalAlignment = Alignment.End) { Text(price, fontWeight = FontWeight.Black, color = Color(0xFF2E7D32)); Text(trend, color = if (trend.startsWith("+")) Color(0xFF2E7D32) else Color(0xFFD84315)) }
        }
    }
}

@Composable
fun BottomNav(nav: NavController, selected: String) {
    NavigationBar(containerColor = Color.White, tonalElevation = 12.dp) {
        val items = listOf(
            Triple(Routes.HOME, "Home", Icons.Default.Home),
            Triple(Routes.MARKET, "Market", Icons.Default.Storefront),
            Triple(Routes.COMMUNITY, "Social", Icons.Default.Groups),
            Triple(Routes.WEATHER, "Weather", Icons.Default.Cloud)
        )
        items.forEach { item ->
            NavigationBarItem(
                selected = selected == item.first,
                onClick = { if (selected != item.first) nav.navigate(item.first) },
                icon = { Icon(item.third, null) },
                label = { Text(item.second) }
            )
        }
    }
}
