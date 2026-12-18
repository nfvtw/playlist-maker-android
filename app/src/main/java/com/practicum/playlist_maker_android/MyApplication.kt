package com.practicum.playlist_maker_android

import android.app.Application
import com.practicum.playlist_maker_android.data.di.repositoryModule
import com.practicum.playlist_maker_android.ui.view_model.PlaylistDetailsViewModel
import com.practicum.playlist_maker_android.ui.view_model.PlaylistsViewModel
import com.practicum.playlist_maker_android.ui.view_model.SearchViewModel
import com.practicum.playlist_maker_android.ui.view_model.TrackDetailsViewModel
import org.koin.core.context.GlobalContext.startKoin
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            // Модуль с ViewModel
            val viewModelModule = module {
                viewModel { SearchViewModel(get(), get()) }
                viewModel { TrackDetailsViewModel(get(), get()) }
                viewModel { PlaylistsViewModel(get()) }
                viewModel { PlaylistDetailsViewModel(get()) }
            }

            // repositoryModule подключаем из файла, где он описан
            modules(repositoryModule, viewModelModule)
        }
    }
}