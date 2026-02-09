package com.project.funnycombination.data

import com.project.funnycombination.data.db.HighScoreDao
import com.project.funnycombination.data.db.HighScoreEntity
import com.project.funnycombination.data.db.toDomain
import com.project.funnycombination.domain.HighScore
import com.project.funnycombination.domain.HighScoreRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import javax.inject.Inject

class HighScoreRepositoryImpl @Inject constructor(private val highScoreDao: HighScoreDao): HighScoreRepository {

    override fun getHighScores(): Flow<List<HighScore>> {
        return highScoreDao.getHighScoreList().map { entityList ->
            entityList.map { entity ->
                entity.toDomain()
            }
        }
    }

    override suspend fun saveResultIfBetter(score: Int): Boolean {
        val currentScores = highScoreDao.getHighScoreList().first()

        val maxScore = currentScores.maxOfOrNull { it.score } ?: 0
        val isBetter = currentScores.isEmpty() || score > maxScore

        if (isBetter && score > 0) {
            highScoreDao.addResult(
                HighScoreEntity(score = score, date = LocalDate.now())
            )
        }
        return isBetter
    }

}