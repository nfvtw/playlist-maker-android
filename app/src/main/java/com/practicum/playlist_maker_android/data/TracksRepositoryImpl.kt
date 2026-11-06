package com.practicum.playlist_maker_android.data.network

import com.practicum.playlist_maker_android.data.NetworkClient
import com.practicum.playlist_maker_android.data.dto.TrackDto
import com.practicum.playlist_maker_android.data.dto.TrackSearchResponse
import com.practicum.playlist_maker_android.data.dto.TracksSearchRequest
import com.practicum.playlist_maker_android.domain.api.TracksRepository
import com.practicum.playlist_maker_android.domain.model.Track
import kotlinx.coroutines.delay

class TracksRepositoryImpl(
    private val networkClient: NetworkClient
) : TracksRepository {
    private val tracksDto = listOf(
        TrackDto(1, "Yesterday (Remastered 2009)", "The Beatles", 125000L, "\"C:\\Users\\local\\AndroidStudioProjects\\playlistmakerandroid\\svg\\Yesterday.png\""),
        TrackDto(2, "Here Comes The Sun", "The Beatles", 187000L, "\"C:\\Users\\local\\AndroidStudioProjects\\playlistmakerandroid\\svg\\Here Comes The Sun.png\""),
        TrackDto(3, "No Reply", "The Beatles", 152000L, "\"C:\\Users\\local\\AndroidStudioProjects\\playlistmakerandroid\\svg\\Default.png\""),
        TrackDto(4, "Let It Be", "The Beatles", 243000L, "\"C:\\Users\\local\\AndroidStudioProjects\\playlistmakerandroid\\svg\\Default.png\""),
        TrackDto(5, "Girl", "The Beatles", 138000L, "\"C:\\Users\\local\\AndroidStudioProjects\\playlistmakerandroid\\svg\\Default.png\""),
        TrackDto(6, "Michelle", "The Beatles", 167000L, "\"C:\\Users\\local\\AndroidStudioProjects\\playlistmakerandroid\\svg\\Default.png\""),
        TrackDto(7, "Eleanor Rigby", "The Beatles", 198000L, "\"C:\\Users\\local\\AndroidStudioProjects\\playlistmakerandroid\\svg\\Default.png\""),
        TrackDto(8, "Come Together", "The Beatles", 259000L, "\"C:\\Users\\local\\AndroidStudioProjects\\playlistmakerandroid\\svg\\Default.png\"")
    )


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

    override suspend fun loadSomeData(): List<Track> {
        delay(5000L)
        return emptyList()
    }

    override suspend fun loadTrackDetail(trackId: Long): Track {
        delay(3000L)
        return Track(
            id = trackId,
            trackName = "Test Track",
            artistName = "Test Artist",
            trackTime = "3:45",
            artworkUrl100 = ""
        )
    }

    override suspend fun searchTracksContains(expression: String): List<Track> {
        // Имитация обращения по сети. Задержка 3 секунды
        delay(3000)

        // Фильтруем локальный список tracksDto по вхождению expression
        return tracksDto
            .filter { track ->
                track.trackName.contains(expression, ignoreCase = true) ||
                        track.artistName.contains(expression, ignoreCase = true)
            }
            .map { trackDto ->
                val seconds = trackDto.trackTimeMillis / 1000
                val minutes = seconds / 60
                val trackTime = "%02d:%02d".format(minutes, seconds % 60)
                Track(trackDto.id, trackDto.trackName, trackDto.artistName, trackTime, trackDto.artworkUrl100)
            }
    }
}