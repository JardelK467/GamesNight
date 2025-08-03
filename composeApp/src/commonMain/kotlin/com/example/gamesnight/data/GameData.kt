package com.example.gamesnight.data

data class GameSession(
    val id: String,
    val hostId: String,
    val players: List<String>
)

data class Player(
    val id: String,
    val name: String,
    val status: String
)

data class Role(
    val name: String,
    val description: String,
    val count: Int
)

enum class GameState { LOBBY, SETUP, ASSIGNED, IN_PROGRESS, ENDED }
enum class PlayerStatus { PENDING, APPROVED, ELIMINATED }