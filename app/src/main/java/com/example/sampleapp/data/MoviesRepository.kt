package com.example.sampleapp.data

import retrofit2.Response


const val API_KEY = "741cbc8d"
interface MoviesRepository {
    suspend fun fetchData(search: String, page: Int): Response<MoviesDTO>
}


class MoviesRepositoryImpl(
    private val apiService: ApiService
): MoviesRepository {
    override suspend fun fetchData(search: String, page: Int): Response<MoviesDTO> {
        val res = apiService.getMovieList(apikey = API_KEY, search, page)
        return res
    }
}


