package com.example.osnovi.domain.usecases.sharedpref

import com.example.osnovi.data.repository.SharedPreferencesRepository
import jakarta.inject.Inject

class SetFirstLaunchUseCase @Inject constructor (
    private val repository: SharedPreferencesRepository
) {
     fun invoke(value: Boolean) {
        repository.setFirstLaunch(value)
    }
}