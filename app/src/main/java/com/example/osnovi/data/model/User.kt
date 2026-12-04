package com.example.osnovi.data.model

data class User(
    val id: String,
    val name: String,
    val username : String,
    val email : String,
    val address : Address
    )

data class Address(
    val city : String
)