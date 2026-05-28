package com.codrut.tadam.routes

import io.ktor.server.application.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    routing {
        userRoutes()
        dayPlanRoutes()
        familyRoutes()
        memoryBookRoutes()
        journalRoutes()
        wellnessRoutes()
    }
}
