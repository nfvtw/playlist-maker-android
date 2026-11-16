package com.practicum.playlist_maker_android.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.google.gson.Gson
import com.practicum.playlist_maker_android.domain.model.Track
import com.practicum.playlist_maker_android.ui.main.MainScreen
import com.practicum.playlist_maker_android.ui.search.DetailsScreen
import com.practicum.playlist_maker_android.ui.search.SearchScreen
import com.practicum.playlist_maker_android.ui.settings.SettingsScreen
import com.practicum.playlist_maker_android.ui.playlist.PlaylistScreen
import com.practicum.playlist_maker_android.ui.favorites.FavoritesScreen

@Composable
fun PlaylistHost(
    modifier: Modifier = Modifier,
    startDestination: String = "main",
    navController: NavHostController,
    gson: Gson,
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(route = "main") {
            MainScreen(
                navigateToSearch = { navController.navigate("search") },
                navigateToSettings = { navController.navigate("setting") },
                navigateToPlaylists = { navController.navigate("playlists") },
                navigateToFavorites = { navController.navigate("favorites") }
            )
        }

        composable(route = "search") {
            SearchScreen(
                navigateToDetailScreen = { track ->
                    val trackJson = gson.toJson(track)
                    navController.navigate("details/$trackJson")
                },
                navigateBack = { navController.popBackStack() }
            )
        }

        composable(route = "details/{trackJson}") { backStackEntry ->
            val trackJson = backStackEntry.arguments?.getString("trackJson")
            if (trackJson != null) {
                val track = gson.fromJson(trackJson, Track::class.java)
                DetailsScreen(track = track)
            }
        }

        composable(route = "setting") {
            SettingsScreen(
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(route = "playlists") {
            PlaylistScreen(
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(route = "favorites") {
            FavoritesScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}