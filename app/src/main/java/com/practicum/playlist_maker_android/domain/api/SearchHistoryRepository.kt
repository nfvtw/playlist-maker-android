package com.practicum.playlist_maker_android.domain.api

interface SearchHistoryRepository {
    suspend fun getHistory(): List<String>
    fun addToHistory(word: String)
}