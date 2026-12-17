package com.example.starcollector.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.starcollector.game.GameObject
import com.example.starcollector.game.GameState
import com.example.starcollector.game.GameStatus
import com.example.starcollector.viewmodel.GameViewModel

@Composable
fun StarCollectorApp(state: GameState, viewModel: GameViewModel) {
    Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF080D20)) {
        when (state.status) {
            GameStatus.MENU -> MenuScreen(state.highScore, viewModel::startGame)
            GameStatus.PLAYING -> GameScreen(state, viewModel)
            GameStatus.PAUSED -> OverlayScreen(
                title = "Paused",
                subtitle = "Take a breath, pilot.",
                primary = "Resume",
                onPrimary = viewModel::resumeGame,
                secondary = "Restart",
                onSecondary = viewModel::startGame,
                tertiary = "Main Menu",
                onTertiary = viewModel::returnToMenu
            )
            GameStatus.GAME_OVER -> OverlayScreen(
                title = "Game Over",
                subtitle = "Score: ${state.score}    Best: ${maxOf(state.score, state.highScore)}",
                primary = "Play Again",
                onPrimary = viewModel::startGame,
                secondary = "Main Menu",
                onSecondary = viewModel::returnToMenu
            )
        }
    }
}

@Composable
private fun MenuScreen(highScore: Int, onPlay: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("⭐", fontSize = 64.sp)
        Text("STAR COLLECTOR", fontSize = 30.sp, fontWeight = FontWeight.Black, color = Color.White)
        Text("Collect stars. Avoid asteroids.", color = Color(0xFFB8C5E8), modifier = Modifier.padding(top = 12.dp))
        Text("High score: $highScore", color = Color(0xFFFFD166), modifier = Modifier.padding(24.dp))
        Button(onClick = onPlay) { Text("PLAY") }
    }
}

@Composable
private fun GameScreen(state: GameState, viewModel: GameViewModel) {
    Column(Modifier.fillMaxSize().padding(12.dp)) {
        Row(
            Modifier.fillMaxWidth().padding(bottom = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Score: ${state.score}", color = Color.White, fontWeight = FontWeight.Bold)
            Text("❤️ ${state.lives}", color = Color.White, fontWeight = FontWeight.Bold)
            Button(onClick = viewModel::pauseGame) { Text("Pause") }
        }
        GameCanvas(
            state = state,
            onDrag = viewModel::movePlayer,
            modifier = Modifier.weight(1f).fillMaxWidth()
        )
        Text("Drag left or right to move", color = Color(0xFFB8C5E8), modifier = Modifier.align(Alignment.CenterHorizontally).padding(10.dp))
    }
}

@Composable
private fun GameCanvas(
    state: GameState,
    onDrag: (Float) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier.background(Color(0xFF101A38), RoundedCornerShape(18.dp))) {
        Canvas(
            modifier = Modifier.fillMaxSize().pointerInput(Unit) {
                detectDragGestures { change, _ ->
                    val normalized = change.position.x / size.width.toFloat()
                    onDrag(normalized)
                }
            }
        ) {
            // Decorative stars
            for (i in 0 until 45) {
                val x = (i * 73f % size.width)
                val y = (i * 137f % size.height)
                drawCircle(Color(0xFF53658F), radius = 1.5f, center = Offset(x, y))
            }

            state.objects.forEach { obj -> drawGameObject(obj, size.width, size.height) }

            val playerCenter = Offset(state.playerX * size.width, size.height * 0.88f)
            drawCircle(Color(0xFF64D8FF), radius = size.width * 0.045f, center = playerCenter)
            drawCircle(Color.White, radius = size.width * 0.018f, center = playerCenter)
        }
    }
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawGameObject(
    obj: GameObject,
    width: Float,
    height: Float
) {
    val center = Offset(obj.x * width, obj.y * height)
    val color = if (obj.isStar) Color(0xFFFFD166) else Color(0xFFFF6B6B)
    drawCircle(color, radius = obj.radius * width, center = center)
    if (obj.isStar) {
        drawCircle(Color.White, radius = obj.radius * width * 0.28f, center = center)
    }
}

@Composable
private fun OverlayScreen(
    title: String,
    subtitle: String,
    primary: String,
    onPrimary: () -> Unit,
    secondary: String,
    onSecondary: () -> Unit,
    tertiary: String? = null,
    onTertiary: (() -> Unit)? = null
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(title, color = Color.White, fontSize = 34.sp, fontWeight = FontWeight.Bold)
        Text(subtitle, color = Color(0xFFB8C5E8), modifier = Modifier.padding(vertical = 22.dp))
        Button(onClick = onPrimary) { Text(primary) }
        Button(onClick = onSecondary, modifier = Modifier.padding(top = 8.dp)) { Text(secondary) }
        if (tertiary != null && onTertiary != null) {
            Button(onClick = onTertiary, modifier = Modifier.padding(top = 8.dp)) { Text(tertiary) }
        }
    }
}
