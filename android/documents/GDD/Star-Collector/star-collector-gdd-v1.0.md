# Game Design Document

## 1. Game Overview

| Property | Description |
|---|---|
| Game Title | Star Collector |
| Genre | Casual / Arcade |
| Platform | Android |
| Game Engine | Native Android |
| Programming Language | Kotlin |
| UI Framework | Jetpack Compose |
| Orientation | Portrait |
| Game Mode | Single-player |
| Target Audience | Casual mobile gamers |

### 1.1 Game Concept

Star Collector is a simple 2D arcade game where the player controls a spaceship and collects falling stars while avoiding dangerous obstacles.

The objective is to collect as many stars as possible without losing all available lives.

### 1.2 Core Features

- Simple touch-based controls.
- Increasing difficulty over time.
- Score and high-score system.
- Multiple collectible items.
- Obstacles and collision detection.
- Pause and game-over screens.
- Local high-score persistence.

---

## 2. Gameplay

### 2.1 Core Gameplay Loop

1. Start a new game.
2. Control the spaceship using touch input.
3. Collect falling stars.
4. Avoid incoming obstacles.
5. Earn points.
6. Lose lives when hitting obstacles.
7. Game ends when all lives are lost.
8. View the final score and try again.

### 2.2 Player Controls

| Input | Action |
|---|---|
| Touch and drag | Move spaceship horizontally |
| Pause button | Pause the game |
| Play Again | Restart the game |

### 2.3 Game Rules

- Collecting a star gives 10 points.
- Hitting an obstacle removes one life.
- The player starts with 3 lives.
- The game ends when lives reach zero.
- Game difficulty increases every 30 seconds.

---

## 3. Game Objects

### 3.1 Player

**Object:** Spaceship

Properties:
- Position (X, Y)
- Movement speed
- Collision boundary
- Current lives

### 3.2 Collectibles

**Object:** Star

Properties:
- Position
- Falling speed
- Point value: 10

### 3.3 Obstacles

**Object:** Asteroid

Properties:
- Position
- Falling speed
- Collision boundary
- Damage: 1 life

---

## 4. Screens and UI

### 4.1 Main Menu

Elements:
- Game title
- Play button
- High score
- Settings button

### 4.2 Gameplay Screen

Elements:
- Player spaceship
- Falling stars
- Falling asteroids
- Current score
- Remaining lives
- Pause button

### 4.3 Pause Screen

Elements:
- Resume button
- Restart button
- Main menu button

### 4.4 Game Over Screen

Elements:
- Game Over message
- Final score
- High score
- Play Again button
- Main Menu button

---

## 5. Visual and Audio Direction

### 5.1 Visual Style

- 2D cartoon graphics.
- Space-themed background.
- Colorful collectible objects.
- Simple animations.
- Minimalist user interface.

### 5.2 Audio

- Background music.
- Star collection sound.
- Collision sound.
- Button interaction sounds.
- Game-over sound.

---

## 6. Technical Design

### 6.1 Technology Stack

| Component | Technology |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose |
| Graphics | Compose Canvas |
| Architecture | MVVM |
| State Management | ViewModel + StateFlow |
| Local Storage | DataStore |
| Build System | Gradle |
| Platform | Android |

### 6.2 Suggested Project Structure

```text
app/
└── src/main/java/com/example/starcollector/
    │
    ├── MainActivity.kt
    │
    ├── ui/
    │   ├── screens/
    │   │   ├── MainMenuScreen.kt
    │   │   ├── GameScreen.kt
    │   │   ├── PauseScreen.kt
    │   │   └── GameOverScreen.kt
    │   │
    │   ├── components/
    │   │   ├── GameCanvas.kt
    │   │   ├── ScoreBoard.kt
    │   │   └── GameControls.kt
    │   │
    │   └── theme/
    │
    ├── game/
    │   ├── GameEngine.kt
    │   ├── GameState.kt
    │   ├── GameObject.kt
    │   ├── Player.kt
    │   ├── Collectible.kt
    │   └── Obstacle.kt
    │
    ├── viewmodel/
    │   └── GameViewModel.kt
    │
    └── data/
        └── HighScoreRepository.kt
```

### 6.3 Game Architecture

The game uses a simple separation of responsibilities:

- **Compose UI:** Displays menus, game objects, and HUD.
- **Game Engine:** Updates positions, movement, collisions, and scoring.
- **ViewModel:** Manages game state and communicates with the UI.
- **Repository:** Stores and retrieves the high score.

### 6.4 Game Loop

The game loop should update the game state at regular intervals.

Suggested responsibilities:

1. Calculate elapsed time.
2. Update player position.
3. Move collectibles and obstacles.
4. Detect collisions.
5. Update score and lives.
6. Spawn new objects.
7. Publish the updated game state.

Use a coroutine-based update loop in the ViewModel or a dedicated game engine. Avoid performing game simulation directly inside frequently recomposing UI code.

---

## 7. Game State

Possible game states:

| State | Description |
|---|---|
| MENU | Main menu displayed |
| PLAYING | Game is running |
| PAUSED | Game is temporarily stopped |
| GAME_OVER | Player has lost all lives |

Example Kotlin representation:

```kotlin
enum class GameStatus {
    MENU,
    PLAYING,
    PAUSED,
    GAME_OVER
}
```

---

## 8. Development Plan

### Phase 1: Foundation
- Create Android project.
- Configure Jetpack Compose.
- Create main menu.
- Implement screen navigation.

### Phase 2: Core Gameplay
- Implement player movement.
- Draw game objects using Canvas.
- Implement object spawning.
- Implement collision detection.
- Implement scoring and lives.

### Phase 3: Game Systems
- Add pause and resume.
- Add difficulty progression.
- Implement game-over conditions.
- Save high scores.

### Phase 4: Polish
- Add animations.
- Add sound effects.
- Improve UI.
- Test different screen sizes.
- Fix bugs and optimize performance.

---

## 9. Minimum Viable Product (MVP)

The first playable version must include:

- [ ] Main menu.
- [ ] Player movement.
- [ ] Collectible objects.
- [ ] Obstacles.
- [ ] Collision detection.
- [ ] Score system.
- [ ] Lives system.
- [ ] Game-over screen.
- [ ] Restart functionality.

Features such as sound, animations, settings, and difficulty progression can be added later.

---

## 10. Scope and Limitations

The initial version will:

- Support Android only.
- Be single-player.
- Use simple 2D graphics.
- Require no internet connection.
- Store high scores locally.
- Avoid complex physics and external game engines.

Multiplayer, online leaderboards, achievements, and monetization are outside the initial scope.

---

## 11. Success Criteria

The project is considered complete when:

1. The game runs successfully on Android.
2. Player movement works smoothly.
3. Collectibles and obstacles behave correctly.
4. Collision detection works reliably.
5. Scores and lives update correctly.
6. Pause and restart work correctly.
7. High scores persist after restarting the application.
8. The game remains responsive during gameplay.

---

**Document Version:** 1.0  
**Status:** Initial Design  
**Last Updated:** 2026-12-16