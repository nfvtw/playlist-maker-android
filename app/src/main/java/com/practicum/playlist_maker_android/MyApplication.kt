package com.practicum.playlist_maker_android

import android.app.Application
import com.practicum.playlist_maker_android.data.di.repositoryModule
import com.practicum.playlist_maker_android.domain.api.TrackSearchInteractor
import com.practicum.playlist_maker_android.domain.impl.TrackSearchInteractorImpl
import com.practicum.playlist_maker_android.ui.view_model.SearchViewModel
import org.koin.core.context.GlobalContext.startKoin
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            val domainModule = module {
                single<TrackSearchInteractor> { TrackSearchInteractorImpl(get()) }
            }

            val viewModelModule = module {
                viewModel { SearchViewModel(get()) }
            }

            modules(repositoryModule, domainModule, viewModelModule)
        }
    }
}