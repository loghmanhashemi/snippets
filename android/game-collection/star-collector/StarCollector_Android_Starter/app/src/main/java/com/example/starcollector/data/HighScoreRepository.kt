package com.example.starcollector.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "star_collector_settings")

class HighScoreRepository(private val context: Context) {
    private val highScoreKey = intPreferencesKey("high_score")

    val highScore: Flow<Int> = context.dataStore.data.map { preferences ->
        preferences[highScoreKey] ?: 0
    }

    suspend fun saveIfHigher(score: Int) {
        context.dataStore.edit { preferences ->
            val current = preferences[highScoreKey] ?: 0
            if (score > current) preferences[highScoreKey] = score
        }
    }
}
