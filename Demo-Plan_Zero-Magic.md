# Demo Plan — The "Zero-Magic" Live Build

**JavaZone 2026 · Section 5 · ~10 minutes · type-most-of-it-live**

You build a small `/tasks` REST API live on Ktor + Koin + Exposed. The point isn't the
app — it's that the audience can *see* every wire. Two moments land the thesis: the
**Ctrl+Click test** and a **compile-time break**.

Full reference project: `demo/` (folder next to this file). It builds and runs as-is —
that's your safety net. The plan below is how you get there live.

---

## Golden rule

10 minutes of typing from a blank screen is a coin flip. So **pre-stage the boring parts**
and type the *interesting* parts live. Everything you skip typing is already in `demo/`.

### Pre-staged before you hit the stage (already compiling, server boots)

- `build.gradle.kts`, `settings.gradle.kts`, `gradle.properties`, `logback.xml`
- `model/Task.kt` — the `@Serializable` data classes
- `Application.kt` reduced to a **booting skeleton**: `embeddedServer(...) { }` with an
  empty `module()` and a single `get("/")` that returns `"ok"`. Server runs, port 8080 responds.

> Why pre-stage Gradle? A cold dependency resolve or a Gradle daemon hiccup is the #1 way
> live demos die. Have it resolved, imported, and a successful run in your terminal history.

### Typed live (the 6 files that tell the story)

`db/Tasks.kt` → `db/DatabaseFactory.kt` → `repository/TaskRepository.kt` →
`service/TaskService.kt` → `di/AppModule.kt` → `routes/TaskRoutes.kt`, then wire 3 lines
into `Application.module()`.

---

## Run of show (10 min)

### 0:00 — Set the frame (30s)
"I'm going to build a tiny API live. Watch how little is hidden. No annotations scanning
the classpath, no proxies — when something is here, it's because I typed it."
Screen: IDE with the booting skeleton, terminal showing `curl localhost:8080/` → `ok`.

### 0:30 — The schema as Kotlin (1 min) — `db/Tasks.kt`
Type the `Tasks` table. Say it out loud: "Columns are typed properties. This *is* the schema —
no XML, no entity annotations." Keep it to id / title / done.

### 1:30 — Connection + transaction helper (1 min) — `db/DatabaseFactory.kt`
Type `init()` (H2 in-memory + `SchemaUtils.create`) and the `dbQuery { }` helper.
Land the line: "**This** is my transaction boundary — a block I can see. Not a
`@Transactional` annotation I have to trust."

### 2:30 — Repository (2 min) — `repository/TaskRepository.kt`
Type `all()`, `add()`, `delete()`. Point at `selectAll()`, `insert { }`, `deleteWhere { }`:
"This is SQL that looks like Kotlin, checked by the compiler." (If short on time, type
`all()` and `add()`, paste `delete()`.)

### 4:30 — Service + Koin module (1.5 min) — `service/TaskService.kt` + `di/AppModule.kt`
Type the one-line-each service, then the module:
```kotlin
val appModule = module {
    single { TaskRepository() }
    single { TaskService(get()) }
}
```
"The entire object graph, on one screen. `get()` is an explicit lookup — not a scan that
*hopes* to find a bean."

### 6:00 — Routes + wire it up (2 min) — `routes/TaskRoutes.kt` + `Application.module()`
Type the `routing { route("/tasks") { get/post/delete } }` tree and `val service by inject()`.
Then add the 3 lines to `module()`: `install(Koin){…}`, `install(ContentNegotiation){ json() }`,
`taskRoutes()`. "The whole API is a tree I can read top to bottom."

### 8:00 — Run it (1 min)
`./gradlew run`, then live `curl`:
```bash
curl -X POST localhost:8080/tasks -H "Content-Type: application/json" -d '{"title":"Leave the black box behind"}'
curl localhost:8080/tasks
```
Show the JSON come back. (Have these curls saved/aliased — don't type them blind.)

### 9:00 — The two money moments (1 min)
1. **Ctrl+Click test:** in `TaskRoutes`, Ctrl+Click `service.list()` → `TaskService` →
   Ctrl+Click `repo` → `TaskRepository`. "No proxy. No generated class. Just my code. Try
   that through a Spring AOP proxy."
2. **Compile-time break:** rename `Tasks.title` → `Tasks.name`, *don't* fix usages. Show
   `TaskRepository` go red / `./gradlew build` fail. "A schema change broke the **build** —
   not production at 2am." Then `Cmd+Z` back to green.

### 10:00 — Cut back to slides (slide 22, "Zero magic.")

---

## Fallback ladder (when the demo gods are unkind)

1. **Typo / red squiggle you can't fix fast** → `git checkout .` to the last good tag, keep talking.
2. **Gradle won't run** → switch to the pre-built `demo/` already running in a second
   terminal; do the curls + Ctrl+Click there.
3. **Total wipeout** → flip to slide 21 ("The plan.") and narrate the finished code in the
   editor. No live typing required; you still land both money moments by *reading* the code.

### Git checkpoints to tag beforehand
```
v0-skeleton     # boots, GET / returns ok          (your starting point on stage)
v1-persistence  # Tasks + DatabaseFactory
v2-repo-service # repository + service + Koin module
v3-routes       # routes wired, API works end to end   == demo/ as shipped
```
If a stage goes wrong, `git checkout v{n}` and carry on from the next stage.

---

## Pre-flight checklist (do this in the speaker room)

- [ ] `./gradlew run` succeeds once; dependencies fully resolved (no cold download on stage).
- [ ] Port 8080 free; second terminal ready with the pre-built app.
- [ ] Curl commands saved as shell aliases or in a scratch file to paste.
- [ ] Font size cranked (editor + terminal); dark/light theme that projects well.
- [ ] IDE inlay hints / AI autocomplete **off** (no surprise suggestions mid-type).
- [ ] All four git tags created; working tree clean.
- [ ] `Tasks.title` → `Tasks.name` rename rehearsed and reverted (know the exact keystrokes).
- [ ] Wi-Fi independent: H2 is in-memory, no external DB needed.

---

## Talking points to weave in (tie back to the thesis)

- On `install(...)`: "Every feature is active because there's a visible line for it."
- On `dbQuery { }`: "The transaction is a block, not an annotation on a method that might
  get bypassed by a self-call."
- On `module { }`: "Convention over Configuration becomes Explicit over Implicit."
- On the compile break: "The compiler is your migration check for the query layer."
- Closing: "Nothing here is hidden. You — the developer — are in control."
