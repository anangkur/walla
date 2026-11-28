# Third-party notices

Walla is MIT licensed (see [LICENSE](LICENSE)). It bundles or depends on the third-party material
listed below. Each entry names the license under which it is used.

## Bundled assets

| Asset | Location | Source | License |
|---|---|---|---|
| Material Design icon vectors (`ic_home`, `ic_search`, `ic_saved`, `ic_photo_black_24dp`, `ic_photo_camera_black_24dp`, `ic_arrow_back_black_24dp`, `ic_refresh`, `ic_problem`, `rect_gradient_black_transparent`) | `app/src/main/res/drawable/` | [Material Design Icons](https://github.com/google/material-design-icons) / Material Components for Android | Apache License 2.0 |
| App icon (`ic_icon.png`, `ic_icon_512.png`) | `app/src/main/res/drawable/` | Original artwork by Setyono Dwi Utomo, commissioned for this project | © Setyono Dwi Utomo, used with permission |
| Documentation screenshots (`home.png`, `search.png`, `preview.png`, `preview-large.png`, `saved.png`) | `images/` | Screenshots of this application; the photographs displayed inside them are served from Unsplash | Unsplash License (see below) |

## Photographs

All wallpaper photographs are loaded at runtime from the [Unsplash](https://unsplash.com) API and
remain the property of their respective photographers. They are not redistributed with this
repository or bundled in the APK. Use of the Unsplash API and its content is governed by the
[Unsplash API Terms](https://unsplash.com/developers) and the
[Unsplash License](https://unsplash.com/license), which permits free use of the photos but does not
grant rights to compile Unsplash photos to replicate a competing service. Screenshots in `images/`
include such photos for illustrative purposes only.

## Runtime and build dependencies

All libraries below are consumed as normal Gradle dependencies; their license texts ship inside
their published artifacts.

| Dependency | Version | License |
|---|---|---|
| AndroidX AppCompat, ConstraintLayout, RecyclerView, CardView, SwipeRefreshLayout, Fragment | 1.8.0 / 2.2.2 / 1.4.0 / 1.0.0 / 1.2.0 / 1.9.1 | Apache License 2.0 |
| AndroidX Lifecycle (runtime-ktx, viewmodel-ktx, livedata-ktx) | 2.11.1 | Apache License 2.0 |
| AndroidX Room (room-ktx, room-compiler) | 2.8.5 | Apache License 2.0 |
| Material Components for Android | 1.14.0 | Apache License 2.0 |
| Glide | 5.0.10 | BSD-3-Clause, MIT, Apache License 2.0 (see upstream notices) |
| Retrofit, converter-gson | 3.0.0 | Apache License 2.0 |
| OkHttp, logging-interceptor | 5.5.1 | Apache License 2.0 |
| Gson | via converter-gson | Apache License 2.0 |
| Kotlin standard library and coroutines | 2.4.21 | Apache License 2.0 |
| Material-Loading-Button | 0.0.1 | MIT |
| Module Graph plugin (`dev.iurysouza.modulegraph`) | 0.15.0 | MIT |

## Attribution notes

- Material icons are used unmodified apart from name and directory placement.
- No font files are bundled with this repository; text uses the platform default typeface.
- Design credit for the app icon and UI is recorded in [README.md](README.md#credits).
