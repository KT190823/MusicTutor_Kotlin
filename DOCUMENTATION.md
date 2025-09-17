# MusicTutor Documentation

## Project Overview

MusicTutor is an Android application designed to help users learn and practice identifying musical notes on different clefs. The app provides interactive quizzes to improve music reading skills through gamified learning.

## Architecture

The app follows Android's recommended architecture patterns with a separation of concerns:

### Layered Architecture

1. **Presentation Layer**: UI components (Activities, Composables, Fragments)
2. **Domain Layer**: Business logic and use cases
3. **Data Layer**: Data sources (Room database, assets)

### Key Components

#### Activities
- `MainActivity`: Entry point with navigation setup
- `QuizActivity`: Core quiz functionality
- `OptionsActivity`: Settings management
- `ScoreActivity`: Results display

#### Database Entities
- `SettingsEntity`: User preferences and settings
- `ScoreEntity`: Quiz results and history
- `NotesListEntity`: Saved note selections

#### Data Access Objects (DAOs)
- `SettingsDao`: Manage user settings
- `ScoreDao`: Handle score records
- `NotesListDao`: Manage saved note lists

## Code Structure

```
com.example.musictutor
├── MainActivity.kt              # Main entry point
├── activities/                  # Screen implementations
│   ├── QuizActivity.kt          # Quiz functionality
│   ├── OptionsActivity.kt       # Settings management
│   └── ScoreActivity.kt         # Results display
├── adapter/                     # RecyclerView adapters
│   └── NotesListAdapter.kt      # Notes list adapter
├── components/                  # Custom UI components
│   ├── PickDialogFragment.kt    # Note selection dialog
│   └── SaveDialogFragment.kt    # Save notes dialog
├── daos/                        # Database access objects
│   ├── NotesListDao.kt          # Notes list DAO
│   ├── ScoreDao.kt              # Score DAO
│   └── SettingsDao.kt           # Settings DAO
├── entities/                    # Database entities
│   ├── AppDatabase.kt           # Room database
│   ├── NotesListEntity.kt       # Notes list entity
│   ├── ScoreEntity.kt           # Score entity
│   └── SettingsEntity.kt        # Settings entity
├── models/                      # Data models
│   └── NotesListModel.kt        # Notes list model
├── ui/                          # UI theme and components
│   └── theme/                   # Theme definitions
│       ├── Color.kt             # Color definitions
│       ├── Theme.kt             # Theme implementation
│       └── Type.kt              # Typography definitions
└── ultilities/                  # Utility classes
    └── Constants.kt             # Application constants
```

## Key Features Implementation

### Quiz System

The quiz system generates random notes within user-defined ranges and displays them with corresponding clef symbols. Users identify the notes, and their answers are validated against the correct note name based on position and clef.

#### Note Generation
1. Random clef selection from enabled clefs
2. Random note position within selected range
3. Optional accidental (sharp/flat) selection
4. Image loading from assets
5. Audio playback

#### Answer Validation
1. Convert user input to standard notation
2. Compare with correct note name
3. Update score and statistics
4. Generate new question

### Settings Management

The settings system allows users to customize their quiz experience:
- Clef selection (treble, bass, alto)
- Note range sliders for each clef
- Time limit options
- Note naming conventions
- Sharp/flat inclusion

Settings are persisted using Room database for consistency across app sessions.

### Database Design

The app uses Room persistence library with three main entities:

#### SettingsEntity
Stores user preferences and quiz configuration.

#### ScoreEntity
Records quiz results for progress tracking.

#### NotesListEntity
Saves custom note selections for quick access.

## Assets Organization

### Images
- `assets/images/clefs/`: Clef symbols (treble, bass, alto)
- `assets/images/notes/`: Individual note images with positions
- `assets/images/`: Reference charts for learning

### Audio
- `assets/audio/`: MP3 files for note playback (41-108.mp3)

## Development Guidelines

### Adding New Features

1. Identify the appropriate layer for the new functionality
2. Create necessary entities/models if data persistence is needed
3. Implement business logic in the appropriate components
4. Create or update UI components
5. Add necessary tests
6. Update documentation

### Code Standards

- Follow Kotlin coding conventions
- Use meaningful variable and function names
- Write clear comments for complex logic
- Keep functions small and focused
- Use appropriate data structures and algorithms

### Testing

- Write unit tests for business logic
- Test UI components with instrumented tests
- Verify database operations
- Test edge cases and error conditions

## Troubleshooting

### Common Issues

1. **Audio not playing**: Check asset files and file paths
2. **Images not loading**: Verify asset organization and file names
3. **Database errors**: Check entity definitions and migrations
4. **UI rendering issues**: Validate layout files and constraints

### Debugging Tips

1. Use Android Studio's debugger to step through code
2. Check Logcat for error messages
3. Verify asset file paths match code expectations
4. Test on different screen sizes and orientations