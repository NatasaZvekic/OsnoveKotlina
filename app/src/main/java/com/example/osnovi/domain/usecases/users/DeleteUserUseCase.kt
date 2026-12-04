package com.example.osnovi.domain.usecases.users

import com.example.osnovi.data.model.State
import com.example.osnovi.data.repository.UserRepository
import javax.inject.Inject

class DeleteUserUseCase  @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend fun deleteUser(id : String) : State<Unit>{
        return userRepository.deleteUser(id)
    }
}