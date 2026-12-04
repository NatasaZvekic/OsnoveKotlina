package com.example.osnovi.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.osnovi.data.model.CreateUserRequest
import com.example.osnovi.data.model.User
import com.example.osnovi.domain.usecases.users.GetUsersUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.example.osnovi.data.model.State
import com.example.osnovi.domain.usecases.users.CreateUserUseCase
import com.example.osnovi.domain.usecases.users.DeleteUserUseCase
import com.example.osnovi.presentation.model.UserUI
import kotlinx.coroutines.flow.asStateFlow

@HiltViewModel
class UserViewModel @Inject constructor(
    private val getUsersUseCase: GetUsersUseCase,
    private val createUserUseCase : CreateUserUseCase,
    private val deleteUserUseCase : DeleteUserUseCase
) : ViewModel(){
    private val _users = MutableStateFlow<State<List<UserUI>>>(State.Loading())
    val users = _users.asStateFlow()

    private val _createUser = MutableStateFlow<State<User>>(State.Loading())
    val createUser = _createUser.asStateFlow()

    private val _deleteUser = MutableStateFlow<State<Unit>>(State.Loading())
    val deleteUser = _deleteUser.asStateFlow()

    fun getUsers(){
        viewModelScope.launch(Dispatchers.IO) {
            _users.value = getUsersUseCase.getUsers()
        }
    }

    fun createUser(request: CreateUserRequest){
        viewModelScope.launch(Dispatchers.IO) {
            _createUser.value = createUserUseCase.createUser(request)
        }
    }

    fun deleteUser(id : String){
        viewModelScope.launch(Dispatchers.IO) {
            _deleteUser.value = deleteUserUseCase.deleteUser(id)
        }
    }
}