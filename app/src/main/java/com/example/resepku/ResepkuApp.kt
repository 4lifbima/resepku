package com.example.resepku

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.resepku.data.preferences.ThemePreferences
import com.example.resepku.navigation.Screen
import com.example.resepku.navigation.bottomNavItems
import com.example.resepku.ui.screens.chat.ChatScreen
import com.example.resepku.ui.screens.detail.RecipeDetailScreen
import com.example.resepku.ui.screens.explore.ExploreScreen
import com.example.resepku.ui.screens.favorites.FavoritesScreen
import com.example.resepku.ui.screens.home.HomeScreen
import com.example.resepku.ui.screens.profile.ProfileScreen
import com.example.resepku.ui.screens.splash.SplashScreen
import com.example.resepku.ui.screens.category.CategoryScreen
import com.example.resepku.ui.theme.Primary
import com.example.resepku.ui.theme.ResepkuTheme
import kotlinx.coroutines.launch

@Composable
fun ResepkuApp(
    themePreferences: ThemePreferences
) {
    val isDarkMode by themePreferences.isDarkMode.collectAsState(initial = false)
    val scope = rememberCoroutineScope()
    
    ResepkuTheme(darkTheme = isDarkMode) {
        val navController = rememberNavController()
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route
        
        // Determine if we should show bottom nav (hide on splash and detail screen)
        val showBottomNav = currentRoute in listOf(
            Screen.Home.route,
            Screen.Explore.route,
            Screen.AiChat.route,
            Screen.Favorites.route,
            Screen.Profile.route
        )
        
        Scaffold(
            bottomBar = {
                if (showBottomNav) {
                    NavigationBar(
                        containerColor = Color.White
                    ) {
                        bottomNavItems.forEach { item ->
                            val isSelected = currentRoute == item.screen.route
                            NavigationBarItem(
                                icon = {
                                    Icon(
                                        imageVector = if (isSelected) item.selectedIcon else item.unselectedIcon,
                                        contentDescription = item.title
                                    )
                                },
                                label = { Text(item.title) },
                                selected = isSelected,
                                onClick = {
                                    navController.navigate(item.screen.route) {
                                        popUpTo(navController.graph.findStartDestination().id) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = Primary,
                                    selectedTextColor = Primary,
                                    indicatorColor = Primary.copy(alpha = 0.1f)
                                )
                            )
                        }
                    }
                }
            }
        ) { paddingValues ->
            NavHost(
                navController = navController,
                startDestination = Screen.Splash.route,
                modifier = if (showBottomNav) Modifier.padding(paddingValues) else Modifier
            ) {
                // Splash Screen
                composable(Screen.Splash.route) {
                    SplashScreen(
                        onSplashFinished = {
                            navController.navigate(Screen.Home.route) {
                                popUpTo(Screen.Splash.route) { inclusive = true }
                            }
                        }
                    )
                }
                
                composable(Screen.Home.route) {
                    HomeScreen(
                        onRecipeClick = { recipeId ->
                            navController.navigate(Screen.RecipeDetail.createRoute(recipeId))
                        },
                        onSearchClick = {
                            navController.navigate(Screen.Explore.route)
                        },
                        onCategoryClick = { category ->
                            navController.navigate(Screen.Category.createRoute(category.name))
                        }
                    )
                }
                
                composable(Screen.Explore.route) {
                    ExploreScreen(
                        onRecipeClick = { recipeId ->
                            navController.navigate(Screen.RecipeDetail.createRoute(recipeId))
                        }
                    )
                }
                
                composable(Screen.AiChat.route) {
                    ChatScreen(
                        apiKey = "AIzaSyA8b9khMqNIYcvdUMEnQ34XpXa3RZiP6B0"
                    )
                }
                
                composable(Screen.Favorites.route) {
                    FavoritesScreen(
                        onRecipeClick = { recipeId ->
                            navController.navigate(Screen.RecipeDetail.createRoute(recipeId))
                        }
                    )
                }
                
                composable(Screen.Profile.route) {
                    ProfileScreen(
                        isDarkMode = isDarkMode,
                        onDarkModeToggle = { enabled ->
                            scope.launch {
                                themePreferences.setDarkMode(enabled)
                            }
                        }
                    )
                }
                
                composable(
                    route = Screen.RecipeDetail.route,
                    arguments = listOf(navArgument("recipeId") { type = NavType.StringType })
                ) { backStackEntry ->
                    val recipeId = backStackEntry.arguments?.getString("recipeId") ?: ""
                    RecipeDetailScreen(
                        recipeId = recipeId,
                        onBackClick = { navController.popBackStack() }
                    )
                }
                
                composable(
                    route = Screen.Category.route,
                    arguments = listOf(navArgument("categoryName") { type = NavType.StringType })
                ) { backStackEntry ->
                    val categoryName = backStackEntry.arguments?.getString("categoryName") ?: ""
                    CategoryScreen(
                        categoryName = categoryName,
                        onBackClick = { navController.popBackStack() },
                        onRecipeClick = { recipeId ->
                            navController.navigate(Screen.RecipeDetail.createRoute(recipeId))
                        }
                    )
                }
            }
        }
    }
}
