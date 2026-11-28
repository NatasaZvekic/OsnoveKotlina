package com.example.osnovi.presentation.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.osnovi.Loading
import com.example.osnovi.data.model.CreateUserRequest
import com.example.osnovi.data.model.State
import com.example.osnovi.presentation.viewmodel.UserViewModel
import dagger.hilt.android.lifecycle.HiltViewModel

@Composable
fun CreateUser(
    function: () -> Unit,
    userViewModel: UserViewModel = hiltViewModel()
) {
    val postState by userViewModel.createUser.collectAsState()
    Column(
        modifier = Modifier.fillMaxWidth().padding(20.dp),
    ) {
        var id by remember { mutableStateOf("") }
        var name by remember { mutableStateOf("") }
        var username by remember { mutableStateOf("") }
        var email by remember { mutableStateOf("") }

        OutlinedTextField(
            value = id,
            onValueChange = { id = it },
            label = { Text("ID") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Name") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            label = { Text("Username") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(30.dp))
        Button(
            onClick = {
                userViewModel.createUser(CreateUserRequest(
                    id = id,
                    name = name,
                    username = username,
                    email = email
                ))
            },
            enabled = id.isNotEmpty() && name.isNotEmpty() && username.isNotEmpty() && email.isNotEmpty()
        ) {
            Text("Dodaj")
        }

        when(postState){
            is State.Loading -> {}
            is State.Success -> {
                Text("Korisnik je uspesno dodat")

            }
            is State.Error -> {
                Text("Greska pri dodavanju korisniika")
            }
        }

        Button(
            onClick = {
                function()
            }
        ){
            Text("Povratak na listu")
        }
    }
}