package com.example.osnovi.domain.usecases.sharedpref

import com.example.osnovi.data.repository.SharedPreferencesRepository
import jakarta.inject.Inject

class GetSharedPrefUseCase @Inject constructor (
    private val repository: SharedPreferencesRepository
) {
    fun invoke() : Boolean{
        return repository.isFirstLaunch()
    }
}