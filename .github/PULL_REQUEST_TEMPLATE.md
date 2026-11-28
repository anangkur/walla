## What changed

<!-- One or two sentences. Link the issue this closes, if any. -->

Closes #

## Type

- [ ] feat — new user-facing capability
- [ ] fix — bug fix
- [ ] docs — documentation only
- [ ] refactor — no behaviour change
- [ ] build / ci — tooling, dependencies, workflows
- [ ] test — tests only

## How it was verified

<!-- Commands run and their result. Device/emulator if the change is visual. -->

```bash
./gradlew lint
./gradlew testDebugUnitTest
```

## Checklist

- [ ] Scoped to one concern; no unrelated edits.
- [ ] `./gradlew lint` reports no errors.
- [ ] `./gradlew testDebugUnitTest` passes, and new logic has a test.
- [ ] Debug build works from a clean clone without `apikey.properties`.
- [ ] No secrets, keystores, or signing files committed.
- [ ] Module boundaries respected (features use `domain` abstractions; wiring lives in `:injection`).
- [ ] Docs updated when behaviour, configuration, or structure changed.

## Screenshots

<!-- For UI changes: before/after. Delete otherwise. -->
