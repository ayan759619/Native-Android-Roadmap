package com.example.employeehub.data.worker;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.example.employeehub.domain.usecase.RefreshEmployeesUseCase;
import com.example.employeehub.util.NotificationHelper;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class SyncWorker_Factory {
  private final Provider<RefreshEmployeesUseCase> refreshUseCaseProvider;

  private final Provider<NotificationHelper> notificationHelperProvider;

  public SyncWorker_Factory(Provider<RefreshEmployeesUseCase> refreshUseCaseProvider,
      Provider<NotificationHelper> notificationHelperProvider) {
    this.refreshUseCaseProvider = refreshUseCaseProvider;
    this.notificationHelperProvider = notificationHelperProvider;
  }

  public SyncWorker get(Context appContext, WorkerParameters workerParams) {
    return newInstance(appContext, workerParams, refreshUseCaseProvider.get(), notificationHelperProvider.get());
  }

  public static SyncWorker_Factory create(Provider<RefreshEmployeesUseCase> refreshUseCaseProvider,
      Provider<NotificationHelper> notificationHelperProvider) {
    return new SyncWorker_Factory(refreshUseCaseProvider, notificationHelperProvider);
  }

  public static SyncWorker newInstance(Context appContext, WorkerParameters workerParams,
      RefreshEmployeesUseCase refreshUseCase, NotificationHelper notificationHelper) {
    return new SyncWorker(appContext, workerParams, refreshUseCase, notificationHelper);
  }
}
