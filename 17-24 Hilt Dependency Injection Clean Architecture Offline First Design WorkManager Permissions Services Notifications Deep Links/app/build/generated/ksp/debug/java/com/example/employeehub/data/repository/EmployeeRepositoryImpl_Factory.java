package com.example.employeehub.data.repository;

import android.content.SharedPreferences;
import com.example.employeehub.data.local.EmployeeDao;
import com.example.employeehub.data.remote.EmployeeApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class EmployeeRepositoryImpl_Factory implements Factory<EmployeeRepositoryImpl> {
  private final Provider<EmployeeDao> daoProvider;

  private final Provider<EmployeeApi> apiProvider;

  private final Provider<SharedPreferences> prefsProvider;

  public EmployeeRepositoryImpl_Factory(Provider<EmployeeDao> daoProvider,
      Provider<EmployeeApi> apiProvider, Provider<SharedPreferences> prefsProvider) {
    this.daoProvider = daoProvider;
    this.apiProvider = apiProvider;
    this.prefsProvider = prefsProvider;
  }

  @Override
  public EmployeeRepositoryImpl get() {
    return newInstance(daoProvider.get(), apiProvider.get(), prefsProvider.get());
  }

  public static EmployeeRepositoryImpl_Factory create(Provider<EmployeeDao> daoProvider,
      Provider<EmployeeApi> apiProvider, Provider<SharedPreferences> prefsProvider) {
    return new EmployeeRepositoryImpl_Factory(daoProvider, apiProvider, prefsProvider);
  }

  public static EmployeeRepositoryImpl newInstance(EmployeeDao dao, EmployeeApi api,
      SharedPreferences prefs) {
    return new EmployeeRepositoryImpl(dao, api, prefs);
  }
}
