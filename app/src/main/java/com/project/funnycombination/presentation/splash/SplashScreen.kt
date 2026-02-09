package com.project.funnycombination.presentation.splash

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.project.funnycombination.R
import com.project.funnycombination.ui.theme.FunnyCombinationTheme

@Composable
fun SplashScreen(
    navigateToMainScreen: () -> Unit
) {

    val viewModel: SplashViewModel = hiltViewModel()
    val effects by viewModel.effects.collectAsStateWithLifecycle()

    LaunchedEffect(effects.navigateToNextScreen) {
        if(effects.navigateToNextScreen != null) {
            navigateToMainScreen()
            viewModel.processedEffects()
        }
    }

    SplashContent()

}

@Composable
fun SplashContent() {

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = stringResource(R.string.funny_combination),
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp
        )
    }

}

@Preview(showSystemUi = true)
@Composable
private fun SplashContentPreview() {
    FunnyCombinationTheme {
        SplashContent()
    }
}