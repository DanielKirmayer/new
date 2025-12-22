package com.example.anew

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.firstOrNull

private val Context.dataStore by preferencesDataStore("jokes_store")

object JokeDataStore {

    private val JOKES_KEY = stringPreferencesKey("all_jokes")



    suspend fun loadJokes(context: Context): List<String> {
        val prefs = context.dataStore.data.firstOrNull() ?: return emptyList()
        val raw = prefs[JOKES_KEY] ?: ""
        if (raw.isEmpty()) return emptyList()
        return raw.split(";;")
    }

    suspend fun saveJokes(context: Context, jokes: List<String>) {
        val joined = jokes.joinToString(";;")
        context.dataStore.edit { prefs ->
            prefs[JOKES_KEY] = joined
        }
    }

    suspend fun addJoke(context: Context, joke: String) {
        val current = loadJokes(context).toMutableList()
        current.add(joke)
        saveJokes(context, current)
    }

    suspend fun clearJokes(context: Context) {
        context.dataStore.edit { prefs ->
            prefs[JOKES_KEY] = ""
        }
    }
}
