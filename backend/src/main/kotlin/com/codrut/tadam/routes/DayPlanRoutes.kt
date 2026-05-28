package com.codrut.tadam.routes

import com.codrut.tadam.model.AddDayPlanItemRequest
import com.codrut.tadam.model.DayPlanItem
import com.codrut.tadam.store.DataStore
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.dayPlanRoutes() {
    route("/api/day-plan") {
        get {
            call.respond(DataStore.dayPlan)
        }

        post {
            val req = call.receive<AddDayPlanItemRequest>()
            val item = DayPlanItem(
                id = DataStore.newId(),
                time = req.time,
                emoji = req.emoji,
                title = req.title,
                color = req.color,
            )
            DataStore.dayPlan.add(item)
            call.respond(HttpStatusCode.Created, item)
        }

        delete("/{id}") {
            val id = call.parameters["id"] ?: return@delete call.respond(HttpStatusCode.BadRequest)
            val removed = DataStore.dayPlan.removeIf { it.id == id }
            if (removed) call.respond(HttpStatusCode.NoContent)
            else call.respond(HttpStatusCode.NotFound)
        }
    }
}
