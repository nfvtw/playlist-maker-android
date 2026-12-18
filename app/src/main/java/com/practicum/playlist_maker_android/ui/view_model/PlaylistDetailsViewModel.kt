package com.practicum.playlist_maker_android.ui.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.practicum.playlist_maker_android.domain.api.PlaylistsRepository
import com.practicum.playlist_maker_android.domain.model.Playlist
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PlaylistDetailsViewModel(
    private val playlistsRepository: PlaylistsRepository
) : ViewModel() {

    private val _playlist = MutableStateFlow<Playlist?>(null)
    val playlist = _playlist.asStateFlow()

    private var loadJob: Job? = null

    fun loadPlaylist(playlistId: Long) {
        loadJob?.cancel()
        loadJob = viewModelScope.launch {
            playlistsRepository.getPlaylist(playlistId).collect { playlist ->
                _playlist.value = playlist
            }
        }
    }

    fun deletePlaylist(playlistId: Long) {
        viewModelScope.launch {
            playlistsRepository.deletePlaylistById(playlistId)
        }
    }
}