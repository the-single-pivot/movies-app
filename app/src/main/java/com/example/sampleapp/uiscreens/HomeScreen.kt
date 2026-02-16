package com.example.sampleapp.uiscreens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.sampleapp.data.Movies

@Composable
fun HomeScreen(
    onItemClick: (Movies) -> Unit = {},
    viewModel: MoviesViewModel = hiltViewModel()
) {

    val uiState = viewModel.uiState.collectAsStateWithLifecycle().value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {

        // Optional debug
        Text(
            text = "Movies Count: ${uiState.movies.size}",
            style = MaterialTheme.typography.titleMedium
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            items(
                items = uiState.movies,
                key = { movie -> movie.imdbID ?: movie.hashCode().toString() }
            ) { movie ->

                MovieItem(
                    data = movie,
                )
            }
        }
    }
}


@Composable
fun MovieItem(data: Movies) {
    Column(
        modifier = Modifier.wrapContentSize()
    ) {
        Row {
            Text(data.title ?: "", modifier = Modifier.padding(end = 4.dp))
            Text(data.year ?: "")
        }
    }
}