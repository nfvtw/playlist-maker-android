package com.practicum.playlist_maker_android.ui.view_model

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.practicum.playlist_maker_android.domain.api.SearchHistoryRepository
import com.practicum.playlist_maker_android.domain.api.TracksRepository
import com.practicum.playlist_maker_android.domain.model.Track
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed class SearchState {
    object Initial : SearchState()
    object Searching : SearchState()
    data class Success(val foundList: List<Track>) : SearchState()
    data class Fail(val error: String) : SearchState()
}

class SearchViewModel(
    private val tracksRepository: TracksRepository,
    private val searchHistoryRepository: SearchHistoryRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    private val _searchScreenState = MutableStateFlow<SearchState>(SearchState.Initial)
    val searchScreenState = _searchScreenState.asStateFlow()

    @OptIn(FlowPreview::class)
    private val searchJob = viewModelScope.launch {
        _searchQuery
            .debounce(1000)
            .distinctUntilChanged()
            .collect { query ->
                if (query.isNotEmpty()) {
                    performSearch(query)
                }
            }
    }

    fun updateQuery(query: String) {
        _searchQuery.value = query
    }

    fun retry() {
        val query = _searchQuery.value
        if (query.isNotEmpty()) {
            performSearch(query)
        }
    }

    private fun performSearch(request: String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                _searchScreenState.update { SearchState.Searching }
                searchHistoryRepository.addToHistory(request)
                val list = tracksRepository.searchTracks(expression = request)
                _searchScreenState.update { SearchState.Success(foundList = list) }
                Log.d("SEARCH", "performSearch start, query=$request")
            } catch (e: Exception) {
                Log.e("SEARCH", "performSearch error", e)
                _searchScreenState.update { SearchState.Fail(e.message ?: "Ошибка") }
            }
        }
    }

    fun clearSearch() {
        _searchScreenState.update { SearchState.Initial }
        _searchQuery.value = ""
    }

    suspend fun getHistoryList() = searchHistoryRepository.getHistory()
}