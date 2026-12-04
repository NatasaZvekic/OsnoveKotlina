package com.example.osnovi.presentation.model

import com.example.osnovi.data.model.Address

data class UserUI(
    val id: String,
    val fullName : String,
    val email : String,
    val address : Address
)