package no.jpro.demo.routes

import io.ktor.http.HttpStatusCode
import io.ktor.server.application.Application
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.delete
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.route
import io.ktor.server.routing.routing
import no.jpro.demo.model.NewTask
import no.jpro.demo.service.TaskService
import org.koin.ktor.ext.inject

// The whole API as a tree you can read top to bottom.
fun Application.taskRoutes() {
    val service by inject<TaskService>()

    routing {
        route("/tasks") {
            get {
                call.respond(service.list())
            }
            post {
                val new = call.receive<NewTask>()
                call.respond(HttpStatusCode.Created, service.create(new))
            }
            delete("/{id}") {
                val id = call.parameters["id"]?.toIntOrNull()
                    ?: return@delete call.respond(HttpStatusCode.BadRequest, "id must be a number")
                if (service.remove(id)) {
                    call.respond(HttpStatusCode.NoContent)
                } else {
                    call.respond(HttpStatusCode.NotFound)
                }
            }
        }
    }
}
