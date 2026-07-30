
Showmen Purkayastha
7:14 PM (13 minutes ago)
to me

# Modern Unit & Currency Converter – CP3406 / CP5307

A comprehensive Android utility application built with modern development practices. This app provides real-time unit conversions across multiple categories and live currency exchange rates for over 160 global currencies.

## 🚀 Features

- **Multi-Category Conversion:** Supports Length, Weight, Temperature, Area, Volume, Time, Speed, and Data Storage.
- **Live Currency Converter:** Real-time exchange rates powered by the **ExchangeRate-API**, including support for **BDT, INR, CNY, VND**, and 160+ other currencies.
- **Conversion History:** Automatically saves your conversions to a local **Room Database** for quick reference.
- **Persistent Settings:** Customize the app experience with **DataStore Preferences**:
    - Select between Light, Dark, or System theme.
    - Adjust decimal precision (2, 4, or 6 digits).
    - Toggle conversion history on/off.
- **Responsive UI:** Fully optimized for both Portrait and Landscape orientations with scrollable layouts to ensure all controls are accessible.
- **Clipboard Integration:** Easily copy conversion results with a single tap.

## 🛠️ Tech Stack

- **Language:** [Kotlin](https://kotlinlang.org/)
- **UI Framework:** [Jetpack Compose](https://developer.android.com/jetpack/compose) (Material Design 3)
- **Architecture:** MVVM (Model-View-ViewModel)
- **Networking:** [Retrofit](https://square.github.io/retrofit/) & Gson for API integration.
- **Local Storage:** [Room Database](https://developer.android.com/training/data-storage/room) (History) and [DataStore](https://developer.android.com/topic/libraries/architecture/datastore) (Settings).
- **Navigation:** [Navigation Compose](https://developer.android.com/guide/navigation/navigation-getting-started) for seamless screen transitions.

## 📁 Project Structure

- `ConverterViewModel.kt`: Manages UI state, business logic, and interactions between the UI and Repository.
- `ConverterRepository.kt`: Handles data operations, including API calls and local database access.
- `ConverterLogic.kt`: Contains all mathematical formulas for unit conversions.
- `ConverterScreen.kt`: The main UI for performing conversions.
- `HistoryScreen.kt`: UI for viewing and managing conversion history.
- `SettingsScreen.kt`: UI for configuring user preferences.
- `CurrencyApi.kt`: Defines the Retrofit interface for fetching live rates.

## 🏁 Getting Started

1.  **Clone the project:** `git clone <repository-url>`
2.  **Open in Android Studio:** Ensure you are using the latest version of Hedgehog or newer.
3.  **Sync Gradle:** Allow the project to download all necessary dependencies (Retrofit, Room, etc.).
4.  **Run:** Execute on an emulator or physical device running API 26 (Android 8.0) or higher.

## 📚 Assessment Context
This project was developed as part of **Assessment 1: Utility App** for CP3406/CP5307. It demonstrates proficiency in Jetpack Compose, state management, networking, and persistent storage.
