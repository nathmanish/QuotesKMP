package com.mn.quoteskmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform