package com.example.gamesnight

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform