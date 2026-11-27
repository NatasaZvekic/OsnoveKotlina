package com.example.osnovi.presentation.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.osnovi.data.model.State
import com.example.osnovi.presentation.viewmodel.UserViewModel

@Composable
fun UsersScreen(
    userViewModel: UserViewModel = hiltViewModel()
) {
    val users by userViewModel.users.collectAsState()

    LaunchedEffect(Unit) {
        userViewModel.getUsers()
    }

    when (users) {
        is State.Loading -> {
            CircularProgressIndicator()
        }

        is State.Success -> {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items((users as State.Success).data) { user ->
                    Card(
                        modifier = Modifier.padding(6.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text("${user.name} ${user.username}")
                            Spacer(modifier = Modifier.height(20.dp))
                            Text("${user.email}")
                        }
                    }
                }
            }
        }

        is State.Error -> {
            val message = (users as State.Error).message
            Text(
                message
            )
        }
    }
}