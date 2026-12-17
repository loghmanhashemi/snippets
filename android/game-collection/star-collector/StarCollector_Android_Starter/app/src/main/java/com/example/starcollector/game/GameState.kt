package com.example.starcollector.game

enum class GameStatus { MENU, PLAYING, PAUSED, GAME_OVER }

data class GameObject(
    val id: Long,
    val x: Float,
    val y: Float,
    val radius: Float,
    val isStar: Boolean
)

data class GameState(
    val status: GameStatus = GameStatus.MENU,
    val playerX: Float = 0.5f,
    val objects: List<GameObject> = emptyList(),
    val score: Int = 0,
    val lives: Int = 3,
    val highScore: Int = 0,
    val elapsedSeconds: Float = 0f,
    val worldWidth: Float = 1f,
    val worldHeight: Float = 1f
)
