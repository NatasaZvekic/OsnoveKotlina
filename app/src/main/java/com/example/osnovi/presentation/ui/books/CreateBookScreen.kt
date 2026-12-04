package com.example.osnovi.presentation.ui.books

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.osnovi.data.room.model.Book
import com.example.osnovi.presentation.viewmodel.BooksViewModel


@Composable
fun AddBookScreen(
    viewModel: BooksViewModel = hiltViewModel(),
) {
    var title by remember { mutableStateOf("") }
    var author by remember { mutableStateOf("") }
    var genre by remember { mutableStateOf("") }
    var year by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var isAvailable by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Naziv knjige") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = author,
            onValueChange = { author = it },
            label = { Text("Autor") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = genre,
            onValueChange = { genre = it },
            label = { Text("Žanr") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = year,
            onValueChange = { year = it },
            label = { Text("Godina izdanja") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Opis knjige") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
        )

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = isAvailable,
                onCheckedChange = { isAvailable = it }
            )
            Text("Knjiga je dostupna")
        }

        Button(
            onClick = {
                val bookYear = year.toIntOrNull()

                if (
                    title.isNotBlank() &&
                    author.isNotBlank() &&
                    genre.isNotBlank() &&
                    bookYear != null &&
                    description.isNotBlank()
                ) {
                    viewModel.insertBook(
                        Book(
                            title = title,
                            author = author,
                            genre = genre,
                            year = bookYear,
                            description = description,
                            isAvailable = isAvailable
                        )
                    )

                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Sačuvaj knjigu")
        }
    }
}