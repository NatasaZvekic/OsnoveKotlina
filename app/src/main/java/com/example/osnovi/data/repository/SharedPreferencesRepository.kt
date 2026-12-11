package com.example.osnovi.data.repository

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import jakarta.inject.Inject
import androidx.core.content.edit

class SharedPreferencesRepository @Inject constructor(@ApplicationContext context: Context) {

    private val prefs = context.getSharedPreferences(
        "MyPrefs",
        Context.MODE_PRIVATE
    )

    fun isFirstLaunch(): Boolean {
        return prefs.getBoolean("isFirstLaunch", true)
    }

    fun setFirstLaunch(value: Boolean) {
        prefs.edit { putBoolean("isFirstLaunch", value) }
    }
}