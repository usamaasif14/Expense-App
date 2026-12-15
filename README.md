# Expense Tracker App

A beautiful and modern Android expense tracking application built with Jetpack Compose and Material Design 3.

## Features

✅ **Track Expenses & Income**
- Add, edit, and delete transactions
- Categorize transactions with beautiful icons
- Add custom categories that persist

✅ **Beautiful Material Design 3 UI**
- Modern gradient cards
- Smooth animations
- Dynamic color scheme
- Responsive layouts

✅ **Statistics & Analytics**
- View spending by category
- Income vs Expense breakdown
- Visual progress indicators
- Monthly summaries

✅ **Custom Categories**
- Create your own expense categories
- Choose from 20+ icons
- Separate categories for income and expenses
- Delete custom categories from settings

✅ **Local Database**
- Room database for offline storage
- Fast and reliable data persistence
- No internet required

## Tech Stack

- **Kotlin** - Modern programming language
- **Jetpack Compose** - Declarative UI framework
- **Material Design 3** - Latest Material You design
- **Room Database** - Local data persistence
- **MVVM Architecture** - Clean architecture pattern
- **Coroutines & Flow** - Reactive data handling
- **Navigation Component** - Screen navigation

## Screenshots

The app features:
- Home screen with balance overview and recent transactions
- Add transaction screen with category selection
- Transactions list with filtering options
- Statistics screen with category breakdowns
- Settings screen for managing custom categories

## How to Build

### Prerequisites
- Android Studio Hedgehog or later
- Android SDK 24 or higher
- JDK 17

### Build Steps

1. Clone or download the project
2. Open the project in Android Studio
3. Wait for Gradle to sync
4. Connect an Android device or start an emulator
5. Click "Run" or press Shift+F10

### Build APK
```bash
./gradlew assembleDebug
```

The APK will be generated at:
`app/build/outputs/apk/debug/app-debug.apk`

### Install on Device
```bash
./gradlew installDebug
```

Or manually install the APK:
```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```

## Project Structure

```
app/
├── src/main/
│   ├── java/com/expensetracker/app/
│   │   ├── data/
│   │   │   ├── local/          # Room database and DAOs
│   │   │   ├── model/          # Data models
│   │   │   └── repository/     # Data repositories
│   │   ├── ui/
│   │   │   ├── navigation/     # Navigation setup
│   │   │   ├── screens/        # UI screens
│   │   │   ├── theme/          # App theme and colors
│   │   │   ├── utils/          # Utility classes
│   │   │   └── viewmodel/      # ViewModels
│   │   └── MainActivity.kt     # Entry point
│   └── res/                    # Resources (strings, themes, etc.)
```

## Usage

### Adding a Transaction
1. Tap the "Add Transaction" floating button on the home screen
2. Select transaction type (Expense or Income)
3. Enter the amount
4. Choose a category or add a new one
5. Add an optional description
6. Tap "Save Transaction"

### Adding Custom Categories
1. When adding a transaction, tap "Add New" next to Category
2. Enter the category name
3. Select an icon from the grid
4. Tap "Add"

### Managing Categories
1. Go to Settings tab
2. View all custom categories
3. Swipe or tap delete to remove categories

### Viewing Statistics
1. Go to Statistics tab
2. Toggle between Income and Expense views
3. See category-wise breakdown with percentages

## License

This project is created for educational purposes.

## Support

For issues or questions, please create an issue in the repository.

---

Built with ❤️ using Jetpack Compose
