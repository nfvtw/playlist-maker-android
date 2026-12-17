package com.practicum.playlist_maker_android.data.repository

import com.practicum.playlist_maker_android.data.DatabaseMock
import com.practicum.playlist_maker_android.domain.api.PlaylistsRepository
import com.practicum.playlist_maker_android.domain.model.Playlist
import kotlinx.coroutines.flow.Flow

class PlaylistsRepositoryImpl(
    private val database: DatabaseMock
) : PlaylistsRepository {
    override fun getPlaylist(playlistId: Long): Flow<Playlist?> = database.getPlaylist(playlistId)
    override fun getAllPlaylists(): Flow<List<Playlist>> = database.getAllPlaylists()
    override suspend fun addNewPlaylist(name: String, description: String, coverImageUri: String?) {
        database.addNewPlaylist(name, description, coverImageUri)
    }
    override suspend fun deletePlaylistById(id: Long) {
        database.deletePlaylistById(id)
    }
}