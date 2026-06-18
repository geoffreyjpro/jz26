package no.jpro.demo.repository

import no.jpro.demo.db.DatabaseFactory.dbQuery
import no.jpro.demo.db.Tasks
import no.jpro.demo.model.NewTask
import no.jpro.demo.model.Task
import org.jetbrains.exposed.v1.core.ResultRow
import org.jetbrains.exposed.v1.jdbc.deleteWhere
import org.jetbrains.exposed.v1.jdbc.insert
import org.jetbrains.exposed.v1.jdbc.selectAll

class TaskRepository {

    suspend fun all(): List<Task> = dbQuery {
        Tasks.selectAll().map(::toTask)
    }

    suspend fun add(new: NewTask): Task = dbQuery {
        val newId = Tasks.insert {
            it[title] = new.title
        } get Tasks.id
        Task(id = newId, title = new.title, done = false)
    }

    suspend fun delete(id: Int): Boolean = dbQuery {
        Tasks.deleteWhere { Tasks.id eq id } > 0
    }

    private fun toTask(row: ResultRow): Task =
        Task(
            id = row[Tasks.id],
            title = row[Tasks.title],
            done = row[Tasks.done],
        )
}
