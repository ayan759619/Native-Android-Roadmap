package com.example.employeehub;

import androidx.hilt.work.HiltWorkerFactory;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class EmployeeHubApplication_MembersInjector implements MembersInjector<EmployeeHubApplication> {
  private final Provider<HiltWorkerFactory> workerFactoryProvider;

  public EmployeeHubApplication_MembersInjector(Provider<HiltWorkerFactory> workerFactoryProvider) {
    this.workerFactoryProvider = workerFactoryProvider;
  }

  public static MembersInjector<EmployeeHubApplication> create(
      Provider<HiltWorkerFactory> workerFactoryProvider) {
    return new EmployeeHubApplication_MembersInjector(workerFactoryProvider);
  }

  @Override
  public void injectMembers(EmployeeHubApplication instance) {
    injectWorkerFactory(instance, workerFactoryProvider.get());
  }

  @InjectedFieldSignature("com.example.employeehub.EmployeeHubApplication.workerFactory")
  public static void injectWorkerFactory(EmployeeHubApplication instance,
      HiltWorkerFactory workerFactory) {
    instance.workerFactory = workerFactory;
  }
}
