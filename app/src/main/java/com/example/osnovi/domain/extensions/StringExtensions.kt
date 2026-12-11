package com.example.osnovi.domain.extensions

import com.example.osnovi.data.room.model.Book

fun String.checkIfContainString(text : String) : Boolean{
    return this.contains(text)
}

fun Int.addTenValues(){
    this + 10
    this / 2
    this - 10
}

fun Book.checkIfYearGreaterThan2000() : Boolean{
    return this.year > 2000
}