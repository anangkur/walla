# Contributing to Walla

Thanks for taking the time to contribute. This project is a multi-module Android app written in
Kotlin, and it follows a small set of conventions so changes stay easy to review.

## Ways to contribute

- **Report a bug** — open an issue with the bug report template. Include device model, Android
  version, and the exact steps that reproduce the problem.
- **Request a feature** — open an issue with the feature request template. Describe the user
  problem before the proposed solution.
- **Send a pull request** — bug fixes, documentation fixes, and small features are always welcome.

## Before you start

- Read [AGENTS.md](AGENTS.md) for the module boundaries (they are enforced by review, not by the
  compiler) and [docs/engineering/technical-spec.md](docs/engineering/technical-spec.md) for the
  architecture.
- For anything larger than a small fix, open an issue first so the design can be agreed before you
  spend time on code.
- Never commit credentials. API keys go in `apikey.properties`, which is gitignored.

## Development setup

Prerequisites:

| Requirement | Version |
|---|---|
| JDK | 17 |
| Android SDK | Platform 37, build tools installed via Android Studio |
| Android Studio | Latest stable |
| Unsplash API key | Free, from <https://unsplash.com/developers> |

```bash
git clone https://github.com/anangkur/walla.git
cd walla
cp apikey.properties.example apikey.properties   # then fill in your Unsplash access key
./gradlew :app:assembleDebug
./gradlew :app:installDebug                     # with a device or emulator attached
```

`apikey.properties` is gitignored. Debug builds succeed with empty values (the app simply cannot
reach Unsplash); release builds require `UNSPLASH_ACCESS_KEY` and fail fast with a message when it
is missing.

## Branching model

This repository uses a trunk-based model:

1. `master` is always buildable.
2. Branch from `master` with a short-lived branch named by type, for example
   `feature/save-collections`, `fix/crash-on-rotate`, `docs/readme-setup`, `chore/bump-room`.
3. Keep the branch small and rebase on `master` when it moves.
4. Open a pull request against `master`; do not push directly to `master`.

## Commit messages

Commits follow [Conventional Commits](https://www.conventionalcommits.org/):

```
<type>(<optional scope>): <subject>
```

Common types: `feat`, `fix`, `docs`, `refactor`, `test`, `build`, `ci`, `chore`. Examples from this
repository's history:

```
feat(home): add pull-to-refresh for collections
fix(preview): release bitmap after applying wallpaper
build: upgrade Gradle wrapper to 9.9.2
```

Keep the subject in the imperative mood and under ~72 characters. Put the reason for the change in
the body when it is not obvious.

## Pull request checklist

- [ ] The change is scoped to one concern and the diff contains no unrelated edits.
- [ ] `./gradlew lint` reports no errors.
- [ ] `./gradlew testDebugUnitTest` passes.
- [ ] `./gradlew :app:assembleDebug` succeeds from a clean clone (no `apikey.properties` needed).
- [ ] New logic has a unit test under `app/src/test/` (or the module that owns the logic).
- [ ] Public documentation was updated if behaviour, configuration, or module structure changed.
- [ ] No secrets, keystores, or signing files are added. See [SECURITY.md](SECURITY.md).
- [ ] Module boundaries still hold: features depend on `domain` abstractions only, concrete data
      access stays in `data`/`driver`, and new wiring is registered in `:injection`.

## Style

- Kotlin official code style (`kotlin.code.style=official` in `gradle.properties`).
- ViewBinding only — no `findViewById` and no synthetic accessors in new code.
- Manual dependency injection — register new dependencies in `:injection` or the feature's
  `ViewModelFactory`; do not add a DI framework without prior discussion in an issue.

## Review process

- A maintainer reviews every pull request; expect comments about scope, tests, and module
  placement.
- CI must be green before merge. The workflow runs lint, unit tests, and a release build.
- Pull requests are squash-merged with a Conventional Commit subject.

## License

By contributing you agree that your contributions are licensed under the MIT License, as described
in [LICENSE](LICENSE).
