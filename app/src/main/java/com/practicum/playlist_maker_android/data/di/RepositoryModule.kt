package com.practicum.playlist_maker_android.data.di

import com.practicum.playlist_maker_android.data.NetworkClient
import com.practicum.playlist_maker_android.data.Storage
import com.practicum.playlist_maker_android.data.network.RetrofitNetworkClient
import com.practicum.playlist_maker_android.data.network.TracksRepositoryImpl
import com.practicum.playlist_maker_android.domain.api.TracksRepository
import org.koin.dsl.module

val repositoryModule = module {
    single { Storage() }

    factory <NetworkClient> { RetrofitNetworkClient() }

    factory <TracksRepository> { TracksRepositoryImpl(get(), get()) }
}