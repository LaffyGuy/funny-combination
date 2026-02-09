package com.project.funnycombination.presentation.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(): ViewModel() {

    private val _effects = MutableStateFlow(Effects())
    val effects: StateFlow<Effects> = _effects

    init {
        viewModelScope.launch {
            delay(2000)
            _effects.update { it.copy(navigateToNextScreen = Unit) }
        }
    }

    fun processedEffects() {
        _effects.update { it.copy(navigateToNextScreen = null) }
    }

}

data class Effects(
    val navigateToNextScreen: Unit? = null
)