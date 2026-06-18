package no.jpro.demo

import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import no.jpro.demo.db.DatabaseFactory
import no.jpro.demo.di.appModule
import no.jpro.demo.routes.taskRoutes
import org.koin.ktor.plugin.Koin
import org.koin.logger.slf4jLogger

fun main() {
    embeddedServer(Netty, port = 8080, host = "0.0.0.0") {
        module()
    }.start(wait = true)
}

// Read the whole app from one function. Nothing is wired behind your back:
// every feature is here because there is a visible `install` line for it.
fun Application.module() {
    install(Koin) {
        slf4jLogger()
        modules(appModule)
    }
    install(ContentNegotiation) {
        json()
    }

    DatabaseFactory.init()
    taskRoutes()
}
