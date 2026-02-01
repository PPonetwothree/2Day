package com.twoday.app.ui.navigation

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.twoday.app.ui.food.FoodScreen
import com.twoday.app.ui.home.HomeScreen
import com.twoday.app.ui.summary.SummaryScreen
import com.twoday.app.ui.workout.WorkoutScreen

@Composable
fun TwoDayNavigation() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    
    // Determine if bottom bar should be visible
    val showBottomBar = currentRoute in listOf(Screen.Home.route, Screen.Summary.route)
    
    Scaffold(
        bottomBar = {
            AnimatedVisibility(
                visible = showBottomBar,
                enter = slideInVertically(initialOffsetY = { it }),
                exit = slideOutVertically(targetOffsetY = { it })
            ) {
                TwoDayBottomNavigation(
                    navController = navController,
                    currentRoute = currentRoute
                )
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(padding),
            enterTransition = {
                fadeIn(animationSpec = tween(200)) + 
                slideInHorizontally(animationSpec = tween(200)) { it / 4 }
            },
            exitTransition = {
                fadeOut(animationSpec = tween(200))
            },
            popEnterTransition = {
                fadeIn(animationSpec = tween(200))
            },
            popExitTransition = {
                fadeOut(animationSpec = tween(200)) +
                slideOutHorizontally(animationSpec = tween(200)) { it / 4 }
            }
        ) {
            composable(Screen.Home.route) {
                HomeScreen(
                    onNavigateToFood = { navController.navigate(Screen.Food.route) },
                    onNavigateToWorkout = { navController.navigate(Screen.Workout.route) }
                )
            }
            
            composable(Screen.Food.route) {
                FoodScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            
            composable(Screen.Workout.route) {
                WorkoutScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            
            composable(Screen.Summary.route) {
                SummaryScreen()
            }
        }
    }
}

@Composable
private fun TwoDayBottomNavigation(
    navController: NavHostController,
    currentRoute: String?
) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 0.dp
    ) {
        NavigationBarItem(
            icon = {
                Icon(
                    imageVector = if (currentRoute == Screen.Home.route) 
                        Icons.Filled.Home else Icons.Outlined.Home,
                    contentDescription = "Home"
                )
            },
            label = { Text("Home") },
            selected = currentRoute == Screen.Home.route,
            onClick = {
                if (currentRoute != Screen.Home.route) {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                }
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = MaterialTheme.colorScheme.primary,
                selectedTextColor = MaterialTheme.colorScheme.primary,
                indicatorColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
            )
        )
        
        NavigationBarItem(
            icon = {
                Icon(
                    imageVector = if (currentRoute == Screen.Summary.route) 
                        Icons.Filled.Insights else Icons.Outlined.Insights,
                    contentDescription = "Insights"
                )
            },
            label = { Text("Insights") },
            selected = currentRoute == Screen.Summary.route,
            onClick = {
                if (currentRoute != Screen.Summary.route) {
                    navController.navigate(Screen.Summary.route) {
                        popUpTo(Screen.Home.route)
                    }
                }
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = MaterialTheme.colorScheme.primary,
                selectedTextColor = MaterialTheme.colorScheme.primary,
                indicatorColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
            )
        )
    }
}
