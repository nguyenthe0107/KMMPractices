package org.example.my.project

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform