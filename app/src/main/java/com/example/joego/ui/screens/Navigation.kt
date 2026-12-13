package com.example.joego.ui.screens

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.IconButton
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.navArgument
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.joego.Data.Entity.Coffee
import com.example.joego.MainViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

private const val CURRENT_CAFE_ROUTE = "currentCafe/{cafeId}"

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Navigation(coffeeShops: List<Coffee>, onFavouriteToggle: (Int) -> Unit) {

    val mainViewModel: MainViewModel = viewModel()
    val cafeToShowOnMap by mainViewModel.cafeToShowOnMap.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val onCafeScreen = currentRoute == CURRENT_CAFE_ROUTE
    val tabRoute = if (onCafeScreen) {
        navController.previousBackStackEntry?.destination?.route
    } else {
        currentRoute
    }

    fun openTab(route: String) {
        navController.popBackStack(CURRENT_CAFE_ROUTE, inclusive = true)
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { results ->
        if (results.values.any { it }) {
            mainViewModel.refreshLocation()
        }
    }

    LaunchedEffect(Unit) {
        launcher.launch(
            arrayOf(
                Manifest.permission.ACCESS_COARSE_LOCATION,
                Manifest.permission.ACCESS_FINE_LOCATION
            )
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                colors = topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                title = {
                    Text(
                        when (currentRoute) {
                            "cafeList" -> "Cafe List"
                            CURRENT_CAFE_ROUTE -> "Cafe"
                            else -> "Map"
                        }
                    )
                },
                navigationIcon = {
                    if (onCafeScreen) {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                        }
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                windowInsets = NavigationBarDefaults.windowInsets)
            {
                NavigationBarItem(
                    icon = { Icon(imageVector = Icons.Default.LocationOn, contentDescription = "Map") },
                    label = { Text("Map") },
                    selected = tabRoute == "map",
                    onClick = { openTab("map") }
                )

                NavigationBarItem(
                    icon = { Icon(imageVector = Icons.Default.LocalCafe, contentDescription = "Cafe List") },
                    label = { Text("Cafe List") },
                    selected = tabRoute == "cafeList",
                    onClick = { openTab("cafeList") }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "map",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(route = "map") {
                MapScreen(
                    coffeeShops = coffeeShops,
                    onSeeMore = { id -> navController.navigate("currentCafe/$id") },
                    onToggleFavourite = { id -> mainViewModel.toggleFavourite(id) },
                    cafeToShow = cafeToShowOnMap,
                    onCafeShown = { mainViewModel.clearCafeToShowOnMap() }
                )
            }
            composable(route = "cafeList") {
                CafeList(
                    cafes = coffeeShops,
                    onSeeMore = { id ->
                        navController.navigate("currentCafe/$id")
                    },
                    onFavouriteToggle = { id ->
                        mainViewModel.toggleFavourite(id)
                    }
                )
            }
            composable(
                route = CURRENT_CAFE_ROUTE,
                arguments = listOf(navArgument("cafeId") { type = NavType.IntType })
            ) { entry ->
                val cafeId = entry.arguments?.getInt("cafeId")
                coffeeShops.find { it.id == cafeId }?.let { cafe ->
                    CurrentCafe(
                        cafe = cafe,
                        onToggleFavourite = { mainViewModel.toggleFavourite(cafe.id) },
                        onShowOnMap = {
                            mainViewModel.showCafeOnMap(cafe.id)
                            openTab("map")
                        }
                    )
                }
            }
        }
    }
}
