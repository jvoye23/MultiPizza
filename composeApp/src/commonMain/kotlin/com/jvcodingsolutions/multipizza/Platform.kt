package com.jvcodingsolutions.multipizza

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform