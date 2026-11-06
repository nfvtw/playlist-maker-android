package com.practicum.playlist_maker_android.data.di

import com.practicum.playlist_maker_android.data.NetworkClient
import com.practicum.playlist_maker_android.data.network.RetrofitNetworkClient
import com.practicum.playlist_maker_android.data.network.TracksRepositoryImpl
import com.practicum.playlist_maker_android.domain.api.TracksRepository
import org.koin.dsl.module

val repositoryModule = module {
    // Регистрируем сетевой клиент. factory = новый экземпляр при каждом запросе
    factory<NetworkClient> {
        RetrofitNetworkClient()
    }

    // Регистрируем репозиторий. Указываем тип <TracksRepository>, чтобы Koin знал интерфейс
    factory<TracksRepository> {
        TracksRepositoryImpl(get())
    }
}