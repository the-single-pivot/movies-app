package com.example.sampleapp.data

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class Movies(
    @SerializedName("Poster")
    val poster: String?,

    @SerializedName("Title")
    val title: String?,

    @SerializedName("Type")
    val type: String?,

    @SerializedName("Year")
    val year: String?,

    @SerializedName("imdbID")
    val imdbID: String?
)
