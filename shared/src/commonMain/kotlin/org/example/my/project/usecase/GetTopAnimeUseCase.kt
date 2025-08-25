package org.example.my.project.usecase

import kotlinx.coroutines.withContext
import org.example.my.project.model.TopAnimeResponse
import org.example.my.project.repository.RemoteDataRepository
import org.example.my.project.utils.Dispatcher
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class GetTopAnimeUseCase:  BaseUseCase<Unit, TopAnimeResponse>(), KoinComponent {

    private val repository: RemoteDataRepository by inject()
    private val dispatcher: Dispatcher by inject()

    override suspend fun excuse(request: Unit): TopAnimeResponse {
       return withContext(dispatcher.io) {
           repository.getTopAnimeList()
       }
    }
}