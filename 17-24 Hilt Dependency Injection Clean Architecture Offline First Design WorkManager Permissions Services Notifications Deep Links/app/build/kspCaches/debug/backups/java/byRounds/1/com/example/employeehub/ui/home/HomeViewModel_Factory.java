package com.example.employeehub.ui.home;

import android.content.Context;
import com.example.employeehub.domain.repository.EmployeeRepository;
import com.example.employeehub.domain.usecase.GetEmployeesUseCase;
import com.example.employeehub.domain.usecase.RefreshEmployeesUseCase;
import com.example.employeehub.domain.usecase.ToggleFavoriteUseCase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<GetEmployeesUseCase> getEmployeesUseCaseProvider;

  private final Provider<RefreshEmployeesUseCase> refreshEmployeesUseCaseProvider;

  private final Provider<ToggleFavoriteUseCase> toggleFavoriteUseCaseProvider;

  private final Provider<EmployeeRepository> repositoryProvider;

  private final Provider<Context> contextProvider;

  public HomeViewModel_Factory(Provider<GetEmployeesUseCase> getEmployeesUseCaseProvider,
      Provider<RefreshEmployeesUseCase> refreshEmployeesUseCaseProvider,
      Provider<ToggleFavoriteUseCase> toggleFavoriteUseCaseProvider,
      Provider<EmployeeRepository> repositoryProvider, Provider<Context> contextProvider) {
    this.getEmployeesUseCaseProvider = getEmployeesUseCaseProvider;
    this.refreshEmployeesUseCaseProvider = refreshEmployeesUseCaseProvider;
    this.toggleFavoriteUseCaseProvider = toggleFavoriteUseCaseProvider;
    this.repositoryProvider = repositoryProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(getEmployeesUseCaseProvider.get(), refreshEmployeesUseCaseProvider.get(), toggleFavoriteUseCaseProvider.get(), repositoryProvider.get(), contextProvider.get());
  }

  public static HomeViewModel_Factory create(
      Provider<GetEmployeesUseCase> getEmployeesUseCaseProvider,
      Provider<RefreshEmployeesUseCase> refreshEmployeesUseCaseProvider,
      Provider<ToggleFavoriteUseCase> toggleFavoriteUseCaseProvider,
      Provider<EmployeeRepository> repositoryProvider, Provider<Context> contextProvider) {
    return new HomeViewModel_Factory(getEmployeesUseCaseProvider, refreshEmployeesUseCaseProvider, toggleFavoriteUseCaseProvider, repositoryProvider, contextProvider);
  }

  public static HomeViewModel newInstance(GetEmployeesUseCase getEmployeesUseCase,
      RefreshEmployeesUseCase refreshEmployeesUseCase, ToggleFavoriteUseCase toggleFavoriteUseCase,
      EmployeeRepository repository, Context context) {
    return new HomeViewModel(getEmployeesUseCase, refreshEmployeesUseCase, toggleFavoriteUseCase, repository, context);
  }
}
