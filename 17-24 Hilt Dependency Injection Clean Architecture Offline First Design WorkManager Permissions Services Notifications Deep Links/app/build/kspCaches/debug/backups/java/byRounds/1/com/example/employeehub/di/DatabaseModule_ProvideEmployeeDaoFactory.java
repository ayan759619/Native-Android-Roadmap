package com.example.employeehub.di;

import com.example.employeehub.data.local.AppDatabase;
import com.example.employeehub.data.local.EmployeeDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class DatabaseModule_ProvideEmployeeDaoFactory implements Factory<EmployeeDao> {
  private final Provider<AppDatabase> databaseProvider;

  public DatabaseModule_ProvideEmployeeDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public EmployeeDao get() {
    return provideEmployeeDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideEmployeeDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new DatabaseModule_ProvideEmployeeDaoFactory(databaseProvider);
  }

  public static EmployeeDao provideEmployeeDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideEmployeeDao(database));
  }
}
