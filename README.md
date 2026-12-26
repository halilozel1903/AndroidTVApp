# Android TV App

[![CI](https://github.com/halilozel1903/AndroidTVApp/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/AndroidTVApp/actions/workflows/ci.yml)
![Kotlin](https://img.shields.io/badge/Kotlin-2.5-7F52FF?logo=kotlin&logoColor=white)
![Leanback 1.2](https://img.shields.io/badge/Leanback-1.2-3DDC84?logo=androidtv&logoColor=white)
![Media3 1.11](https://img.shields.io/badge/Media3-1.11-4285F4)
![minSdk 26](https://img.shields.io/badge/minSdk-26-3DDC84?logo=android&logoColor=white)
[![License: MIT](https://img.shields.io/badge/license-MIT-green)](LICENSE)

A complete Android TV app in about 600 lines of Kotlin: browse, details, search and video playback with the [Leanback](https://developer.android.com/training/tv/playback/leanback) library and Media3. It plays eight open movies of the Blender Foundation, so everything on the screen is real and free to use.

| Rows of open movies | Details | Player | Search |
| :---: | :---: | :---: | :---: |
| <img src="docs/screenshots/home.png" width="220" alt="Rows of open movies"> | <img src="docs/screenshots/details.png" width="220" alt="Details"> | <img src="docs/screenshots/playing.png" width="220" alt="Player"> | <img src="docs/screenshots/search.png" width="220" alt="Search"> |

## Features

- **Browse:** a row for each genre, a menu on the left, and a background that follows the focus.
- **Details:** description, credits, a Watch button and more movies. The picture of the card flies to its new place.
- **Playback:** play, pause, jump 10 seconds and seek with the remote control. It continues where you were after you leave the app for a moment, and says what is wrong when a movie can't be played.
- **Search:** by title, genre or year, with the keyboard or the microphone.
- Made for the D-pad, with a banner for the TV launcher.

## Run it

1. Clone the repository and open it in Android Studio.
2. In the Device Manager, create a TV device, for example Television (1080p).
3. Press Run.

Or in the terminal, with JDK 21: `./gradlew installDebug`

## How it is built

| File | What it does |
|---|---|
| [`MovieCatalog.kt`](app/src/main/java/com/halil/ozel/androidtvapp/MovieCatalog.kt) | The movies, search and related movies. Replace it to show your own. |
| [`BrowseFragment.kt`](app/src/main/java/com/halil/ozel/androidtvapp/BrowseFragment.kt) | The rows of the home screen |
| [`CardPresenter.kt`](app/src/main/java/com/halil/ozel/androidtvapp/CardPresenter.kt) | One card. A presenter is to Leanback what an adapter is to a RecyclerView. |
| [`Background.kt`](app/src/main/java/com/halil/ozel/androidtvapp/Background.kt) | The picture behind the rows |
| [`DetailsFragment.kt`](app/src/main/java/com/halil/ozel/androidtvapp/DetailsFragment.kt) | The screen of a movie |
| [`PlaybackFragment.kt`](app/src/main/java/com/halil/ozel/androidtvapp/PlaybackFragment.kt) | Connects the Media3 player with the controls of Leanback |
| [`SearchFragment.kt`](app/src/main/java/com/halil/ozel/androidtvapp/SearchFragment.kt) | Search |

Leanback is stable, and many TV apps use it. For a new app, Google recommends [Compose for TV](https://developer.android.com/training/tv/playback/compose). You can see that in [AndroidTVMovieParadise](https://github.com/halilozel1903/AndroidTVMovieParadise).

## Tests

```bash
./gradlew testDebugUnitTest
```

The tests check the catalog and open the screens with Robolectric. In CI, a TV emulator also goes through the app with the keys of a remote control, plays Sintel and takes the screenshots on this page.

## Credits

The movies and their pictures are made by the [Blender Foundation and Blender Studio](https://studio.blender.org/films/) and are free to use under Creative Commons Attribution.

| Movie | License |
|---|---|
| [Charge](https://studio.blender.org/projects/charge/), [Coffee Run](https://studio.blender.org/projects/coffee-run/), [Hero](https://studio.blender.org/projects/hero/), [Sprite Fright](https://studio.blender.org/projects/sprite-fright/), [Wing It!](https://studio.blender.org/projects/wing-it/), [The Daily Dweebs](https://studio.blender.org/projects/dailydweebs/) | [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/) |
| [Sintel](https://studio.blender.org/projects/sintel/), [Tears of Steel](https://studio.blender.org/projects/tears-of-steel/) | [CC BY 3.0](https://creativecommons.org/licenses/by/3.0/) |

The videos stream from Wikimedia Commons and from the public test files of the Shaka Player.

## Contributing

Issues and pull requests are welcome.

If this project helps you, you can [buy me a coffee](https://www.buymeacoffee.com/halilozel1903).

## License

The code is available under the [MIT License](LICENSE).
