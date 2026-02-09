package com.project.funnycombination.presentation.game

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.project.funnycombination.R
import com.project.funnycombination.ui.theme.FunnyCombinationTheme

@Composable
fun GameScreen(
    onGameOver: (Int, Boolean) -> Unit
) {
    val viewModel: GameViewModel = hiltViewModel()
    val state by viewModel.state.collectAsStateWithLifecycle()
    val emojis = listOf("\uD83D\uDE0E", "\uD83D\uDE05", "\uD83D\uDE01", "\uD83E\uDD7A", "\uD83E\uDD2F")

    LaunchedEffect(state.gameOver) {
        if (state.gameOver) {
            onGameOver(state.sequence.size - 1, state.isNewHighScore)
        }
    }

    GameContent(
        level = state.level,
        isShowing = state.isShowing,
        userInputSize = state.userInput.size,
        sequenceSize = state.sequence.size,
        displayEmoji = state.displayEmoji,
        userSelectedEmoji = state.userSelectedEmoji,
        emojis = emojis,
        enabled = !state.isShowing && !state.gameOver,
        onClick = viewModel::onEmojiClicked
    )
}


@Composable
fun GameContent(
    level: Int,
    isShowing: Boolean,
    userInputSize: Int,
    sequenceSize: Int,
    displayEmoji: DisplayItem? = null,
    userSelectedEmoji: DisplayItem? = null,
    emojis: List<String>,
    enabled: Boolean,
    onClick: (String) -> Unit
) {
    val centerEmoji = if (isShowing) displayEmoji else userSelectedEmoji

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .systemBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "Level $level",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                text = if (isShowing) stringResource(R.string.watch_carefully) else stringResource(R.string.your_turn),
                color = if (isShowing) Color.Red else Color.Green,
                style = MaterialTheme.typography.titleMedium
            )
        }

        Box(
            modifier = Modifier
                .size(250.dp)
                .background(Color.Gray.copy(alpha = 0.1f), RoundedCornerShape(32.dp))
                .border(2.dp, Color.Gray.copy(alpha = 0.2f), RoundedCornerShape(32.dp)),
            contentAlignment = Alignment.Center
        ) {
            AnimatedContent(
                targetState = centerEmoji,
                contentAlignment = Alignment.Center,
                transitionSpec = {
                    (fadeIn(animationSpec = tween(300)) + scaleIn(initialScale = 0.8f))
                        .togetherWith(fadeOut(animationSpec = tween(200)) + scaleOut(targetScale = 0.8f))
                },
                label = "EmojiAppearance",
                contentKey = { it?.id }
            ) { item ->
                if (item != null) {
                    Text(
                        text = item.emoji,
                        fontSize = 100.sp,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.wrapContentSize(Alignment.Center)
                    )
                }
            }
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "Progress $userInputSize/$sequenceSize",
                modifier = Modifier.padding(bottom = 16.dp),
                style = MaterialTheme.typography.bodyLarge
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                emojis.forEach { emoji ->
                    EmojiButton(
                        emoji = emoji,
                        enabled = enabled,
                        onClick = { onClick(emoji) }
                    )
                }
            }
        }
    }
}

@Composable
fun EmojiButton(
    emoji: String,
    enabled: Boolean,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        shape = CircleShape,
        modifier = Modifier.size(64.dp),
        contentPadding = PaddingValues(0.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.White,
            contentColor = Color.Black,
            disabledContainerColor = Color.LightGray.copy(alpha = 0.5f)
        ),
        elevation = ButtonDefaults.buttonElevation(4.dp)
    ) {
        Text(
            text = emoji,
            fontSize = 28.sp
        )
    }
}

@Preview(showSystemUi = true)
@Composable
private fun GameContentPreview() {
    FunnyCombinationTheme {
        GameContent(
            level = 1,
            isShowing = true,
            userInputSize = 3,
            sequenceSize = 5,
            displayEmoji = null,
            emojis = emptyList(),
            enabled = false,
            onClick = {}
        )
    }
}