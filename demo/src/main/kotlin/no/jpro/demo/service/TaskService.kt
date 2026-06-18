package no.jpro.demo.service

import no.jpro.demo.model.NewTask
import no.jpro.demo.model.Task
import no.jpro.demo.repository.TaskRepository

// The dependency arrives through the constructor.
// Ctrl+Click `repo` and you land on the real class — no proxy in between.
class TaskService(private val repo: TaskRepository) {

    suspend fun list(): List<Task> = repo.all()

    suspend fun create(new: NewTask): Task = repo.add(new)

    suspend fun remove(id: Int): Boolean = repo.delete(id)
}
