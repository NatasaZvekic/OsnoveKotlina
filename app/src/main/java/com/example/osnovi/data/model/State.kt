package com.example.osnovi.data.model

sealed class State<T>{
class Loading<T> : State<T>()
data class Success<T>(val data : T) : State<T>()
data class Error<T>(val message : String) : State<T>()
}