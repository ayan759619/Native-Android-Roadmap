package com.example.employeehub.data.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.employeehub.domain.usecase.RefreshEmployeesUseCase
import com.example.employeehub.util.NotificationHelper
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

/**
 * SyncWorker handles periodic data synchronization.
 * 
 * DESIGN NOTE: 
 * - WorkManager: Used for deferrable, guaranteed background work (like sync).
 *   It respects system constraints (network, battery) and persists across reboots.
 * - Foreground Service: Use when the task is immediate and must finish even if 
 *   the user leaves the app (e.g., active navigation, music playback).
 * - Background Service: Discouraged for long-running tasks due to system restrictions.
 */
@HiltWorker
class SyncWorker @AssistedInject constructor(
    @Assisted appContext: Context,
    @Assisted workerParams: WorkerParameters,
    private val refreshUseCase: RefreshEmployeesUseCase,
    private val notificationHelper: NotificationHelper
) : CoroutineWorker(appContext, workerParams) {

    override suspend fun doWork(): Result {
        val success = refreshUseCase()
        return if (success) {
            notificationHelper.showSyncNotification(
                "Sync Complete",
                "Employee data has been updated."
            )
            Result.success()
        } else {
            Result.retry()
        }
    }
}
