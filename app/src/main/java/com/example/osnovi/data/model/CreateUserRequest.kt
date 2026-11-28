package com.example.osnovi.data.model

data class CreateUserRequest(
    val id : String,
    val name : String,
    val username : String,
    val email : String
)