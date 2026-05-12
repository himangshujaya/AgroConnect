package com.example.agroconnect.model

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

data class ServiceItem(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val color: Color,
    val route: String
)

data class Product(
    val name: String,
    val category: String,
    val price: String,
    val rating: Double,
    val emoji: String
)

data class Article(
    val title: String,
    val readTime: String,
    val tag: String,
    val emoji: String
)

data class PriceStat(
    val crop: String,
    val market: String,
    val price: String,
    val trend: String
)

data class CommunityPost(
    val farmer: String,
    val location: String,
    val message: String,
    val likes: Int,
    val emoji: String
)
