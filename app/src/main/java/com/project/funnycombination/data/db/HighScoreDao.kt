package com.project.funnycombination.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface HighScoreDao {

    @Query("SELECT * FROM high_score ORDER by score DESC ")
    fun getHighScoreList(): Flow<List<HighScoreEntity>>

    @Insert
    suspend fun addResult(highScoreEntity: HighScoreEntity)

}