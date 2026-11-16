package com.practicum.playlist_maker_android.data.repository

import com.practicum.playlist_maker_android.data.NetworkClient
import com.practicum.playlist_maker_android.data.Storage
import com.practicum.playlist_maker_android.data.dto.TrackSearchResponse
import com.practicum.playlist_maker_android.data.dto.TracksSearchRequest
import com.practicum.playlist_maker_android.domain.api.TracksRepository
import com.practicum.playlist_maker_android.domain.model.Track
import kotlinx.coroutines.delay

class TracksRepositoryImpl(
    private val networkClient: NetworkClient,
    private val storage: Storage
) : TracksRepository {

    override fun searchTracks(expression: String): List<Track> {
        val response = networkClient.doRequest(TracksSearchRequest(expression))

        if (response.resultCode == 200) {
            return (response as TrackSearchResponse).results.map {
                val seconds = it.trackTimeMillis / 1000
                val minutes = seconds / 60
                val trackTime = "%02d".format(minutes) + ":" + "%02d".format(seconds - minutes * 60)
                Track(it.id, it.trackName, it.artistName, trackTime, it.artworkUrl100)
            }
        } else {
            return emptyList()
        }
    }

    override suspend fun searchTracksContains(expression: String): List<Track> {
        delay(3000)

        val response = networkClient.doRequest(TracksSearchRequest(expression))

        if (response.resultCode != 200) {
            throw Exception("Network Error: ${response.resultCode}")
        }

        return storage.tracksDto
            .filter { track ->
                track.trackName.contains(expression, ignoreCase = true) ||
                        track.artistName.contains(expression, ignoreCase = true)
            }
            .map { trackDto ->
                val seconds = trackDto.trackTimeMillis / 1000
                val minutes = seconds / 60
                val trackTime = "%02d:%02d".format(minutes, seconds % 60)
                Track(
                    trackDto.id,
                    trackDto.trackName,
                    trackDto.artistName,
                    trackTime,
                    trackDto.artworkUrl100
                )
            }
    }
}