package com.twoday.app.ui.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Food : Screen("food")
    object Workout : Screen("workout")
    object Summary : Screen("summary")
}

enum class BottomNavItem(
    val screen: Screen,
    val title: String,
    val iconName: String
) {
    HOME(Screen.Home, "Home", "home"),
    SUMMARY(Screen.Summary, "Insights", "insights")
}
