package com.example.starcollector.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.starcollector.data.HighScoreRepository
import com.example.starcollector.game.GameEngine
import com.example.starcollector.game.GameState
import com.example.starcollector.game.GameStatus
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class GameViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = HighScoreRepository(application)
    private val engine = GameEngine()

    private val _uiState = MutableStateFlow(GameState())
    val uiState: StateFlow<GameState> = _uiState.asStateFlow()
    private var gameLoopJob: Job? = null

    init {
        viewModelScope.launch {
            repository.highScore.collect { best ->
                _uiState.value = _uiState.value.copy(highScore = best)
            }
        }
    }

    fun startGame() {
        _uiState.value = engine.reset().copy(highScore = _uiState.value.highScore)
        startLoop()
    }

    fun pauseGame() {
        if (_uiState.value.status == GameStatus.PLAYING) {
            _uiState.value = _uiState.value.copy(status = GameStatus.PAUSED)
            gameLoopJob?.cancel()
        }
    }

    fun resumeGame() {
        if (_uiState.value.status == GameStatus.PAUSED) {
            _uiState.value = _uiState.value.copy(status = GameStatus.PLAYING)
            startLoop()
        }
    }

    fun returnToMenu() {
        gameLoopJob?.cancel()
        _uiState.value = _uiState.value.copy(status = GameStatus.MENU, objects = emptyList())
    }

    fun movePlayer(normalizedX: Float) {
        _uiState.value = engine.movePlayer(_uiState.value, normalizedX)
    }

    private fun startLoop() {
        gameLoopJob?.cancel()
        gameLoopJob = viewModelScope.launch {
            var previous = System.nanoTime()
            while (isActive && _uiState.value.status == GameStatus.PLAYING) {
                delay(16)
                val now = System.nanoTime()
                val dt = (now - previous) / 1_000_000_000f
                previous = now
                val next = engine.update(_uiState.value, dt)
                _uiState.value = next
                if (next.status == GameStatus.GAME_OVER) {
                    repository.saveIfHigher(next.score)
                    break
                }
            }
        }
    }

    override fun onCleared() {
        gameLoopJob?.cancel()
        super.onCleared()
    }
}
