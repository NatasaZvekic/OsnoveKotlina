package com.example.osnovi.presentation.ui.books

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.osnovi.presentation.viewmodel.BooksViewModel


@Composable
fun BooksScreen(
    viewModel: BooksViewModel = hiltViewModel()
) {
    val books by viewModel.books.collectAsState(
        initial = emptyList()
    )

    LaunchedEffect(Unit) {
        viewModel.getAllBooks()
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

//        Button(onClick = {
//            function()
//        }) {
//            Icon(
//                Icons.Default.Add, null
//            )
//            Text("Dodaj novu knjigu")
//        }
        Text(
            text = "Dodavanje knjige",
            style = MaterialTheme.typography.headlineMedium
        )
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(
                items = books,
                key = { it.id }
            ) { book ->

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = book.title,
                            style = MaterialTheme.typography.titleMedium
                        )

                        Text(
                            text = "Autor: ${book.author}"
                        )

                        Text(
                            text = "Žanr: ${book.genre}"
                        )

                        Text(
                            text = "Godina: ${book.year}"
                        )

                        Text(
                            text = if (book.isAvailable) {
                                "Dostupna"
                            } else {
                                "Pozajmljena"
                            },
                            color = if (book.isAvailable) {
                                Color(0xFF2E7D32)
                            } else {
                                Color.Red
                            }
                        )
                    }
                }
            }
        }
    }
}