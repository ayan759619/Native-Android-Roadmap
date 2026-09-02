package com.example.employeehub.domain.usecase;

import com.example.employeehub.domain.repository.EmployeeRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class RefreshEmployeesUseCase_Factory implements Factory<RefreshEmployeesUseCase> {
  private final Provider<EmployeeRepository> repositoryProvider;

  public RefreshEmployeesUseCase_Factory(Provider<EmployeeRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public RefreshEmployeesUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static RefreshEmployeesUseCase_Factory create(
      Provider<EmployeeRepository> repositoryProvider) {
    return new RefreshEmployeesUseCase_Factory(repositoryProvider);
  }

  public static RefreshEmployeesUseCase newInstance(EmployeeRepository repository) {
    return new RefreshEmployeesUseCase(repository);
  }
}
