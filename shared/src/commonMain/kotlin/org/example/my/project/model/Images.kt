package org.example.my.project.model


import org.example.my.project.model.Webp
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Images(
    @SerialName("jpg")
    val jpg: Jpg = Jpg(),
    @SerialName("webp")
    val webp: Webp = Webp()
)