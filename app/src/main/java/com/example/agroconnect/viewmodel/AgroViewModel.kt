package com.example.agroconnect.viewmodel

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import com.example.agroconnect.model.*

@Immutable
data class AgroUiState(
    val farmerName: String = "Himangshu",
    val location: String = "Delhi NCR",
    val temperature: String = "29°C",
    val weatherStatus: String = "Sunny",
    val weatherAdvice: String = "Good time for irrigation before evening",
    val services: List<ServiceItem> = emptyList(),
    val products: List<Product> = emptyList(),
    val articles: List<Article> = emptyList(),
    val prices: List<PriceStat> = emptyList(),
    val posts: List<CommunityPost> = emptyList()
)

class AgroViewModel : ViewModel() {
    val state = AgroUiState(
        services = listOf(
            ServiceItem("Marketplace", "Seeds, tools, fertilizers", Icons.Default.Storefront, Color(0xFF2E7D32), "market"),
            ServiceItem("Community", "Ask farmers nearby", Icons.Default.Groups, Color(0xFF0288D1), "community"),
            ServiceItem("Articles", "Learn better farming", Icons.Default.Article, Color(0xFFFFA000), "articles"),
            ServiceItem("APMC Stats", "Live mandi prices", Icons.Default.BarChart, Color(0xFF8E24AA), "apmc"),
            ServiceItem("Weather", "Forecast & crop advice", Icons.Default.WbSunny, Color(0xFF00ACC1), "weather"),
            ServiceItem("Crop Doctor", "Disease guidance", Icons.Default.HealthAndSafety, Color(0xFFD84315), "articles")
        ),
        products = listOf(
            Product("Hybrid Tomato Seeds", "Seeds", "₹249", 4.7, "🍅"),
            Product("Organic Fertilizer", "Fertilizer", "₹599", 4.5, "🌱"),
            Product("Drip Irrigation Kit", "Tools", "₹1,299", 4.8, "💧"),
            Product("Neem Oil Spray", "Protection", "₹199", 4.4, "🛡️")
        ),
        articles = listOf(
            Article("How to improve soil health naturally", "5 min read", "Soil", "🌾"),
            Article("Smart irrigation tips for summer", "4 min read", "Water", "💧"),
            Article("Protect tomato crops from common pests", "6 min read", "Crop Care", "🍅"),
            Article("Best practices for organic farming", "7 min read", "Organic", "🌱")
        ),
        prices = listOf(
            PriceStat("Rice", "Azadpur", "₹2,420/q", "+3.4%"),
            PriceStat("Wheat", "Narela", "₹2,255/q", "+1.1%"),
            PriceStat("Tomato", "Okhla", "₹940/q", "-2.0%"),
            PriceStat("Potato", "Ghazipur", "₹1,120/q", "+4.2%")
        ),
        posts = listOf(
            CommunityPost("Ramesh Kumar", "Haryana", "My wheat crop improved after switching to drip irrigation.", 128, "👨‍🌾"),
            CommunityPost("Anita Devi", "Punjab", "Which seed variety is best for tomato in hot weather?", 76, "👩‍🌾"),
            CommunityPost("Mohan Singh", "UP", "Neem oil worked well for pest control this week.", 91, "🌿")
        )
    )
}
