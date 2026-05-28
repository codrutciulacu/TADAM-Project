package com.codrut.tadam.routes

import com.codrut.tadam.model.CreateNoteRequest
import com.codrut.tadam.model.JournalNote
import com.codrut.tadam.store.DataStore
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.journalRoutes() {
    route("/api/journal/notes") {
        get {
            call.respond(DataStore.journalNotes.sortedByDescending { it.timestampMs })
        }

        post {
            val req = call.receive<CreateNoteRequest>()
            val note = JournalNote(
                id = DataStore.newId(),
                timestampMs = System.currentTimeMillis(),
                body = req.body,
                color = req.color,
            )
            DataStore.journalNotes.add(0, note)
            call.respond(HttpStatusCode.Created, note)
        }

        delete("/{id}") {
            val id = call.parameters["id"] ?: return@delete call.respond(HttpStatusCode.BadRequest)
            val removed = DataStore.journalNotes.removeIf { it.id == id }
            if (removed) call.respond(HttpStatusCode.NoContent)
            else call.respond(HttpStatusCode.NotFound)
        }
    }
}
