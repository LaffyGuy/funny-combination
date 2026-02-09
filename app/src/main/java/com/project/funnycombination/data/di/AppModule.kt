package com.project.funnycombination.data.di

import com.project.funnycombination.data.HighScoreRepositoryImpl
import com.project.funnycombination.domain.HighScoreRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
interface AppModule {

    @Binds
    fun bindHighScoreRepository(
        impl: HighScoreRepositoryImpl
    ): HighScoreRepository

}