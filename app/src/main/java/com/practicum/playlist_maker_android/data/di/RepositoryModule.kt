package com.practicum.playlist_maker_android.data.di

import com.practicum.playlist_maker_android.data.DatabaseMock
import com.practicum.playlist_maker_android.data.network.ITunesApiService
import com.practicum.playlist_maker_android.data.network.NetworkClient
import com.practicum.playlist_maker_android.data.network.RetrofitNetworkClient
import com.practicum.playlist_maker_android.data.repository.PlaylistsRepositoryImpl
import com.practicum.playlist_maker_android.data.repository.SearchHistoryRepositoryImpl
import com.practicum.playlist_maker_android.data.repository.TracksRepositoryImpl
import com.practicum.playlist_maker_android.domain.api.PlaylistsRepository
import com.practicum.playlist_maker_android.domain.api.SearchHistoryRepository
import com.practicum.playlist_maker_android.domain.api.TracksRepository
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

val repositoryModule = module {

    single {
        Retrofit.Builder()
            .baseUrl("https://itunes.apple.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    single<ITunesApiService> {
        get<Retrofit>().create(ITunesApiService::class.java)
    }

    single<NetworkClient> {
        RetrofitNetworkClient(get())
    }

    single { DatabaseMock() }

    single<TracksRepository> {
        TracksRepositoryImpl(database = get(), networkClient = get())
    }

    single<SearchHistoryRepository> {
        SearchHistoryRepositoryImpl(get())
    }

    single<PlaylistsRepository> {
        PlaylistsRepositoryImpl(get())
    }
}