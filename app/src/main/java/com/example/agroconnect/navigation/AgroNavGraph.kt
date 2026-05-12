package com.example.agroconnect.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.agroconnect.ui.screens.*
import com.example.agroconnect.viewmodel.AgroViewModel

@Composable
fun AgroNavGraph() {
    val navController = rememberNavController()
    val vm: AgroViewModel = viewModel()
    NavHost(navController = navController, startDestination = Routes.HOME) {
        composable(Routes.HOME) { HomeScreen(vm.state, navController) }
        composable(Routes.MARKET) { MarketScreen(vm.state, navController) }
        composable(Routes.COMMUNITY) { CommunityScreen(vm.state, navController) }
        composable(Routes.ARTICLES) { ArticlesScreen(vm.state, navController) }
        composable(Routes.APMC) { ApmcScreen(vm.state, navController) }
        composable(Routes.WEATHER) { WeatherScreen(vm.state, navController) }
    }
}
