package com.example.osnovi.presentation.ui.categories

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.osnovi.presentation.viewmodel.CategoriesViewModel
import com.example.osnovi.data.room.model.Category

@Composable
fun AddCategoryScreen(
    viewModel: CategoriesViewModel = hiltViewModel(),
    onBack: () -> Unit = {}
) {
    var name by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Nazad"
                )
            }

            Text(
                text = "Dodaj kategoriju",
                style = MaterialTheme.typography.headlineSmall
            )
        }

        OutlinedTextField(
            value = name,
            onValueChange = {
                name = it
                errorMessage = null
            },
            label = { Text("Naziv kategorije") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            isError = errorMessage != null
        )

        errorMessage?.let {
            Text(
                text = it,
                color = MaterialTheme.colorScheme.error
            )
        }

        Button(
            onClick = {
                if (name.isBlank()) {
                    errorMessage = "Unesite naziv kategorije"
                } else {
                    viewModel.insertCategory(
                        Category(name = name.trim())
                    )
                    name = ""
                    onBack()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Sačuvaj kategoriju")
        }

        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Otkaži")
        }
    }
}