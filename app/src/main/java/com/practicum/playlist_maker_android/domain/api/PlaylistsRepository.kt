package com.practicum.playlist_maker_android.domain.api

import com.practicum.playlist_maker_android.domain.model.Playlist
import kotlinx.coroutines.flow.Flow

interface PlaylistsRepository {
    fun getPlaylist(playlistId: Long): Flow<Playlist?>
    fun getAllPlaylists(): Flow<List<Playlist>>
    suspend fun addNewPlaylist(name: String, description: String, coverImageUri: String? = null)
    suspend fun deletePlaylistById(id: Long)
}