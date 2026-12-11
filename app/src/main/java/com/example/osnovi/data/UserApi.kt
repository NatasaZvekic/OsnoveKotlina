package com.example.osnovi.data

import com.example.osnovi.data.model.CreateUserRequest
import com.example.osnovi.data.model.State
import com.example.osnovi.data.model.User
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.Response

interface UserApi {

    @GET("users")
    suspend fun getUsers() : Response<List<User>>

    @POST("users")
    suspend fun createPost(
        @Body request : CreateUserRequest
    ) : User

    @DELETE("users/{id}")
    suspend fun deleteUser(
        @Path ("id") id : String
    )
}