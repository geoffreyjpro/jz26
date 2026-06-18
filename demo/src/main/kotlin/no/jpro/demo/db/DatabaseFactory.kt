package no.jpro.demo.db

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.jetbrains.exposed.v1.jdbc.Database
import org.jetbrains.exposed.v1.jdbc.SchemaUtils
import org.jetbrains.exposed.v1.jdbc.transactions.transaction

object DatabaseFactory {

    fun init() {
        // In-memory H2 for the demo. DB_CLOSE_DELAY keeps it alive between transactions.
        Database.connect(
            url = "jdbc:h2:mem:tasks;DB_CLOSE_DELAY=-1",
            driver = "org.h2.Driver",
        )
        transaction {
            SchemaUtils.create(Tasks)
        }
    }

    // Explicit transaction boundary, off the event loop.
    // No @Transactional proxy deciding things for you.
    suspend fun <T> dbQuery(block: () -> T): T =
        withContext(Dispatchers.IO) {
            transaction { block() }
        }
}
