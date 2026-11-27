package com.example.osnovi.data

import com.example.osnovi.data.model.State
import com.example.osnovi.data.model.User
import retrofit2.http.GET

interface UserApi {

    @GET("users")
    suspend fun getUsers() : List<User>
}