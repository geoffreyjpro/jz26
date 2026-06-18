package no.jpro.demo.db

import org.jetbrains.exposed.v1.core.Table

// The schema is Kotlin code. Columns are typed properties —
// rename one and every usage fails to compile, not at 2am in prod.
object Tasks : Table("tasks") {
    val id = integer("id").autoIncrement()
    val title = varchar("title", 200)
    val done = bool("done").default(false)

    override val primaryKey = PrimaryKey(id)
}
