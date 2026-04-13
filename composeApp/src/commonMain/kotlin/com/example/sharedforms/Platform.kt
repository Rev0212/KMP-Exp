package com.example.sharedforms

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform