package com.practicum.playlist_maker_android.data.repository

import com.practicum.playlist_maker_android.data.DatabaseMock
import com.practicum.playlist_maker_android.domain.api.SearchHistoryRepository

class SearchHistoryRepositoryImpl(
    private val database: DatabaseMock
) : SearchHistoryRepository {

    override suspend fun getHistory(): List<String> {
        return database.getHistory()
    }

    override fun addToHistory(word: String) {
        database.addToHistory(word)
    }
}