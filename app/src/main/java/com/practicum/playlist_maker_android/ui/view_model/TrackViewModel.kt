package com.practicum.playlist_maker_android.ui.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.practicum.playlist_maker_android.MyApplication
import com.practicum.playlist_maker_android.domain.api.TracksRepository
import com.practicum.playlist_maker_android.domain.model.Track
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TrackViewModel(
    private val repository: TracksRepository
) : ViewModel() {

    sealed class TrackScreenState {
        object Initial : TrackScreenState()
        object Loading : TrackScreenState()
        data class Content(val track: Track) : TrackScreenState()
        // Задел на будущее (по желанию курса):
        // data class Error(val message: String) : TrackScreenState()
    }

    // 1. Создаём MutableStateFlow с начальным состоянием Initial
    private val _screenState = MutableStateFlow<TrackScreenState>(TrackScreenState.Initial)
    val screenState: StateFlow<TrackScreenState> = _screenState.asStateFlow()

    fun loadTrack(trackId: Long) {
        viewModelScope.launch {
            // 1. Переключаем состояние на Loading
            _screenState.value = TrackScreenState.Loading

            // 2. Загружаем данные из репозитория (асинхронно)
            val track = repository.loadTrackDetail(trackId)

            // 3. Переключаем состояние на Content с данными
            _screenState.value = TrackScreenState.Content(track)
        }
    }


}