package com.project.funnycombination.data.di

import android.content.Context
import androidx.room.Room
import com.project.funnycombination.data.db.AppDataBase
import com.project.funnycombination.data.db.HighScoreDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDataBase(@ApplicationContext context: Context): AppDataBase {
        return Room.databaseBuilder(
            context,
            AppDataBase::class.java,
            "app.db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideHighScoreDao(appDataBase: AppDataBase): HighScoreDao {
        return appDataBase.getDao()
    }

}