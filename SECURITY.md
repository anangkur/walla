# Security Policy

## Supported versions

Only the latest commit on `master` is supported. There are no maintained release branches.

## Reporting a vulnerability

Please do **not** open a public issue for security problems.

Report vulnerabilities privately through GitHub's
[private vulnerability reporting](https://github.com/anangkur/walla/security/advisories/new)
(Security → Advisories → "Report a vulnerability"), or by email to
<anangk97@gmail.com> if you cannot use GitHub.

Include:

- the affected version or commit,
- a description of the issue and its impact,
- reproduction steps or a proof of concept,
- any suggested fix.

We will acknowledge the report, investigate, and tell you when a fix ships. Please give us a
reasonable window to release a fix before public disclosure.

## Threat model

Walla is an offline-first Android client that talks to one external service, the
[Unsplash](https://unsplash.com) REST API. The assets in scope are:

| Asset | Where it lives | Notes |
|---|---|---|
| Unsplash access key | `apikey.properties` → `BuildConfig` at build time | A client-side API key is inherently extractable from an APK; it identifies the app to Unsplash, it is not a user credential. |
| Saved wallpapers and favourites | Room database in app-private storage | Deleted when the app is uninstalled or its data is cleared. |
| Downloaded wallpaper images | App-private cache and external files written by the app | Only images the user explicitly saves. |
| Device wallpaper | System wallpaper service | Written only by an explicit user action. |

Out of scope / by design:

- There is no account system, no server-side component, and no user data uploaded beyond the
  search keywords and photo IDs sent to Unsplash.
- There is no certificate pinning; traffic uses HTTPS via OkHttp with Android's system trust store
  (`android:usesCleartextTraffic="false"`).

## Handling secrets in this repository

- Never commit an Unsplash key, keystore, Play signing export (`*.pepk`), or `keystore.properties`.
  They are covered by `.gitignore`; use `apikey.properties.example` as the template.
- If you find a credential committed to the repository, report it privately as above. Do not open a
  pull request that contains the value.

## Dependency security

Dependabot is configured (`.github/dependabot.yml`) to raise weekly Gradle dependency updates. CI
runs lint, unit tests, and a release build on every pull request.
