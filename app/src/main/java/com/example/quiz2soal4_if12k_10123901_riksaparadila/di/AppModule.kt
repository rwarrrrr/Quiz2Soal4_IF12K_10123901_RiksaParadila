package com.example.quiz2soal4_if12k_10123901_riksaparadila.di

import com.example.quiz2soal4_if12k_10123901_riksaparadila.data.remote.api.Api_Service
import com.example.quiz2soal4_if12k_10123901_riksaparadila.data.repository.Repository_Karakter_Impl
import com.example.quiz2soal4_if12k_10123901_riksaparadila.domain.repository.Repository_Karakter
import com.example.quiz2soal4_if12k_10123901_riksaparadila.domain.usecase.Ambil_Daftar_Karakter
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideApiService(): Api_Service {
        return Retrofit.Builder()
            .baseUrl("https://rickandmortyapi.com/api/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(Api_Service::class.java)
    }

    @Provides
    @Singleton
    fun provideRepository(apiService: Api_Service): Repository_Karakter {
        return Repository_Karakter_Impl(apiService)
    }

    @Provides
    @Singleton
    fun provideAmbilDaftarKarakterUseCase(repository: Repository_Karakter): Ambil_Daftar_Karakter {
        return Ambil_Daftar_Karakter(repository)
    }
}
