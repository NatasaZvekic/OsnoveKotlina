package com.example.osnovi.presentation.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.osnovi.data.model.State
import com.example.osnovi.presentation.viewmodel.UserViewModel

@Composable
fun UsersScreen(
    function : () -> Unit,
    userViewModel: UserViewModel = hiltViewModel()
) {
    val users by userViewModel.users.collectAsState()
    var showDialog by remember { mutableStateOf(false) }
    var selectedUserId by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        userViewModel.getUsers()
    }

    when (users) {
        is State.Loading -> {
            CircularProgressIndicator()
        }

        is State.Success -> {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Button(
                    shape = RoundedCornerShape(16.dp),
                    colors =  ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF7054B61)
                    ),
                    onClick = {
                        function()
                    }
                ){
                    Icon(Icons.Default.Add, contentDescription = null)
                    Text("Kreiraj korisnika")
                }
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items((users as State.Success).data) { user ->
                        Card(
                            modifier = Modifier.padding(6.dp).fillMaxWidth()
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ){
                                Column(
                                    modifier = Modifier.padding(16.dp)
                                ) {
                                    Text("${user.name} ${user.username}")
                                    Spacer(modifier = Modifier.height(20.dp))
                                    Text("${user.email}")
                                }

                                Spacer(modifier = Modifier.weight(1f))
                                IconButton(
                                    onClick = {
                                        showDialog = true
                                        selectedUserId = user.id
                                    }
                                ) {
                                    Icon(
                                        Icons.Default.Delete,
                                        contentDescription = null,
                                        tint = Color(0xFF7054B61)
                                    )
                                }
                                Spacer(modifier = Modifier.width(20.dp))
                            }

                        }
                    }
                }
            }
            if(showDialog == true ) AlertDialog(
                onDismissRequest = {

                },
                title = {
                    Text("Delete user")
                },
                text = {
                    Text("Are you sure you want to delete this user?")
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            userViewModel.deleteUser(selectedUserId)
                            showDialog = false

                        }
                    ) {
                        Text("Delete")
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = {
                            showDialog = false
                        }
                    ) {
                        Text("Cancel")
                    }
                }
            )
        }

        is State.Error -> {
            val message = (users as State.Error).message
            Text(
                message
            )
        }
    }
}