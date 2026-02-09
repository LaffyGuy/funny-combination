package com.project.funnycombination.domain

import kotlinx.coroutines.flow.Flow

interface HighScoreRepository {

    fun getHighScores(): Flow<List<HighScore>>

    suspend fun saveResultIfBetter(score: Int): Boolean

}