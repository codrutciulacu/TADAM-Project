package com.codrut.tadam.routes

import com.codrut.tadam.model.MoodEntry
import com.codrut.tadam.model.SaveMoodRequest
import com.codrut.tadam.store.DataStore
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.wellnessRoutes() {
    route("/api/wellness/mood") {
        get("/today") {
            val mood = DataStore.todayMood
            if (mood != null) call.respond(mood)
            else call.respond(HttpStatusCode.NoContent)
        }

        post {
            val req = call.receive<SaveMoodRequest>()
            val entry = MoodEntry(
                id = DataStore.newId(),
                dateMs = System.currentTimeMillis(),
                mood = req.mood,
            )
            DataStore.todayMood = entry
            call.respond(HttpStatusCode.Created, entry)
        }
    }
}
