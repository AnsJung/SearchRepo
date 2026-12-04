package com.example.searchrepo.di

import com.example.searchrepo.BuildConfig
import com.example.searchrepo.data.api.GithubAPI
import com.example.searchrepo.data.api.createGithubApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(HttpLoggingInterceptor().apply {
                level = if (BuildConfig.DEBUG) {
                    HttpLoggingInterceptor.Level.BODY
                } else {
                    HttpLoggingInterceptor.Level.NONE
                }
            })
            .build()
    }

    @Provides
    @Singleton
    fun provideGithubService(okHttpClient: OkHttpClient): GithubAPI {
        return createGithubApi(BuildConfig.BASE_URL, okHttpClient)
    }
}
