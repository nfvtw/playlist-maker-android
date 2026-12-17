package com.practicum.playlist_maker_android.data.repository

import com.practicum.playlist_maker_android.data.DatabaseMock
import com.practicum.playlist_maker_android.domain.api.TracksRepository
import com.practicum.playlist_maker_android.domain.model.Track
import kotlinx.coroutines.flow.Flow

class TracksRepositoryImpl(
    private val database: DatabaseMock
) : TracksRepository {
    override suspend fun searchTracks(expression: String): List<Track> {
        return database.searchTracks(expression)
    }
    override fun getTrackByNameAndArtist(track: Track): Flow<Track?> {
        return database.getTrackByNameAndArtist(track)
    }
    override suspend fun insertTrackToPlaylist(track: Track, playlistId: Long) {
        database.addTrackToPlaylist(track.id, playlistId)
    }
    override suspend fun deleteTrackFromPlaylist(track: Track) {
        // Пока не используем
    }
    override suspend fun updateTrackFavoriteStatus(track: Track, isFavorite: Boolean) {
        database.insertTrack(track.copy(favorite = isFavorite))
    }
    override fun getFavoriteTracks(): Flow<List<Track>> {
        return database.getFavoriteTracks()
    }
}