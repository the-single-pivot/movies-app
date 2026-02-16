package com.example.sampleapp.uiscreens

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sampleapp.data.Movies
import com.example.sampleapp.data.MoviesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MoviesViewModel @Inject constructor (
    val repository: MoviesRepository
): ViewModel() {

    val uiState = MutableStateFlow(UiData())

    init {
        fetchMovies()
    }

    fun fetchMovies() {
        viewModelScope.launch(Dispatchers.IO) {
            val res = repository.fetchData(
                search = "panda",
                page = 1
            )
            Log.d("checkxx", "fetchMovies: ${res.body()}")

            if(res.isSuccessful) {
                uiState.value = uiState.value.copy(
                    movies = res.body()?.movies?:emptyList()
                )
            }
        }
    }
}


data class UiData(
    var movies : List<Movies> = emptyList()
)