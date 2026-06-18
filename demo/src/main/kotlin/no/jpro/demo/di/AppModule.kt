package no.jpro.demo.di

import no.jpro.demo.repository.TaskRepository
import no.jpro.demo.service.TaskService
import org.koin.dsl.module

// The entire object graph, on one screen.
// `get()` resolves a dependency explicitly — no classpath scanning,
// no @Component discovery. Ctrl+Click any of these to its definition.
val appModule = module {
    single { TaskRepository() }
    single { TaskService(get()) }
}
