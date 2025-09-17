# MusicTutor

MusicTutor is an Android application designed to help users learn and practice identifying musical notes on different clefs. The app provides interactive quizzes to improve music reading skills through gamified learning.

## Features

- **Note Identification Practice**: Test your ability to identify notes on treble, bass, and alto clefs
- **Customizable Quiz Settings**: Choose which clefs to practice, set time limits, and select note ranges
- **Multiple Notation Systems**: Supports various note naming conventions (C-D-E, Do-Re-Mi, etc.)
- **Score Tracking**: Keep track of your progress with score history
- **Audio Feedback**: Hear the notes as you practice
- **Sharps and Flats**: Option to include accidental notes in quizzes
- **Visual Reference**: Reference charts for note positions on different clefs

## Screenshots

| Main Screen | Quiz Screen | Settings Screen |
|-------------|-------------|-----------------|
| ![Main Screen](app/src/main/res/drawable/ic_launcher_foreground.xml) | ![Quiz Screen](app/src/main/assets/images/clefs/treble.png) | ![Settings Screen](app/src/main/assets/images/note_reference_chart_treble.png) |

Example note images:
<p float="left">
  <img src="app/src/main/assets/images/notes/1.png" width="100" />
  <img src="app/src/main/assets/images/notes/10_sharp.png" width="100" /> 
  <img src="app/src/main/assets/images/notes/15_flat.png" width="100" />
</p>

## Getting Started

### Prerequisites

- Android Studio
- Kotlin 1.5+
- Android SDK API level 33+
- JDK 11+

### Installation

1. Clone the repository:
   ```bash
   git clone https://github.com/your-username/MusicTutor.git
   ```

2. Open the project in Android Studio

3. Sync the project with Gradle files

4. Build and run the application

### Building

To build the debug version:
```bash
./gradlew assembleDebug
```

To build the release version:
```bash
./gradlew assembleRelease
```

## Project Structure

```
app/
├── src/
│   ├── main/
│   │   ├── java/com/example/musictutor/
│   │   │   ├── MainActivity.kt          # Main entry point
│   │   │   ├── activities/              # Activity classes (Quiz, Options, Score)
│   │   │   ├── adapter/                 # RecyclerView adapters
│   │   │   ├── components/              # Custom UI components (Dialogs)
│   │   │   ├── daos/                    # Room database DAOs
│   │   │   ├── entities/                # Database entities and AppDatabase
│   │   │   ├── models/                  # Data models
│   │   │   ├── ui/                      # UI theme and components
│   │   │   └── ultities/               # Utility classes
│   │   ├── res/                         # Resources (layouts, drawables, etc.)
│   │   └── assets/                      # Assets (images, audio)
│   │       ├── images/                  # Note and clef images
│   │       │   ├── clefs/               # Clef symbols (treble, bass, alto)
│   │       │   ├── notes/               # Individual note images with positions
│   │       │   └── reference_charts/    # Reference charts for learning
│   │       └── audio/                   # Audio files for note playback
│   └── test/                            # Unit tests
├── build.gradle.kts                     # Module-level build configuration
└── proguard-rules.pro                   # ProGuard rules
```

## Key Components

### MainActivity
The main entry point of the application that sets up navigation between different screens using Jetpack Compose Navigation.

### QuizActivity
The core quiz functionality where users identify musical notes. Features include:
- Timer-based quizzes (1 min, 5 min, 10 min, or unlimited)
- Multiple clef support (treble, bass, alto)
- Audio playback of notes using MediaPlayer
- Score tracking with Room database storage
- Support for sharps and flats
- Visual display of musical notes and clefs

### OptionsActivity
Settings screen where users can customize their quiz experience:
- Select note ranges for each clef using sliders
- Enable/disable sharps and flats
- Choose time limits for quizzes
- Select note naming conventions (C-D-E, Do-Re-Mi, etc.)
- Save and load custom note selections

### ScoreActivity
Displays quiz results and saves scores to the database for tracking progress over time.

### Database
The app uses Room database for storing:
- User settings (clef preferences, time limits, note naming)
- Quiz scores (date, score, total questions, duration)
- Saved note preferences

## Technology Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose & XML layouts
- **Navigation**: Jetpack Navigation Component
- **Database**: Room Persistence Library
- **Audio**: Android MediaPlayer API
- **Serialization**: Gson for JSON serialization
- **Concurrency**: Kotlin Coroutines
- **Build System**: Gradle with Kotlin DSL
- **Code Generation**: Kotlin Symbol Processing (KSP)

## Dependencies

- AndroidX Core KTX
- AndroidX Lifecycle
- Jetpack Compose
- Material Design 3
- Room Database
- Gson for JSON serialization
- Kotlin Coroutines
- Navigation Component
- Material Components for Android

## How It Works

1. **User Interface**: The app uses a combination of XML layouts and Jetpack Compose for the UI
2. **Quiz Logic**: Random notes are generated within user-selected ranges and displayed with corresponding clef symbols
3. **Audio Playback**: Notes are played using audio files stored in the assets folder
4. **Answer Validation**: User answers are validated against the correct note name based on position and clef
5. **Data Storage**: Settings and scores are persisted using Room database
6. **Navigation**: Jetpack Navigation handles transitions between different screens

## Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a pull request

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## Acknowledgments

- Musical note images and audio files created for educational purposes
- Inspired by music education tools and methods