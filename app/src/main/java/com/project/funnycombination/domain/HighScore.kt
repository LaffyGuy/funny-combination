package com.project.funnycombination.domain

import java.time.LocalDate

data class HighScore(
    val id: Long,
    val score: Int,
    val date: LocalDate
)
