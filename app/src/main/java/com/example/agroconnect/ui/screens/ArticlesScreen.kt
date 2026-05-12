package com.example.agroconnect.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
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
fun ArticlesScreen(state: AgroUiState, nav: NavController) {
    Scaffold(containerColor = Color.Transparent) { padding ->
        GlowBackground {
            LazyColumn(Modifier.padding(padding).padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                item { ScreenHeader("Articles", "Simple farming knowledge", nav) }
                items(state.articles) { article ->
                    Card(shape = RoundedCornerShape(28.dp), colors = CardDefaults.cardColors(Color.White), elevation = CardDefaults.cardElevation(6.dp)) {
                        Row(Modifier.fillMaxWidth().padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(article.emoji, fontSize = 46.sp)
                            Spacer(Modifier.width(14.dp))
                            Column(Modifier.weight(1f)) {
                                AssistChip(onClick = {}, label = { Text(article.tag) })
                                Text(article.title, fontSize = 19.sp, fontWeight = FontWeight.Black, lineHeight = 24.sp)
                                Text(article.readTime, color = Color.Gray)
                            }
                            IconButton(onClick = {}) { Icon(Icons.Default.Bookmark, null, tint = Color(0xFF2E7D32)) }
                        }
                    }
                }
            }
        }
    }
}
