package com.practicum.playlist_maker_android.data.di

import com.practicum.playlist_maker_android.data.DatabaseMock
import com.practicum.playlist_maker_android.data.repository.PlaylistsRepositoryImpl
import com.practicum.playlist_maker_android.data.repository.SearchHistoryRepositoryImpl
import com.practicum.playlist_maker_android.data.repository.TracksRepositoryImpl
import com.practicum.playlist_maker_android.domain.api.PlaylistsRepository
import com.practicum.playlist_maker_android.domain.api.SearchHistoryRepository
import com.practicum.playlist_maker_android.domain.api.TracksRepository
import org.koin.dsl.module

val repositoryModule = module {
    single { DatabaseMock() }

    single<TracksRepository> {
        TracksRepositoryImpl(get())
    }
    single<SearchHistoryRepository> {
        SearchHistoryRepositoryImpl(get())
    }
    single<PlaylistsRepository> {
        PlaylistsRepositoryImpl(get())
    }
}