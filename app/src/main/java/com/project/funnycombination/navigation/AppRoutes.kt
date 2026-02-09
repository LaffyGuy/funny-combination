package com.project.funnycombination.navigation

import kotlinx.serialization.Serializable

@Serializable
data object SplashRoute

@Serializable
data object MainRoute

@Serializable
data object GameRoute

@Serializable
data object HighScoreRoute

@Serializable
data class GameOverRoute(
    val score: Int,
    val isNewRecord: Boolean
)

@Serializable
data object PrivacyPolicyRoute