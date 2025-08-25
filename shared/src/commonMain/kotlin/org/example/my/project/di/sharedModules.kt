package org.example.my.project.di

import org.example.my.project.repository.RemoteDataRepository
import org.example.my.project.usecase.GetTopAnimeUseCase
import org.example.my.project.utils.providerDispatcher
import org.koin.dsl.module

private val dataModule = module {
    single { RemoteDataRepository() }
    factory { GetTopAnimeUseCase() }
}

private val utilityModule = module {
    factory { providerDispatcher() }
}

private val shareModules = listOf(
    dataModule, utilityModule, getViewModelByPlatform()
)

fun getSharedModules() = shareModules
