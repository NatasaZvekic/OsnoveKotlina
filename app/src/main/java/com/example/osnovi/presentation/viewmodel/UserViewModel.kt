package com.example.osnovi.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.osnovi.data.model.User
import com.example.osnovi.domain.userusecase.GetUsersUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.example.osnovi.data.model.State
import kotlinx.coroutines.flow.asStateFlow

@HiltViewModel
class UserViewModel @Inject constructor(
    private val getUsersUseCase: GetUsersUseCase
) : ViewModel(){
    private val _users = MutableStateFlow<State<List<User>>>(State.Loading())
    val users = _users.asStateFlow()

    fun getUsers(){
        viewModelScope.launch(Dispatchers.IO) {
            _users.value = getUsersUseCase.getUsers()
        }
    }
}