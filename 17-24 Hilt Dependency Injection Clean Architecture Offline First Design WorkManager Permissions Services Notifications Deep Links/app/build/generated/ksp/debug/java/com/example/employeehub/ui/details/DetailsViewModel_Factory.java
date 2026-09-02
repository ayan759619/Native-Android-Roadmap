package com.example.employeehub.ui.details;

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
public final class DetailsViewModel_Factory implements Factory<DetailsViewModel> {
  private final Provider<EmployeeRepository> repositoryProvider;

  public DetailsViewModel_Factory(Provider<EmployeeRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public DetailsViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static DetailsViewModel_Factory create(Provider<EmployeeRepository> repositoryProvider) {
    return new DetailsViewModel_Factory(repositoryProvider);
  }

  public static DetailsViewModel newInstance(EmployeeRepository repository) {
    return new DetailsViewModel(repository);
  }
}
