package org.example.my.project.repository

import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.url
import org.example.my.project.data.networkClient
import org.example.my.project.model.TopAnimeResponse

internal class RemoteDataRepository {
    suspend fun getTopAnimeList() : TopAnimeResponse = networkClient.get {
        url("https://api.jikan.moe/v4/top/anime")
    }.body()
}