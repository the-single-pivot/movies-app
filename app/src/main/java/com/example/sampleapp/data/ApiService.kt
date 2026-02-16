package com.example.sampleapp.data

import android.icu.text.StringSearch
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("/")
    suspend fun getMovieList(
        @Query("apikey") apikey: String,
        @Query("s") search: String,
        @Query("page") page: Int
        ): Response<MoviesDTO>
}