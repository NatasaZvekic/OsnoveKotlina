package com.example.osnovi.presentation.ui.books

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.osnovi.presentation.viewmodel.BooksViewModel

@Composable
fun BooksScreen(
    function: () -> Unit,
    viewModel: BooksViewModel = hiltViewModel()
) {
    val books by viewModel.books.collectAsState(initial = emptyList())
    var searchQuery by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        viewModel.getAllBooks()
    }

    LaunchedEffect(searchQuery) {
        viewModel.searchBook(searchQuery)
    }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = "Moja biblioteka",
            style = MaterialTheme.typography.headlineLarge
        )

        Text(
            text = "Pronađi svoju sledeću omiljenu knjigu.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Button(
            onClick = function,
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.Add, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Dodaj novu knjigu")
        }

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Pretraži knjige...") },
            leadingIcon = {
                Icon(Icons.Default.Search, contentDescription = "Pretraga")
            },
            singleLine = true,
            shape = MaterialTheme.shapes.large
        )
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(
                items = books,
                key = { it.id }
            ) { book ->

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 3.dp
                    ),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = book.title,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )

                        HorizontalDivider()

                        Text("Autor: ${book.author}")
                        Text("Žanr: ${book.genre}")
                        Text("Godina izdanja: ${book.year}")

                        Spacer(modifier = Modifier.height(4.dp))

                        Surface(
                            color = if (book.isAvailable)
                                Color(0xFFE8F5E9)
                            else
                                Color(0xFFFFEBEE),
                            shape = MaterialTheme.shapes.small
                        ) {
                            Text(
                                text = if (book.isAvailable)
                                    "Dostupna"
                                else
                                    "Pozajmljena",
                                modifier = Modifier.padding(
                                    horizontal = 12.dp,
                                    vertical = 6.dp
                                ),
                                color = if (book.isAvailable)
                                    Color(0xFF2E7D32)
                                else
                                    Color(0xFFC62828),
                                style = MaterialTheme.typography.labelMedium
                            )
                        }
                    }
                }

            }
        }
    }
}