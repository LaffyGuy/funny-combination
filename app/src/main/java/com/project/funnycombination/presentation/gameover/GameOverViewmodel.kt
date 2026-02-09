package com.project.funnycombination.presentation.gameover

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.navigation.toRoute
import com.project.funnycombination.navigation.GameOverRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class GameOverViewmodel @Inject constructor(
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val routeArgs = savedStateHandle.toRoute<GameOverRoute>()

    val score = routeArgs.score

    private val _isHighScore = MutableStateFlow(routeArgs.isNewRecord)
    val isHighScore: StateFlow<Boolean> = _isHighScore.asStateFlow()

}