package com.example.starcollector.game

import kotlin.math.abs
import kotlin.random.Random

/**
 * Lightweight normalized-coordinate game simulation.
 * Coordinates are in the range 0..1, independent of screen pixels.
 */
class GameEngine {
    private var nextId = 0L
    private var spawnAccumulator = 0f

    fun reset(): GameState {
        nextId = 0L
        spawnAccumulator = 0f
        return GameState(status = GameStatus.PLAYING)
    }

    fun update(old: GameState, deltaSeconds: Float): GameState {
        if (old.status != GameStatus.PLAYING) return old

        val dt = deltaSeconds.coerceIn(0f, 0.05f)
        val elapsed = old.elapsedSeconds + dt
        val difficulty = 1f + (elapsed / 30f) * 0.18f
        val fallSpeed = 0.28f * difficulty

        spawnAccumulator += dt
        val spawnInterval = (0.85f - elapsed * 0.003f).coerceAtLeast(0.32f)
        var objects = old.objects.map { it.copy(y = it.y + fallSpeed * dt) }.toMutableList()

        while (spawnAccumulator >= spawnInterval) {
            spawnAccumulator -= spawnInterval
            val isStar = Random.nextFloat() < 0.68f
            objects += GameObject(
                id = nextId++,
                x = Random.nextFloat().coerceIn(0.08f, 0.92f),
                y = -0.05f,
                radius = if (isStar) 0.025f else 0.035f,
                isStar = isStar
            )
        }

        var score = old.score
        var lives = old.lives
        val remaining = mutableListOf<GameObject>()
        for (obj in objects) {
            val hit = abs(obj.x - old.playerX) < (obj.radius + 0.045f) &&
                abs(obj.y - 0.88f) < (obj.radius + 0.035f)
            if (hit) {
                if (obj.isStar) score += 10 else lives -= 1
            } else if (obj.y < 1.08f) {
                remaining += obj
            }
        }

        return old.copy(
            objects = remaining,
            score = score,
            lives = lives.coerceAtLeast(0),
            elapsedSeconds = elapsed,
            status = if (lives <= 0) GameStatus.GAME_OVER else GameStatus.PLAYING
        )
    }

    fun movePlayer(state: GameState, normalizedX: Float): GameState =
        state.copy(playerX = normalizedX.coerceIn(0.06f, 0.94f))
}
