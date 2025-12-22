package com.example

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.anew.JokeDataStore
import kotlinx.coroutines.launch

class DataManager(
    private val appContext: Context
) : ViewModel() {

    var player1Joke by mutableStateOf("")


    var player2Joke by mutableStateOf("")


    var allJokes = mutableStateListOf<String>()


    init {
        viewModelScope.launch {
            val jokes = JokeDataStore.loadJokes(appContext)
            allJokes.addAll(jokes)
        }
    }

    fun saveJoke(player: Int, joke: String) {
        if (player == 1) player1Joke = joke else player2Joke = joke
    }

    fun saveRoundToHistory() {
        allJokes.add(player1Joke)
        allJokes.add(player2Joke)
        persist()
    }

    private fun persist() {
        viewModelScope.launch {
            JokeDataStore.saveJokes(appContext, allJokes)
        }
    }
}


