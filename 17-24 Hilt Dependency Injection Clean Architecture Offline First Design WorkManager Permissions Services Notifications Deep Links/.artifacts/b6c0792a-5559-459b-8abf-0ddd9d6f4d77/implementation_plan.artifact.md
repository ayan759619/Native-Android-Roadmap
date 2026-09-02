# Implementation Plan - Advanced Android Features

This plan covers the implementation of several advanced Android features including Clean Architecture, WorkManager, Runtime Permissions, Notifications, and Deep Linking.

## User Review Required

> [!IMPORTANT]
> The app will now require Notification permission (on Android 13+) to show background sync status.
> Deep linking will use the `myapp://employee/{id}` scheme.

## Proposed Changes

### Build Configuration

#### [MODIFY] [build.gradle.kts](file:///Users/ayan.karmakar/Downloads/EmployeeHub/app/build.gradle.kts)
- Add WorkManager and Hilt Work dependencies.

### Domain Layer

#### [NEW] [EmployeeRepository.kt](file:///Users/ayan.karmakar/Downloads/EmployeeHub/app/src/main/java/com/example/employeehub/domain/repository/EmployeeRepository.kt)
- Define interface for repository.

#### [NEW] [GetEmployeesUseCase.kt](file:///Users/ayan.karmakar/Downloads/EmployeeHub/app/src/main/java/com/example/employeehub/domain/usecase/GetEmployeesUseCase.kt)
- Use case for observing filtered employees.

#### [NEW] [ToggleFavoriteUseCase.kt](file:///Users/ayan.karmakar/Downloads/EmployeeHub/app/src/main/java/com/example/employeehub/domain/usecase/ToggleFavoriteUseCase.kt)
- Use case for toggling favorite status.

### Data Layer

#### [MODIFY] [EmployeeRepository.kt](file:///Users/ayan.karmakar/Downloads/EmployeeHub/app/src/main/java/com/example/employeehub/data/repository/EmployeeRepositoryImpl.kt)
- Rename and implement the interface. Ensure offline-first logic.

#### [NEW] [EmployeeMapper.kt](file:///Users/ayan.karmakar/Downloads/EmployeeHub/app/src/main/java/com/example/employeehub/data/mapper/EmployeeMapper.kt)
- Handle mapping between DTO, Entity, and Domain models.

### Background Work & Notifications

#### [NEW] [SyncWorker.kt](file:///Users/ayan.karmakar/Downloads/EmployeeHub/app/src/main/java/com/example/employeehub/data/worker/SyncWorker.kt)
- WorkManager worker for data synchronization.

#### [NEW] [NotificationHelper.kt](file:///Users/ayan.karmakar/Downloads/EmployeeHub/app/src/main/java/com/example/employeehub/util/NotificationHelper.kt)
- Helper for creating notification channels and showing notifications.

### UI Layer

#### [MODIFY] [HomeScreen.kt](file:///Users/ayan.karmakar/Downloads/EmployeeHub/app/src/main/java/com/example/employeehub/ui/home/HomeScreen.kt)
- Add permission handling for notifications.
- Display last sync time.

#### [MODIFY] [HomeViewModel.kt](file:///Users/ayan.karmakar/Downloads/EmployeeHub/app/src/main/java/com/example/employeehub/ui/home/HomeViewModel.kt)
- Use UseCases instead of direct repository access.
- Expose last sync time.

### Navigation & Deep Linking

#### [MODIFY] [AndroidManifest.xml](file:///Users/ayan.karmakar/Downloads/EmployeeHub/app/src/main/AndroidManifest.xml)
- Add intent filter for deep links.

#### [MODIFY] [AppNavGraph.kt](file:///Users/ayan.karmakar/Downloads/EmployeeHub/app/src/main/java/com/example/employeehub/navigation/AppNavGraph.kt)
- Add deep link configuration to the details route.

## Verification Plan

### Automated Tests
- Run `app:assembleDebug` to verify build.

### Manual Verification
- Test offline mode by disabling network and observing cached data.
- Trigger WorkManager sync and check notification.
- Test deep link: `adb shell am start -d "myapp://employee/1" -a android.intent.action.VIEW`.
- Test permission flow in `HomeScreen`.
