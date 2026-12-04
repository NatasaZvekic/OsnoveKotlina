package com.example.osnovi.domain.usecases.users

import com.example.osnovi.data.repository.UserRepository
import javax.inject.Inject
import com.example.osnovi.data.model.State
import com.example.osnovi.domain.mapper.mapUser
import com.example.osnovi.presentation.model.UserUI

class GetUsersUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend fun getUsers() : State<List<UserUI>>{
        val response =  userRepository.getUsers()
        if(response is State.Success){
            return State.Success(response.data.map {
                mapUser(it)
            }
            )
        }
        return State.Error((response as State.Error).message)
    }
}