package com.project.funnycombination.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.project.funnycombination.domain.HighScore
import java.time.LocalDate

@Entity(tableName = "high_score")
data class HighScoreEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val score: Int,
    val date: LocalDate
)

fun HighScoreEntity.toDomain(): HighScore {
    return HighScore(
        id = id,
        score = score,
        date = date
    )
}
