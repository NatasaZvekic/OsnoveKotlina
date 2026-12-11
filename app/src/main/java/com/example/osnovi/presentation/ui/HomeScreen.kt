package com.example.osnovi.presentation.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.osnovi.presentation.viewmodel.MainViewModel

@Composable
fun HomeScreen( viewModel: MainViewModel = hiltViewModel()) {
    var isFirstLaunch by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        isFirstLaunch = viewModel.getSharedPref()
    }

    Column {
        if (isFirstLaunch) {
            Text("Dobrodošli u aplikaciju!")

            Button(onClick = {
                viewModel.setSharedPref(false)

            }) {
                Text("Započni")
            }
        } else {
            Text("Dobrodošli nazad!")
        }
    }
}