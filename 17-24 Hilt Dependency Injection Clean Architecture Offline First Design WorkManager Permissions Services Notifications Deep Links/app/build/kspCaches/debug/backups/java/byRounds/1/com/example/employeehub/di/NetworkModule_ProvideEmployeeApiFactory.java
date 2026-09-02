package com.example.employeehub.di;

import com.example.employeehub.data.remote.EmployeeApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import retrofit2.Retrofit;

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
public final class NetworkModule_ProvideEmployeeApiFactory implements Factory<EmployeeApi> {
  private final Provider<Retrofit> retrofitProvider;

  public NetworkModule_ProvideEmployeeApiFactory(Provider<Retrofit> retrofitProvider) {
    this.retrofitProvider = retrofitProvider;
  }

  @Override
  public EmployeeApi get() {
    return provideEmployeeApi(retrofitProvider.get());
  }

  public static NetworkModule_ProvideEmployeeApiFactory create(
      Provider<Retrofit> retrofitProvider) {
    return new NetworkModule_ProvideEmployeeApiFactory(retrofitProvider);
  }

  public static EmployeeApi provideEmployeeApi(Retrofit retrofit) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideEmployeeApi(retrofit));
  }
}
