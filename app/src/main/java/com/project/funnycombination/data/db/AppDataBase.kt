package com.project.funnycombination.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(entities = [HighScoreEntity::class], version = 1)
@TypeConverters(DateConverters::class)
abstract class AppDataBase: RoomDatabase() {
    abstract fun getDao(): HighScoreDao
}