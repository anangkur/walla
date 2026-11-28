# Walla — Technical Specification

**Status:** Active · **Module:** `Walla` (Android) · **Updated:** See git history

This document is the authoritative technical reference for the Walla codebase. It describes the architecture, technical standards, design patterns, and the full set of languages, frameworks, and third-party libraries used. AI agents should read **AGENTS.md** first, then use this spec to reason about any change.

---

## 1. Overview

Walla is a production Android wallpaper application. It lets users discover wallpapers from **Unsplash** (via the official REST API), preview them, save favorites, and apply them to their device's home or lock screen. The app follows a **multi-module Clean Architecture** with a unidirectional dependency graph: feature layers depend on `domain` abstractions, and concrete data implementations live in dedicated `data`/`driver` modules.

## 2. Module Architecture

The project is split into discrete Gradle modules to enforce boundaries and improve build isolation.

| Module | Responsibility |
|--------|----------------|
| `:app` | Android application entry point (`MainActivity`, `WallaApplication`), top-level mappers, shared utility classes, custom views. |
| `:features:home` | Home screen — curated collections, suggestions, favorites collection. |
| `:features:search` | Unsplash search by keyword. |
| `:features:saved` | Local saved/favorite wallpapers. |
| `:features:preview` | Full-screen wallpaper preview and **apply** action. |
| `:features:collection` | Collection browsing. |
| `:domain` | Pure Kotlin business layer — domain models (`Wallpaper`, `Collection`) + `Repository` interface. No Android dependencies. |
| `:data` | Data layer facade; exposes `Repository` to domain and selects concrete sources (local/remote). |
| `:data:remote` | Remote data source implementation + mappers (DTO → domain model). |
| `:data:local` | Local data source implementation + mappers. |
| `:driver:rest` | Unsplash REST client (Retrofit service), response DTOs, base/pagination types. |
| `:driver:localdb` | Room database, DAOs, and database entities. |
| `:driver:config` | SharedPreferences-backed configuration store. |
| `:injection` | Manual Dependency Injection wiring (`Injector`) that assembles the object graph. |
| `:navigator` | Navigation extension helpers for wiring screens together. |

### Dependency Rule

```
features/*  ──▶  domain     ◀──  data ──▶ driver/*
app ────────────────────────────▶  (wires everything via :injection + :navigator)
```

- **`domain` never imports Android SDK or any framework** — it holds models + repository interfaces only.
- **`data` implements `domain`'s `Repository`** and delegates to `driver` modules for concrete IO (network/db).
- **Features depend only on `domain` abstractions**, never on concrete data implementations, keeping the UI independent of the data source.
- **`:injection` is the composition root** — it depends on all modules and assembles the graph.

## 3. Design Patterns

| Pattern | Where | Notes |
|---------|-------|-------|
| **MVVM** (Model-View-ViewModel) | `features/*/ViewModel` + XML fragments | `HomeViewModel`, etc. expose `LiveData` consumed by fragments. |
| **Repository pattern** | `domain/repository/Repository.kt`, `data/Repository.kt` | Domain defines the interface; data provides `RemoteRepository` + `LocalRepository` implementations and a `RepositoryFactory`. |
| **Manual DI / Composition Root** | `:injection`, `ViewModelFactory` | Object graph assembled by hand in `Injector`; each feature ships its own `ViewModelFactory` wired in `di/`. No annotation processor. |
| **DTO / Mapper pattern** | `data:remote/mapper`, `data:local/mapper`, `:mapper` | Maps remote/local DTOs to domain models and back. |
| **Service (REST)** | `driver/rest/service/UnsplashService.kt` | Retrofit interface describing Unsplash endpoints. |
| **Singleton / Application container** | `WallaApplication` | Application-level graph holders. |
| **Observer (LiveData)** | ViewModels → Fragments | UI observes reactive state. |
| **ViewBinding** | All XML screens | `viewBinding { enabled = true }` project-wide; no `findViewById`. |

## 4. Language & Framework Configuration

- **Language:** Kotlin `2.4.21`.
- **Android Gradle:** AGP `9.5.2` on Gradle `9.9.2`.
- **SDK levels:** `minSdk 24`, `compileSdk 37`, `targetSdk 37`.
- **JVM target:** Java 17 (`VERSION_17`).
- **ViewBinding:** enabled across all modules.
- **UI paradigm:** XML layouts + fragments (`androidx.fragment` 1.9.1). *No Jetpack Compose.*
- **Reactive state:** LiveData + ViewModel.
- **Build convention:** dependency catalogs are centralized in `buildSrc/src/main/java/Depedencies.kt` (note the historical typo in the filename) exposing `Config` and `Deps` object constants used across modules.

