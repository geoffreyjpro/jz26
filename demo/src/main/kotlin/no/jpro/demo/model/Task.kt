package no.jpro.demo.model

import kotlinx.serialization.Serializable

// Plain data classes — serialization is explicit via @Serializable,
// not magic reflection at runtime.
@Serializable
data class Task(
    val id: Int = 0,
    val title: String,
    val done: Boolean = false,
)

@Serializable
data class NewTask(
    val title: String,
)
