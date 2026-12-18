package com.practicum.playlist_maker_android.domain.api
import com.practicum.playlist_maker_android.domain.model.Track

interface TrackSearchInteractor {
    suspend fun searchTracks(expression: String): List<Track>
}