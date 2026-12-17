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
import com.practicum.playlist_maker_android.ui.favorites.FavoritesScreen
import com.practicum.playlist_maker_android.ui.details.TrackDetailsScreen
import com.practicum.playlist_maker_android.ui.playlists.NewPlaylistScreen
import com.practicum.playlist_maker_android.ui.playlists.PlaylistDetailsScreen
import com.practicum.playlist_maker_android.ui.playlists.PlaylistsScreen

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
                onBackClick = { navController.popBackStack() },
                onClick = { track ->
                    val trackJson = gson.toJson(track)
                    navController.navigate("details/$trackJson")
                }
            )
        }

        composable(route = "details/{trackJson}") { backStackEntry ->
            val trackJson = backStackEntry.arguments?.getString("trackJson")
            if (trackJson != null) {
                val track = gson.fromJson(trackJson, Track::class.java)
                TrackDetailsScreen(
                    track = track,
                    onBackClick = { navController.popBackStack() }
                )
            }
        }

        composable(route = "setting") {
            SettingsScreen(
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(route = "playlists") {
            PlaylistsScreen(
                onBackClick = { navController.popBackStack() },
                onAddPlaylistClick = { navController.navigate("new_playlist") },
                onPlaylistClick = { playlistId ->
                    // Навигация на экран деталей плейлиста, передаем ID в URL
                    navController.navigate("playlist_details/$playlistId")
                }
            )
        }

        composable(route = "playlist_details/{playlistId}") { backStackEntry ->
            val playlistId = backStackEntry.arguments?.getString("playlistId")?.toLongOrNull()
            if (playlistId != null) {
                PlaylistDetailsScreen(
                    playlistId = playlistId,
                    onBackClick = { navController.popBackStack() },
                    onTrackClick = { track ->
                        val trackJson = gson.toJson(track)
                        navController.navigate("details/$trackJson")
                    },
                    onPlaylistDeleted = { navController.popBackStack() } // При удалении возвращаемся в список
                )
            }
        }

        composable(route = "new_playlist") {
            NewPlaylistScreen(
                onBackClick = { navController.popBackStack() },
                onSaveClick = { navController.popBackStack() } // После сохранения возвращаемся к списку
            )
        }

        composable(route = "favorites") {
            FavoritesScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}