package com.example.osnovi.data.repository

import com.example.osnovi.data.UserApi
import com.example.osnovi.data.model.CreateUserRequest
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
            val response = userApi.getUsers()
            if(response.isSuccessful){
                return State.Success(response.body() ?: emptyList())
            } else {
                val statusCode = response.code() //404, 400, ,...
                return State.Error("Greske: $statusCode")
            }

        } catch (e : Exception){
            return State.Error("Greska pri povlacenju podataka")
        }

    }

    suspend fun createPost(request: CreateUserRequest) : State<User>{
        try {
            return State.Success(userApi.createPost(request))
        } catch (e : Exception){
            return State.Error("Greska pri povlacenju podataka")
        }
    }

    suspend fun deleteUser(id : String) : State<Unit>{
        try {
            return State.Success(userApi.deleteUser(id))
        } catch (e : Exception){
            return State.Error("Greska pri brisanju podataka")
        }
    }

}