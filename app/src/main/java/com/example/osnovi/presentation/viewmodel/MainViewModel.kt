package com.example.osnovi.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.example.osnovi.domain.usecases.sharedpref.GetSharedPrefUseCase
import com.example.osnovi.domain.usecases.sharedpref.SetFirstLaunchUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject

@HiltViewModel
class MainViewModel  @Inject constructor(
    val setSharedPreferenceUseCase : SetFirstLaunchUseCase,
    val getSharedPrefUseCase: GetSharedPrefUseCase
) : ViewModel(){

    fun setSharedPref(value : Boolean){
        setSharedPreferenceUseCase.invoke(value)
    }

    fun getSharedPref() : Boolean{
        return getSharedPrefUseCase.invoke()
    }
}