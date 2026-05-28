package com.codrut.tadam.routes

import com.codrut.tadam.store.DataStore
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.userRoutes() {
    get("/api/user") {
        call.respond(DataStore.user)
    }
}
