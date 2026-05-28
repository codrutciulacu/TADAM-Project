# TADAM — Senior Wellness Companion

A warm, accessible Android app designed for elderly users. TADAM helps seniors manage their daily routine, stay connected with family, capture memories and journal entries, and quickly access help when needed — all through a large-text, pastel-coloured interface.

## Features

| Screen | What it does |
|--------|-------------|
| **Home** | Greeting with the user's name, today's date, and quick-access tiles to every feature |
| **My Day** | Time-ordered list of daily activities (medications, meals, walks, calls) |
| **Family** | Contacts list with one-tap phone dialling |
| **Memory Book** | Photo album grid — Family, Wedding, Pets, Holidays |
| **Journal** | List of voice or typed notes, newest first |
| **Journal Capture** | Choose to speak (speech-to-text) or type a new note; note is saved and played back |
| **Wellness** | Mood check-in with four emoji tiles; today's selection is persisted |
| **Help** | Emergency shortcuts — Call Family, Call Emergency (112), Find Lost Item, Need Help Now |

## Architecture

TADAM follows a **layered MVVM + offline-first** architecture. The diagram below shows how every layer connects.

```mermaid
graph TD
    subgraph "UI Layer"
        SC["Composable Screens"]
        VM["ViewModels\n(StateFlow<UiState>)"]
    end

    subgraph "Domain Layer"
        RI["Repository Interfaces"]
        DM["Domain Models\n(User, JournalNote, …)"]
    end

    subgraph "Data Layer"
        HR["HTTP Repositories\n(offline-first)"]
        API["Retrofit / TadamApiService"]
        DB[("Room Database\ntadam.db")]
    end

    subgraph "Backend"
        KT["Ktor Server\n(port 8080)"]
        DS["In-Memory DataStore"]
    end

    SC -->|"collect\nasState()"| VM
    VM -->|"calls"| RI
    RI -->|"implemented by"| HR
    HR -->|"reads / writes"| DB
    HR -->|"HTTP calls"| API
    API -->|"REST JSON"| KT
    KT -->|"read / write"| DS
```

### Offline-First Data Flow

Every `Flow`-returning repository method follows the same cache-first pattern:

```mermaid
sequenceDiagram
    participant VM   as ViewModel
    participant Repo as HTTP Repository
    participant DB   as Room Database
    participant NET  as Ktor Backend

    VM->>Repo: collect getNotes()
    Note over Repo: channelFlow launches two jobs concurrently

    Repo->>DB: getAll() — subscribe to cached rows
    DB-->>VM: emit cached list (instant, even offline)

    Repo->>NET: GET /api/journal/notes
    alt network available
        NET-->>Repo: fresh JSON
        Repo->>DB: deleteAll() + upsertAll()
        DB-->>VM: emit updated list (Room Flow re-fires)
    else network unavailable
        Note over Repo: runCatching swallows error
        Note over VM: cached data remains visible
    end
```

Write operations (save note, select mood, add plan item) are **optimistic**: the change is written to Room immediately so the UI updates instantly, then synced to the backend in the background.

### Screen Navigation

```mermaid
flowchart LR
    Home --> MyDay
    Home --> Family
    Home --> MemoryBook
    Home --> Journal
    Home --> Wellness
    Home --> Help
    Journal -- "+ New Note" --> JournalCapture
    JournalCapture -- "Done / Save" --> Journal
```

### Package Structure

```
app/src/main/java/com/codrut/personal/finalprojecttadam/
│
├── data/
│   ├── model/              # Pure Kotlin domain models + ColorToken enum
│   ├── repository/         # Repository interfaces (UserRepository, JournalRepository, …)
│   │   └── http/           # Retrofit-backed implementations (offline-first channelFlow)
│   ├── local/
│   │   ├── entity/         # Room @Entity classes + toDomain() / toEntity() extensions
│   │   └── dao/            # Room DAOs (@Upsert, Flow-returning queries)
│   └── remote/             # Retrofit service interface + DTO classes
│
├── ui/
│   ├── screens/            # One Composable per screen
│   ├── viewmodel/          # One ViewModel per screen (StateFlow<UiState>)
│   ├── components/         # Shared composables (PastelCard, ScreenHeader, …)
│   └── theme/              # Colour palette + ColorToken → Compose Color mapping
│
├── AppDependencies.kt      # Manual DI: wires Retrofit API + Room DAOs into repositories
└── TadamApplication.kt     # Application subclass — builds Room DB, calls AppDependencies.init()

backend/src/main/kotlin/com/codrut/tadam/
├── Application.kt          # Ktor entry point (port 8080)
├── model/Models.kt         # Serializable request/response DTOs
├── store/DataStore.kt      # Thread-safe in-memory store (CopyOnWriteArrayList)
└── routes/                 # One file per domain (UserRoutes, JournalRoutes, …)
```

---

## Tech Stack

### Android App

| Concern | Library |
|---------|---------|
| UI | Jetpack Compose + Material 3 |
| Architecture | ViewModel + StateFlow (MVVM) |
| Local persistence | Room 2.6.1 (KSP code-gen) |
| Networking | Retrofit 2.11 + Gson + OkHttp logging |
| Async | Kotlin Coroutines + Flow |
| DI | Manual (`AppDependencies` singleton) |

### Backend

| Concern | Library |
|---------|---------|
| HTTP server | Ktor 2.3.12 (Netty engine) |
| Serialisation | kotlinx.serialization |
| Storage | In-memory (`CopyOnWriteArrayList`) |

## REST API Reference

Base URL: `http://localhost:8080`

| Method | Endpoint | Body | Description |
|--------|----------|------|-------------|
| `GET` | `/api/user` | — | Fetch user profile |
| `GET` | `/api/day-plan` | — | List today's plan items |
| `POST` | `/api/day-plan` | `{time, emoji, title, color}` | Add a plan item |
| `DELETE` | `/api/day-plan/{id}` | — | Remove a plan item |
| `GET` | `/api/family` | — | List family members |
| `GET` | `/api/albums` | — | List memory book albums |
| `GET` | `/api/journal/notes` | — | List notes (newest first) |
| `POST` | `/api/journal/notes` | `{body, color}` | Create a note |
| `DELETE` | `/api/journal/notes/{id}` | — | Delete a note |
| `GET` | `/api/wellness/mood/today` | — | Today's mood (204 if none) |
| `POST` | `/api/wellness/mood` | `{mood}` | Save mood (`Good`/`Okay`/`Worried`/`Tired`) |

The `color` field is always the `ColorToken` enum name as a string: `Peach`, `Rose`, `Lavender`, `Mint`, `Butter`, `Sky`, `Coral`, or `SoftWhite`.

---

32 unit tests across 5 test classes — all run on the JVM (no emulator needed):

| Class | Tests | Coverage |
|-------|-------|---------|
| `HomeViewModelTest` | 3 | User name exposed, todayLabel, reactive updates |
| `JournalViewModelTest` | 4 | Empty list, data loaded, live updates, ordering |
| `JournalCaptureViewModelTest` | 6 | All state transitions, note persisted, blank-text guard |
| `WellnessViewModelTest` | 5 | Initial state, mood selection, saved flag, persistence |
| `DtoMappingTest` | 13 | Color/mood parsing, unknown-value fallbacks, roundtrips |
