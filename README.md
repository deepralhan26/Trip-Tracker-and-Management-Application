# Trip Tracker and Management

A comprehensive Android application for tracking and managing business trips with real-time location services.

## Features

- **Trip Management**: Start, stop, and track business trips
- **Location Tracking**: Real-time GPS location monitoring
- **Trip History**: View past trips with detailed summaries
- **Authentication**: Secure user login system
- **Trip Purposes**: Track different business purposes (meetings, field visits, etc.)
- **Distance Calculation**: Automatic distance and duration tracking
- **Offline Support**: Local database for trip data storage

## Technical Stack

- **Language**: Kotlin
- **Architecture**: MVVM (Model-View-ViewModel)
- **UI**: Android XML layouts with Data Binding
- **Database**: SQLite with Room (local storage)
- **Location Services**: Android Location API
- **Networking**: Retrofit for API calls
- **Dependency Injection**: Manual DI implementation

## Project Structure

```
app/
├── src/main/java/com/journey/app/
│   ├── appcomponents/          # Base components and utilities
│   ├── modules/                # Feature modules
│   │   ├── home/               # Home screen
│   │   ├── login/              # Authentication
│   │   ├── starttrip/          # Trip creation
│   │   ├── tripstarted/        # Active trip tracking
│   │   ├── tripsummary/       # Trip summaries
│   │   └── viewtrip/           # Trip history
│   ├── network/                # API services
│   └── extensions/             # Utility extensions
└── src/main/res/               # Resources (layouts, strings, drawables)
```

## Key Components

- **LocationManager**: Handles GPS tracking and permissions
- **DBHelper**: Local database operations
- **RetrofitServices**: API communication
- **CustomBindingAdapter**: Data binding utilities
- **TripModel**: Trip data structure

## Getting Started

1. Clone the repository
2. Open in Android Studio
3. Sync Gradle dependencies
4. Run on Android device or emulator

## Requirements

- Android Studio
- Android SDK (API level 21+)
- Location permissions for GPS tracking

## Usage

1. **Login**: Authenticate with your credentials
2. **Start Trip**: Begin tracking a new business trip
3. **Track Location**: App automatically tracks your location
4. **Stop Trip**: End tracking and view summary
5. **View History**: Access past trip records

## License

This project is developed for business trip management purposes.