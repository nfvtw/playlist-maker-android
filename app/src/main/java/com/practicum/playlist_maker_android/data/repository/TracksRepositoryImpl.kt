package com.practicum.playlist_maker_android.data.repository

import com.practicum.playlist_maker_android.data.DatabaseMock
import com.practicum.playlist_maker_android.data.dto.TracksSearchRequest
import com.practicum.playlist_maker_android.data.dto.TracksSearchResponse
import com.practicum.playlist_maker_android.data.dto.toTrack
import com.practicum.playlist_maker_android.data.network.NetworkClient
import com.practicum.playlist_maker_android.domain.api.TracksRepository
import com.practicum.playlist_maker_android.domain.model.Track
import kotlinx.coroutines.flow.Flow
import java.io.IOException

class TracksRepositoryImpl(
    private val database: DatabaseMock,
    private val networkClient: NetworkClient
) : TracksRepository {

    override suspend fun searchTracks(expression: String): List<Track> {
        val response = networkClient.doRequest(TracksSearchRequest(expression))
        return when (response.resultCode) {
            200 -> (response as? TracksSearchResponse)
                ?.results
                .orEmpty()
                .map { it.toTrack() }

            -1 -> throw IOException("Нет подключения к интернету")
            else -> throw IOException("Ошибка сервера: ${response.resultCode}")
        }
    }

    override fun getTrackByNameAndArtist(track: Track): Flow<Track?> {
        return database.getTrackByNameAndArtist(track)
    }

    override suspend fun insertTrackToPlaylist(track: Track, playlistId: Long) {
        database.addTrackToPlaylist(track, playlistId)
    }

    override suspend fun deleteTrackFromPlaylist(track: Track) {
        // Пока не используется
    }

    override suspend fun updateTrackFavoriteStatus(track: Track, isFavorite: Boolean) {
        database.insertTrack(track.copy(favorite = isFavorite))
    }

    override fun getFavoriteTracks(): Flow<List<Track>> {
        return database.getFavoriteTracks()
    }
}