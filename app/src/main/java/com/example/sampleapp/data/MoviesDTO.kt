package com.example.sampleapp.data

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class MoviesDTO(

    @SerializedName("Search")
    val movies: List<Movies>,

    @SerializedName("totalResults")
    val totalResults: String,
    val Response: String

)