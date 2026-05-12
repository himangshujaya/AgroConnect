package com.example.agroconnect.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Send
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
fun CommunityScreen(state: AgroUiState, nav: NavController) {
    Scaffold(bottomBar = { BottomNav(nav, "community") }, containerColor = Color.Transparent) { padding ->
        GlowBackground {
            LazyColumn(Modifier.padding(padding).padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                item { ScreenHeader("Community", "Connect with farmers", nav) }
                item {
                    Card(shape = RoundedCornerShape(26.dp), colors = CardDefaults.cardColors(Color(0xFFE8F5E9))) {
                        Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text("Ask a farming question...", Modifier.weight(1f), color = Color(0xFF607D68))
                            FilledIconButton(onClick = {}) { Icon(Icons.Default.Send, null) }
                        }
                    }
                }
                items(state.posts) { post ->
                    Card(shape = RoundedCornerShape(26.dp), colors = CardDefaults.cardColors(Color.White), elevation = CardDefaults.cardElevation(6.dp)) {
                        Column(Modifier.padding(16.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(post.emoji, fontSize = 38.sp)
                                Spacer(Modifier.width(12.dp))
                                Column(Modifier.weight(1f)) { Text(post.farmer, fontWeight = FontWeight.Black, fontSize = 18.sp); Text(post.location, color = Color.Gray) }
                            }
                            Spacer(Modifier.height(12.dp))
                            Text(post.message, fontSize = 15.sp, lineHeight = 21.sp)
                            Spacer(Modifier.height(12.dp))
                            AssistChip(onClick = {}, label = { Text("${post.likes} likes") }, leadingIcon = { Icon(Icons.Default.Favorite, null, tint = Color(0xFFD84315)) })
                        }
                    }
                }
            }
        }
    }
}
