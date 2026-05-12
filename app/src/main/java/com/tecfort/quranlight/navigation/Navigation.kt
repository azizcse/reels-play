package com.tecfort.quranlight.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.tecfort.quranlight.screen.BookmarkScreen
import com.tecfort.quranlight.screen.HomeScreen
import com.tecfort.quranlight.screen.SettingsScreen
import com.tecfort.quranlight.screen.SurahDetailScreen
import com.tecfort.quranlight.ui.theme.AppStrings
import com.tecfort.quranlight.viewmodel.BookmarkViewModel
import com.tecfort.quranlight.viewmodel.HomeViewModel
import com.tecfort.quranlight.viewmodel.SettingsViewModel
import com.tecfort.quranlight.viewmodel.SurahDetailViewModel
import com.tecfort.quranlight.viewmodel.ViewModelFactory
sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Bookmark : Screen("bookmark")
    object Settings : Screen("settings")
    object SurahDetail : Screen("surah_detail/{surahId}") {
        fun createRoute(surahId: Int) = "surah_detail/$surahId"
    }
}

data class BottomNavItem(
    val screen: Screen,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

@Composable
fun QuranMazidApp(
    viewModelFactory: ViewModelFactory
) {
    val navController = rememberNavController()
    val settingsViewModel: SettingsViewModel = viewModel(factory = viewModelFactory)
    val userPreferences by settingsViewModel.userPreferences.collectAsState()

    Scaffold(
        bottomBar = {
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentDestination = navBackStackEntry?.destination

            // Only show bottom bar on main screens
            if (currentDestination?.route in listOf(
                    Screen.Home.route,
                    Screen.Bookmark.route,
                    Screen.Settings.route
                )
            ) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                    tonalElevation = 8.dp
                ) {
                    bottomNavItems.forEach { item ->
                        val selected = currentDestination?.hierarchy?.any {
                            it.route == item.screen.route
                        } == true

                        // Get label based on language
                        val label = when (item.screen) {
                            Screen.Home -> AppStrings.home(userPreferences.language)
                            Screen.Bookmark -> AppStrings.bookmark(userPreferences.language)
                            Screen.Settings -> AppStrings.settings(userPreferences.language)
                            else -> ""
                        }

                        NavigationBarItem(
                            icon = {
                                Icon(
                                    imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                    contentDescription = label
                                )
                            },
                            label = {
                                Text(
                                    text = label,
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontSize = (11.sp.value * userPreferences.fontSize.scale).sp
                                    )
                                )
                            },
                            selected = selected,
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
                                selectedIconColor = MaterialTheme.colorScheme.primary,
                                selectedTextColor = MaterialTheme.colorScheme.primary,
                                indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                unselectedIconColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                                unselectedTextColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Home.route) {
                val homeViewModel: HomeViewModel = viewModel(factory = viewModelFactory)
                HomeScreen(
                    viewModel = homeViewModel,
                    fontSize = userPreferences.fontSize,
                    language = userPreferences.language,
                    onSurahClick = { surahId ->
                        navController.navigate(Screen.SurahDetail.createRoute(surahId))
                    }
                )
            }

            composable(Screen.Bookmark.route) {
                val bookmarkViewModel: BookmarkViewModel = viewModel(factory = viewModelFactory)
                BookmarkScreen(
                    viewModel = bookmarkViewModel,
                    fontSize = userPreferences.fontSize,
                    language = userPreferences.language
                )
            }

            composable(Screen.Settings.route) {
                SettingsScreen(
                    viewModel = settingsViewModel,
                    fontSize = userPreferences.fontSize,
                    language = userPreferences.language,
                )
            }

            composable(
                route = Screen.SurahDetail.route,
                arguments = listOf(navArgument("surahId") { type = NavType.IntType })
            ) { backStackEntry ->
                val surahId = backStackEntry.arguments?.getInt("surahId") ?: 1
                val surahDetailViewModel: SurahDetailViewModel = viewModel(factory = viewModelFactory)
                SurahDetailScreen(
                    surahId = surahId,
                    viewModel = surahDetailViewModel,
                    fontSize = userPreferences.fontSize,
                    language = userPreferences.language,
                    onBackClick = { navController.popBackStack() }
                )
            }
        }
    }
}

private val bottomNavItems = listOf(
    BottomNavItem(
        screen = Screen.Home,
        selectedIcon = Icons.Filled.Home,
        unselectedIcon = Icons.Outlined.Home
    ),
    BottomNavItem(
        screen = Screen.Bookmark,
        selectedIcon = Icons.Filled.Bookmark,
        unselectedIcon = Icons.Outlined.BookmarkBorder
    ),
    BottomNavItem(
        screen = Screen.Settings,
        selectedIcon = Icons.Filled.Settings,
        unselectedIcon = Icons.Outlined.Settings
    )
)
