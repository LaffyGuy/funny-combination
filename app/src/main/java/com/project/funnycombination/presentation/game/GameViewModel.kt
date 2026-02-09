package com.project.funnycombination.presentation.game

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.project.funnycombination.domain.HighScoreRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GameViewModel @Inject constructor(
    private val highScoreRepository: HighScoreRepository
) : ViewModel() {

    private val emojis =
        listOf("\uD83D\uDE0E", "\uD83D\uDE05", "\uD83D\uDE01", "\uD83E\uDD7A", "\uD83E\uDD2F")
    private val _state = MutableStateFlow(GameUiState())
    val state: StateFlow<GameUiState> = _state

    init {
        _state.value = GameUiState()
        generateNextLevel()
    }

    private fun generateNextLevel() {
        _state.update {
            it.copy(
                sequence = it.sequence + emojis.random(),
                userInput = emptyList(),
                isShowing = true,
                displayEmoji = null
            )
        }
        showSequence()
    }

    fun showSequence() {
        viewModelScope.launch {
            delay(500)

            _state.value.sequence.forEach { emoji ->
                _state.update { it.copy(displayEmoji = DisplayItem(emoji = emoji)) }
                delay(1000)

                _state.update { it.copy(displayEmoji = null) }
                delay(200)
            }
            _state.update { it.copy(isShowing = false) }
        }
    }

    fun onEmojiClicked(emoji: String) {

        val currentState = _state.value
        if (currentState.isShowing || currentState.gameOver) return

        _state.update { it.copy(userSelectedEmoji = DisplayItem(emoji = emoji)) }

        val newUserInput = currentState.userInput + emoji
        _state.update { it.copy(userInput = newUserInput) }

        val currentStep = newUserInput.lastIndex

        if (currentState.sequence[currentStep] != emoji) {
            gameOver()
            return
        }

        if (newUserInput.size == currentState.sequence.size) {
            viewModelScope.launch {
                delay(500)

                _state.update {
                    it.copy(
                        level = it.level + 1,
                        userSelectedEmoji = null
                    )
                }

                generateNextLevel()
            }
        }

    }

    private fun gameOver() {
        viewModelScope.launch {
            val finalScore = _state.value.sequence.size - 1
            val isRecord = highScoreRepository.saveResultIfBetter(finalScore)

            _state.update {
                it.copy(
                    gameOver = true,
                    isNewHighScore = isRecord
                )
            }
        }
    }

}


data class GameUiState(
    val sequence: List<String> = emptyList(),
    val userInput: List<String> = emptyList(),
    val level: Int = 1,
    val isShowing: Boolean = true,
    val displayEmoji: DisplayItem? = null,
    val userSelectedEmoji: DisplayItem? = null,
    val gameOver: Boolean = false,
    val isNewHighScore: Boolean = false
)

data class DisplayItem(
    val id: Long = System.currentTimeMillis(),
    val emoji: String
)