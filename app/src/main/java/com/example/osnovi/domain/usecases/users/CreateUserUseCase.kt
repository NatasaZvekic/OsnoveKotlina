package com.example.osnovi.domain.usecases.users

import com.example.osnovi.data.model.CreateUserRequest
import com.example.osnovi.data.model.State
import com.example.osnovi.data.model.User
import com.example.osnovi.data.repository.UserRepository
import javax.inject.Inject

class CreateUserUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend fun createUser(request: CreateUserRequest) : State<User>{
        return userRepository.createPost(request)
    }
}