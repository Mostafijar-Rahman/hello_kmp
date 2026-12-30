package com.buffel.hellokmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
