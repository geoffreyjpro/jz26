# Zero-Magic Tasks API — Ktor + Koin + Exposed

The live-demo project for *No More Magic* (JavaZone 2026). A small `/tasks` REST API
built on a 100% Kotlin-native stack, where every wire is visible and Ctrl+Clickable.

## Stack (June 2026)

| Piece | Library | Version |
|-------|---------|---------|
| Language | Kotlin | 2.4.0 |
| Routing | Ktor | 3.5.0 |
| DI | Koin | 4.1.1 |
| Persistence | Exposed | 1.3.0 |
| Database | H2 (in-memory) | 2.4.240 |

## Run

```bash
./gradlew run
```

Server starts on http://localhost:8080.

## Try it

```bash
# List (empty at first)
curl localhost:8080/tasks

# Create
curl -X POST localhost:8080/tasks \
  -H "Content-Type: application/json" \
  -d '{"title":"Leave the black box behind"}'

# List again
curl localhost:8080/tasks

# Delete
curl -X DELETE localhost:8080/tasks/1 -i
```

## How it's wired (top to bottom)

```
Application.kt        install(Koin) + install(ContentNegotiation), start DB, mount routes
  routes/TaskRoutes   the API as a tree:  GET/POST /tasks, DELETE /tasks/{id}
  di/AppModule        the whole object graph in 2 lines
  service/TaskService constructor injection — Ctrl+Click lands on the real class
  repository/TaskRepo Exposed DSL queries inside explicit transactions
  db/Tasks            the schema, as typed Kotlin properties
  db/DatabaseFactory  connection + dbQuery { } transaction helper
  model/Task          @Serializable data classes
```

## The two money moments

1. **Ctrl+Click test** — from `service.list()` in `TaskRoutes`, jump to `TaskService`,
   then to `TaskRepository`. No proxy, no generated class — just your code.
2. **Compile-time safety** — rename `Tasks.title` to `Tasks.name` and *don't* fix the
   usages. The build goes red in `TaskRepository`. A schema change broke the build,
   not production.
