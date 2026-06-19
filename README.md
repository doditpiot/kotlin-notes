# Kotlin Notes

**Author:** HAMAILI Ahmed-Imad

Kotlin Notes is a small Compose Multiplatform note-taking app for Android and desktop. The project started as a simple single-file notes interface and was reorganized into a clearer structure with shared UI code, platform-specific storage and separate screens/components.

The app supports creating notes, editing note titles and content, deleting notes, searching notes and keeping notes locally on each platform.

## Screenshots

### Notes list

![Notes list](docs/screenshots/notes-list.png)

### Note editor

![Note editor](docs/screenshots/note-editor.png)

## Features

- Shared Kotlin UI with Compose Multiplatform
- Android and desktop entry points
- Create, edit and delete notes
- Search notes by title or content
- Local persistence on Android through SharedPreferences
- Local persistence on desktop through a JSON file in the user home directory
- Clear separation between model, repository, controller and UI components
- English comments in the source code

## Project structure

```txt
kotlin-notes/
├── build.gradle.kts
├── settings.gradle.kts
├── src/
│   ├── commonMain/
│   │   └── kotlin/dev/iot/notes/
│   │       ├── App.kt
│   │       ├── data/
│   │       ├── model/
│   │       ├── ui/
│   │       └── util/
│   ├── androidMain/
│   │   └── kotlin/dev/iot/notes/
│   └── desktopMain/
│       └── kotlin/dev/iot/notes/
├── docs/
│   ├── screenshots/
│   └── figures/
└── scripts/
```

![Project structure](docs/figures/project-structure.png)

## Application flow

The application keeps the UI logic simple. The shared screens call a controller, the controller updates the list of notes, and the repository stores the result using the platform implementation.

![Application flow](docs/figures/app-state-flow.png)

## Storage model

Android and desktop use the same `NoteRepository` interface. Each platform provides its own implementation.

![Platform storage](docs/figures/platform-storage.png)

On Android, notes are saved in SharedPreferences as JSON.

On desktop, notes are saved in:

```txt
~/.kotlin-notes/notes.json
```

## Requirements

- JDK 17 or newer
- Android Studio for Android builds
- Gradle installed locally, or a Gradle wrapper added to the project

## Run the desktop app

Linux/macOS:

```bash
./scripts/linux/run-desktop.sh
```

Windows:

```bat
scripts\windows\run-desktop.bat
```

Or directly:

```bash
gradle desktopRun
```

## Build the Android app

Linux/macOS:

```bash
./scripts/linux/build-android.sh
```

Windows:

```bat
scripts\windows\build-android.bat
```

Or directly:

```bash
gradle assembleDebug
```

## Main files

- `src/commonMain/kotlin/dev/iot/notes/App.kt` starts the shared Compose UI.
- `src/commonMain/kotlin/dev/iot/notes/ui/NotesHomeScreen.kt` displays the note list and search bar.
- `src/commonMain/kotlin/dev/iot/notes/ui/NoteEditorScreen.kt` handles note editing.
- `src/commonMain/kotlin/dev/iot/notes/ui/components/NoteCard.kt` renders one note in the list.
- `src/commonMain/kotlin/dev/iot/notes/data/NotesController.kt` contains create, update and delete operations.
- `src/androidMain/kotlin/dev/iot/notes/data/AndroidNoteRepository.kt` stores Android notes.
- `src/desktopMain/kotlin/dev/iot/notes/data/DesktopNoteRepository.kt` stores desktop notes.

## GitHub description

```txt
Kotlin Multiplatform notes app using Compose for Android and desktop, with note creation, editing, search, deletion and local storage.
```

## Suggested topics

```txt
kotlin
compose-multiplatform
android
desktop
notes-app
material3
kotlin-multiplatform
shared-ui
local-storage
```
