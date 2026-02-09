package com.project.funnycombination.presentation.gameover

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.project.funnycombination.R
import com.project.funnycombination.ui.theme.FunnyCombinationTheme

@Composable
fun GameOverScreen(
    navigateToGameScreen: () -> Unit,
    navigateToMenu: () -> Unit
) {
    val viewModel: GameOverViewmodel = hiltViewModel()
    val isHigherScore by viewModel.isHighScore.collectAsStateWithLifecycle()
    GameOverContent(
        score = viewModel.score,
        isHighScore = isHigherScore,
        onPlayAgain = navigateToGameScreen,
        onMenu = navigateToMenu
    )
}

@Composable
fun GameOverContent(
    score: Int,
    isHighScore: Boolean,
    onPlayAgain: () -> Unit,
    onMenu: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .systemBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(R.string.game_over),
            style = MaterialTheme.typography.displayMedium,
            fontWeight = FontWeight.Black,
            color = Color.Red
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Your Score: $score",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Box(modifier = Modifier.height(80.dp), contentAlignment = Alignment.Center) {
            if (isHighScore) {
                Text(
                    text = stringResource(R.string.new_high_score),
                    style = MaterialTheme.typography.headlineSmall,
                    color = Color(0xFFFFA500),
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onPlayAgain,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text(stringResource(R.string.play_again), fontSize = 18.sp)
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = onMenu,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text(stringResource(R.string.main_menu), fontSize = 18.sp)
        }
    }
}


@Preview(showSystemUi = true)
@Composable
private fun GameOverContentPreview() {
    FunnyCombinationTheme {
        GameOverContent(
            score = 4,
            isHighScore = true,
            onPlayAgain = {},
            onMenu = {}
        )
    }
}