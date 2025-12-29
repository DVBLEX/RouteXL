RouteXL is a Compose Multiplatform sample application for Android and iOS that allows users to place markers on a map 
by entering latitude/longitude coordinates.

# Architecture

___

The application follows **MVVM (Model-View-ViewModel)** architecture pattern with clear separation of concerns:

- **Model Layer**: Contains domain models (`Coordinate`, `Route`, `ValidationResult`) that encapsulate business data and validation logic. 
  Models are immutable data classes following Kotlin best practices with pure functions for data manipulation.

- **ViewModel Layer**: `RouteViewModel` serves as the single source of truth, managing UI state through Kotlin `StateFlow`. 
  It handles all business logic including coordinate validation, route manipulation, and state updates. 
  The ViewModel is lifecycle-aware and survives configuration changes.

- **View Layer**: Composable functions (`EditRouteContent`, `MapPreviewContent`) observe state reactively and render UI accordingly. 
  Components are stateless and receive all data and callbacks as parameters, ensuring reusability and testability.

**Dependency Injection** is implemented using **Koin**, providing loose coupling between components and enabling easy testing 
through constructor injection.

# Key Implementation Details

___

| Criteria | Implementation |
|----------|----------------|
| MVVM with Koin | RouteViewModel managed by Koin, StateFlow for reactive state |
| UI/State/Logic separation | Stateless composables, ViewModel handles logic, UiState holds state |
| Invalid coordinates handling | Real-time validation with ValidationResult sealed class |
| Compose UI | Clean components with Material3, animations, proper theming |
| iOS Maps integration | Apple MapKit via UIKitView with expect/actual pattern |
| Project structure | Domain/Presentation layers, platform-specific implementations |

# Requirements

___

- **Android Studio**: Hedgehog or later with Kotlin Multiplatform plugin
- **Xcode**: Version 15 or later (for iOS development)
- **JDK**: Version 11 or later
- **Gradle**: Version 8.0 or later
- **Google Maps API Key**: Required for Android map functionality

# Getting Started

___

Follow these steps to get started with RouteXL:

1. **Clone the Repository:**
   ```bash
   git clone <repository-url>
   cd RouteXL
   ```

2. **Configure Google Maps API Key (Android):**
   
   Create `secrets.properties` file in the project root directory:
   ```properties
   MAPS_API_KEY=YOUR_GOOGLE_MAPS_API_KEY
   ```
   
   Obtain your API key from [Google Cloud Console](https://console.cloud.google.com/google/maps-apis).
   Ensure that Maps SDK for Android is enabled for your project.

3. **Build the Project:**
   ```bash
   ./gradlew build
   ```

# Running on Android

___

1. **Using Android Studio:**
   - Open the project in Android Studio
   - Select an Android device or emulator
   - Click Run or press Shift+F10

2. **Using Command Line:**
   ```bash
   ./gradlew :composeApp:installDebug
   ```

# Running on iOS

___

1. **Using Xcode:**
   - Open `iosApp/iosApp.xcodeproj` in Xcode
   - Select a simulator or physical device
   - Build and run with Command+R

2. **Using Command Line:**
   ```bash
   ./gradlew :composeApp:iosSimulatorArm64Binaries
   cd iosApp
   xcodebuild -project iosApp.xcodeproj -scheme iosApp -sdk iphonesimulator build
   ```

# Technology Stack

___

### Core Technologies

- **Compose Multiplatform**: Cross-platform UI framework based on Jetpack Compose
- **Kotlin Multiplatform**: Shared codebase for Android and iOS platforms
- **Coroutines**: Asynchronous programming with structured concurrency
- **StateFlow**: Reactive state management for UI updates

### Dependency Injection

- **Koin**: Lightweight dependency injection framework for Kotlin Multiplatform

### Maps Integration

- **Google Maps Compose**: Android map integration using Maps Compose library
- **Apple MapKit**: iOS map integration using native MapKit framework

# Features

___

### Route Editing

The application provides a comprehensive route editing interface:

- **Origin Selection**: Set the starting point of your route
- **Stop Management**: Add unlimited coordinate stops to your route
- **Quick Select**: Choose from predefined locations for faster input
- **Input Validation**: Real-time validation of latitude and longitude values
- **Stop Removal**: Remove individual stops from the route

### Map Preview

The map preview screen displays the complete route:

- **Origin Marker**: Distinctive marker for the route starting point
- **Stop Markers**: Visual indicators for each stop along the route
- **Route Polyline**: Connected line showing the route path (Android)
- **Auto-zoom**: Camera automatically adjusts to fit all markers

# Input Validation

___

RouteXL implements robust coordinate validation:

| Field | Valid Range | Error Message |
|-------|-------------|---------------|
| Latitude | -90.0 to 90.0 | Latitude must be between -90 and 90 |
| Longitude | -180.0 to 180.0 | Longitude must be between -180 and 180 |

Validation occurs in real-time as users type, providing immediate feedback on invalid inputs.

# Google Maps SDK for iOS

___

The iOS implementation currently uses Apple MapKit as a functional alternative. To integrate Google Maps SDK for iOS:

1. **Add CocoaPods Configuration:**
   
   Create `iosApp/Podfile`:
   ```ruby
   platform :ios, '14.0'
   use_frameworks!

   target 'iosApp' do
     pod 'GoogleMaps', '~> 8.0'
   end
   ```

2. **Install Dependencies:**
   ```bash
   cd iosApp
   pod install
   ```

3. **Configure API Key:**
   
   In your `AppDelegate.swift` or `iOSApp.swift`:
   ```swift
   import GoogleMaps

   // In application initialization
   GMSServices.provideAPIKey("YOUR_API_KEY")
   ```

4. **Create Swift Bridge:**
   
   Create a Swift wrapper class and bridge it via Kotlin/Native cinterop for seamless integration.

# Testing

___

Run the test suite using the following commands:

```bash
# Run all tests
./gradlew :composeApp:allTests

# Run Android unit tests
./gradlew :composeApp:testDebugUnitTest

# Run iOS tests
./gradlew :composeApp:iosSimulatorArm64Test
```

# API Key Configuration

___

The application uses the Secrets Gradle Plugin to manage API keys securely:

1. **secrets.properties**: Contains actual API keys (not committed to version control)
2. **local.defaults.properties**: Contains default/placeholder values

The plugin automatically injects the `MAPS_API_KEY` into the Android manifest at build time.

