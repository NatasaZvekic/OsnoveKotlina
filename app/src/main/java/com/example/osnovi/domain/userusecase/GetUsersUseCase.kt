package com.example.osnovi.domain.userusecase

import com.example.osnovi.data.repository.UserRepository
import javax.inject.Inject
import com.example.osnovi.data.model.User
import com.example.osnovi.data.model.State

class GetUsersUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend fun getUsers() : State<List<User>>{
        return userRepository.getUsers()
    }
}