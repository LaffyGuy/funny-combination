package com.project.funnycombination.presentation.highscore

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.project.funnycombination.domain.HighScore
import com.project.funnycombination.domain.HighScoreRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class HighScoreViewModel @Inject constructor(
    highScoreRepository: HighScoreRepository
): ViewModel() {

    val highScores: StateFlow<List<HighScore>> =
        highScoreRepository.getHighScores()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptyList()
            )

}