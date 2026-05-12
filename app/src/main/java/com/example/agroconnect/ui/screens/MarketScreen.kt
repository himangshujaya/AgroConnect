package com.example.agroconnect.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.agroconnect.ui.components.GlowBackground
import com.example.agroconnect.viewmodel.AgroUiState

@Composable
fun MarketScreen(state: AgroUiState, nav: NavController) {
    Scaffold(bottomBar = { BottomNav(nav, "market") }, containerColor = Color.Transparent) { padding ->
        GlowBackground {
            LazyColumn(Modifier.padding(padding).padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                item { ScreenHeader("Marketplace", "Buy farming products", nav) }
                items(state.products) { p ->
                    Card(shape = RoundedCornerShape(26.dp), colors = CardDefaults.cardColors(Color.White), elevation = CardDefaults.cardElevation(6.dp)) {
                        Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(p.emoji, fontSize = 44.sp)
                            Spacer(Modifier.width(14.dp))
                            Column(Modifier.weight(1f)) {
                                Text(p.name, fontSize = 18.sp, fontWeight = FontWeight.Black)
                                Text(p.category, color = Color.Gray)
                                Text("⭐ ${p.rating}", color = Color(0xFFFFA000))
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text(p.price, fontSize = 18.sp, fontWeight = FontWeight.Black, color = Color(0xFF2E7D32))
                                Button(onClick = {}, shape = RoundedCornerShape(14.dp)) { Icon(Icons.Default.ShoppingCart, null); Spacer(Modifier.width(4.dp)); Text("Add") }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ScreenHeader(title: String, subtitle: String, nav: NavController) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        IconButton(onClick = { nav.popBackStack() }) { Icon(Icons.Default.ArrowBack, null) }
        Column { Text(title, fontSize = 28.sp, fontWeight = FontWeight.Black, color = Color(0xFF123D18)); Text(subtitle, color = Color(0xFF607D68)) }
    }
}
