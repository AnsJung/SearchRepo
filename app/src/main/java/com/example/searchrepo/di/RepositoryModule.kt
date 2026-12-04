package com.example.searchrepo.di

import com.example.searchrepo.data.local.PreferenceManager
import com.example.searchrepo.data.local.PreferenceRepository
import com.example.searchrepo.data.repository.GithubRepository
import com.example.searchrepo.data.repository.GithubRepositoryImpl
import com.example.searchrepo.data.api.GithubAPI
import dagger.Provides
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    companion object {
        @Provides
        @Singleton
        fun provideGithubRepository(api: GithubAPI): GithubRepository = GithubRepositoryImpl(api)
    }

    @Binds
    @Singleton
    abstract fun bindPreferenceRepository(
        preferenceManager: PreferenceManager
    ): PreferenceRepository
}