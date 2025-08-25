package org.example.my.project.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.example.my.project.model.From

@Serializable
data class Prop(
    @SerialName("from")
    val from: From = From(),
    @SerialName("to")
    val to: To = To()
)