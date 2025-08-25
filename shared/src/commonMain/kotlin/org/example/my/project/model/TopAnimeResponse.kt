package org.example.my.project.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.example.my.project.model.Links
import org.example.my.project.model.Meta
import org.example.my.project.model.Pagination

@Serializable
data class TopAnimeResponse(
    @SerialName("data")
    val `data`: List<Anime> = listOf(),
    @SerialName("links")
    val links: Links = Links(),
    @SerialName("meta")
    val meta: Meta = Meta(),
    @SerialName("pagination")
    val pagination: Pagination = Pagination()
)