## 5. Third-Party Libraries

### Networking
| Library | Version | Purpose |
|---------|---------|---------|
| Retrofit | 3.0.0 | REST client for the Unsplash API. |
| OkHttp | 5.5.1 | HTTP engine + `logging-interceptor`. |
| converter-gson | 3.0.0 | JSON (de)serialization for Retrofit. |

### Persistence
| Library | Version | Purpose |
|---------|---------|---------|
| Room (`room-ktx`, `room-compiler` via KSP) | 2.8.5 | Local database for saved wallpapers/collections. |
| SharedPreferences (AndroidX) | — | Cache timestamps and app config (`driver/config`). |

### Image Loading
| Library | Version | Purpose |
|---------|---------|---------|
| Glide | 5.0.10 | Remote image loading, caching, and display. |

### UI / AndroidX
| Library | Version | Purpose |
|---------|---------|---------|
| appcompat | 1.8.0 | Backward-compatible support. |
| material | 1.14.0 | Material components. |
| constraintlayout | 2.2.2 | Constraint layout for screens. |
| recyclerview | 1.4.0 | Lists/grids. |
| lifecycle (runtime-ktx / viewmodel-ktx / livedata-ktx) | 2.11.1 | ViewModel + LiveData. |
| swipe refresh | 1.2.0 | Pull-to-refresh. |
| cardview | 1.0.0 | Cards. |
| fragment | 1.9.1 | Fragment UI. |
| Material-Loading-Button (`com.github.anangkur:Material-Loading-Button`) | 0.0.1 | Button with loading state. |

### DI

No DI framework and no DI annotations. `:injection`'s `Injector` builds the graph explicitly.

### Testing
| Library | Version | Purpose |
|---------|---------|---------|
| junit | 4.13.2 | JVM unit tests (`app/src/test`). |

### Build Tooling
| Tool | Version | Purpose |
|------|---------|---------|
| Gradle | 9.9.2 | Build system (wrapper pins the distribution hash). |
| Android Gradle Plugin | 9.5.2 | Android build, built-in Kotlin support. |
| KSP | 2.3.14 | Room annotation processing. |
| modulegraph (`dev.iurysouza.modulegraph`) | 0.15.0 | Auto-generates the Module Graph section of README from actual dependencies. |

## 6. Data Sources

| Source | Module | Description |
|--------|--------|-------------|
| **Unsplash REST API** | `:driver:rest` | Search, collections, and wallpaper metadata via `UnsplashService`. |
| **Room local DB** | `:driver:localdb` | Persists saved wallpapers and favorite collections (`AppDatabase`, `AppDao`). |
| **SharedPreferences** | `:driver:config` | Stores app-level configuration (e.g., API key, user prefs). |

## 7. Testing Strategy

- **Unit tests** (`app/src/test/`) run on the JVM with JUnit 4.13.2 for pure logic: validation
  helpers today; add mappers and ViewModels as they grow tests.
- **Instrumented tests:** none yet — `androidTest/` does not exist. Add AndroidX Test dependencies
  with the first instrumentation test.
- **CI** (`.github/workflows/ci.yml`) runs `lint`, `testDebugUnitTest` and `assembleRelease` on push
  to `master` and on every pull request.

> Note: many `-ku` family apps use Mockito/Mockito-Kotlin for ViewModel tests; Walla's test surface is
> currently JUnit only. Extend tests when adding business logic.

## 8. Conventions & Standards

- **Kotlin official code style** (`kotlin.code.style=official`).
- **Package root:** `com.anangkur.wallpaper`.
- **Modulegraph keeps the README module diagram honest** — regenerate it if you change module dependencies (`./gradlew modulegraph`).
- **No direct pushes to `master`:** feature branch → PR → review → merge, enforced by process discipline.
- **Unsplash API key** must not be committed in public source — supply via config.

## 9. Build Commands

```bash
./gradlew :app:assembleDebug      # build debug APK
./gradlew :app:installDebug       # install to device
./gradlew :app:assembleRelease    # build release APK (requires UNSPLASH_ACCESS_KEY)
./gradlew testDebugUnitTest       # run unit tests
./gradlew lint                    # Android lint, fails on errors
./gradlew modulegraph             # regenerate README module graph
```

## 10. Related Documents

- [../README.md](../../README.md) — project overview, screenshots, license.
- [../AGENTS.md](../../AGENTS.md) — mandatory agent onboarding.
