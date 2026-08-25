# EmployeeHub

A single Jetpack Compose learning project covering:

- Navigation Compose: Login -> Home -> Details/{id}
- Navigation arguments and back stack
- ViewModel and MVVM
- StateFlow UI state
- Loading / Success / Empty / Error concepts
- Retry / refresh
- Retrofit REST API
- DTO -> Domain mapping
- Repository layer
- Room database
- Entity / DAO / Database
- Flow-based local data
- Favorite insert/update-style persistence
- Reusable Compose UI

## Important

This project uses current AndroidX/Compose/Room 3 dependencies. Open it in a recent Android Studio with JDK 17.

## Run

1. Open the `EmployeeHub` folder in Android Studio.
2. Let Gradle sync.
3. Run the `app` configuration.
4. On Login, enter any non-empty email and password.
5. Home loads employees from JSONPlaceholder and caches them in Room.
6. Tap an employee to open Details and see the Navigation ID argument.
7. Use the back button to return to Home.
8. Use the heart button to toggle a favorite in Room.

## Architecture

UI -> ViewModel -> Repository -> Retrofit / Room

Remote:
JSON -> DTO -> Domain

Local:
Room Entity -> Domain -> StateFlow -> Compose UI
