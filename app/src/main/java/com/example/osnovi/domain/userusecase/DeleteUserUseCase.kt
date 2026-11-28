package com.example.osnovi.domain.userusecase

import com.example.osnovi.data.model.CreateUserRequest
import com.example.osnovi.data.model.State
import com.example.osnovi.data.model.User
import com.example.osnovi.data.repository.UserRepository
import javax.inject.Inject

class DeleteUserUseCase  @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend fun deleteUser(id : String) : State<Unit>{
        return userRepository.deleteUser(id)
    }
}