package com.example.osnovi.data.repository

import com.example.osnovi.data.UserApi
import com.example.osnovi.data.model.User
import javax.inject.Inject
import com.example.osnovi.data.model.State
import javax.inject.Singleton

@Singleton
class UserRepository @Inject constructor(
    private val userApi: UserApi
) {

    suspend fun getUsers() : State<List<User>>{
        try {
            return State.Success(userApi.getUsers())
        } catch (e : Exception){
            return State.Error("Greska pri povlacenju podataka")
        }

    }
}