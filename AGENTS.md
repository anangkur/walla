# AGENTS.md — Walla

**Mandatory onboarding for any agent working in `walla`.** Read this (and the linked docs) before touching anything.

## What this project is
An open-source Android **wallpaper application** that pulls wallpapers from the Unsplash API, lets users search/browse/collect them, save favorites locally, and apply them as the device home-screen wallpaper (`WallpaperExt.kt` calls `WallpaperManager.setBitmap`). Multi-module **Clean Architecture** (MVVM), Kotlin + XML (ViewBinding).

## Non-negotiable rules
1. **No direct pushes to `master`.** Feature branch → PR → review → merge. `master` is the default branch; CI gates every PR and a maintainer reviews before merge.
2. **Respect module boundaries.** `domain` is pure Kotlin (no Android imports, no frameworks) and exposes repository *interfaces*. Features should depend only on `domain` abstractions — that is the target invariant, not yet the wiring: feature modules currently depend on `:app` (`features/*/build.gradle:8`), which re-exports `domain` and the DI helpers. Concrete `data` + `driver` implementations stay out of features (none import them today). Do not bypass `domain` from a feature.
3. **DI is manual.** Object graph wiring lives in `:injection` (`Injector`) and per-feature `ViewModelFactory` (`di/` packages). Register new dependencies there — do not introduce a DI framework casually without discussion.
4. **ViewBinding only.** All screens use ViewBinding (`viewBinding { enabled = true }`). No `findViewById`, no kotlinx synthetic accessors for new code.
5. **Preserve the Unsplash API key** — never hardcode or commit a real key. Keys are read from `apikey.properties` at the repository root (gitignored; copy `apikey.properties.example`) and reach code as `BuildConfig.UNSPLASH_ACCESS_KEY` / `UNSPLASH_SECRET_KEY` (`app/build.gradle:28-36`); the release build aborts with a clear message when the access key is empty (`app/build.gradle:73-82`). `:driver/config` is not the key store — it holds only `SharedPreferencesConfig`, a cache-timestamp store (`driver/config/.../SharedPreferencesConfig.kt:19-25`).
6. **Don't fabricate credentials or test results.** Never invent an example API key, and never report a build or test result you did not observe.

## Quick commands
```bash
./gradlew :app:assembleDebug   # build debug APK
./gradlew :app:installDebug    # install to device
./gradlew test                 # run unit tests
./gradlew modulegraph          # regenerate README module graph after dep changes
```

## Repo layout
```
:app                  Android entry (MainActivity, WallaApplication, mappers, utils)
:features/*           home | search | saved | preview | collection
:domain               models (Wallpaper, Collection) + Repository interface  ← PURE KOTLIN
:data (+local/remote) data facade: `Repository` + `RepositoryFactory`; repository interfaces in `data/repository/`; implementations in `:data:local` / `:data:remote`
:driver/rest          Unsplash REST service (Retrofit) + DTOs
:driver/localdb       Room db (AppDatabase, AppDao, entities)
:driver/config        SharedPreferences cache-timestamp store
:injection            manual DI composition root (Injector)
:navigator            screen-route helpers
```

## Key files to know
| File | Purpose |
|------|---------|
| `domain/.../model/Wallpaper.kt`, `Collection.kt` | Core domain models. |
| `domain/.../repository/Repository.kt` | The repository contract features consume. |
| `data/.../RepositoryFactory.kt`, `Repository.kt` | Selects local vs remote source. |
| `driver/rest/.../UnsplashService.kt` | All Unsplash API endpoints. |
| `driver/localdb/.../dao/AppDao.kt`, `db/AppDatabase.kt` | Local persistence. |
| `injection/.../Injector.kt` | Composition root wiring the graph. |
| `buildSrc/src/main/java/Depedencies.kt` | Central `Config`/`Versions`/`Deps` constants (note: filename has a typo — keep it). |

## Tech stack at a glance
Kotlin 2.4.21 · AGP 9.5.2 · Gradle 9.9.2 · compileSdk/targetSdk 37, minSdk 24, Java 17 · ViewBinding · Retrofit 3.0.0 + OkHttp 5.5.1 + Gson · Room 2.8.5 (KSP) · Glide 5.0.10 · Lifecycle 2.11.1 · Material Components 1.14.0 · manual DI (plain constructor wiring, no DI framework) · modulegraph 0.15.0.

## Doc map
| Area | Start here |
|---|---|
| Project overview | [README.md](README.md) |
| Architecture & libraries | [docs/engineering/technical-spec.md](docs/engineering/technical-spec.md) |
| Agent rules | AGENTS.md (this file) |

## When in doubt
- **Architecture questions** → `technical-spec.md` §2–3.
- **Which module to put a change in** → follow the dependency rule in `technical-spec.md` §2.
- **Adding a library** → add to `Depedencies.kt` + root `build.gradle`, update spec §5, note in PR.
