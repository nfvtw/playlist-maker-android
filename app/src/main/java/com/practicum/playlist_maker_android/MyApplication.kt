package com.practicum.playlist_maker_android

import android.app.Application
import com.practicum.playlist_maker_android.data.di.repositoryModule
import com.practicum.playlist_maker_android.ui.view_model.SearchViewModel
import com.practicum.playlist_maker_android.ui.view_model.TrackViewModel
import org.koin.core.context.GlobalContext.startKoin
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            val viewModelModule = module {
                viewModel { SearchViewModel(get()) }
                viewModel { TrackViewModel(get()) }
            }


            modules(repositoryModule, viewModelModule)
        }
    }
}