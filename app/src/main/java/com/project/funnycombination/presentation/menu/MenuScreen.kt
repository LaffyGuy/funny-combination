package com.project.funnycombination.presentation.menu

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.project.funnycombination.R
import com.project.funnycombination.ui.theme.FunnyCombinationTheme

@Composable
fun MainScreen(
    navigateToGameScreen: () -> Unit,
    navigateToHighScoreScreen: () -> Unit,
    navigateToPrivacyPolicyScreen: () -> Unit,
    exit: () -> Unit
) {

    MainContent(
        onNavigateToGameScreen = navigateToGameScreen,
        onNavigateToHighScoreScreen = navigateToHighScoreScreen,
        onNavigateToPrivacyPolicyScreen = navigateToPrivacyPolicyScreen,
        onExit = exit
    )

}

@Composable
fun MainContent(
    onNavigateToGameScreen: () -> Unit,
    onNavigateToHighScoreScreen: () -> Unit,
    onNavigateToPrivacyPolicyScreen: () -> Unit,
    onExit: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = stringResource(R.string.menu).uppercase(),
            style = MaterialTheme.typography.displaySmall.copy(
                fontWeight = FontWeight.Black,
                letterSpacing = 2.sp,
                color = MaterialTheme.colorScheme.onSurface
            )
        )

        Spacer(modifier = Modifier.height(64.dp))

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            CustomButton(
                text = stringResource(R.string.play),
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                onAction = onNavigateToGameScreen
            )

            CustomButton(
                text = stringResource(R.string.high_score),
                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                onAction = onNavigateToHighScoreScreen
            )

            CustomButton(
                text = stringResource(R.string.privacy_policy),
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                onAction = onNavigateToPrivacyPolicyScreen
            )

            Spacer(modifier = Modifier.height(16.dp))

            CustomExitButton(
                text = stringResource(R.string.exit),
                onAction = onExit
            )
        }
    }
}

@Composable
fun CustomButton(
    text: String,
    onAction: () -> Unit,
    containerColor: Color,
    contentColor: Color
) {
    Surface(
        onClick = onAction,
        modifier = Modifier
            .fillMaxWidth(0.8f)
            .height(60.dp),
        shape = RoundedCornerShape(16.dp),
        color = containerColor,
        shadowElevation = 4.dp
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = text,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = contentColor
                )
            )
        }
    }
}

@Composable
fun CustomExitButton(
    text: String,
    onAction: () -> Unit
) {
    OutlinedButton(
        onClick = onAction,
        modifier = Modifier
            .fillMaxWidth(0.8f)
            .height(60.dp),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
        )
    }
}

@Preview(showSystemUi = true)
@Composable
private fun MainContentPreview() {
    FunnyCombinationTheme {
        MainContent(
            onNavigateToGameScreen = {},
            onNavigateToHighScoreScreen = {},
            onNavigateToPrivacyPolicyScreen = {},
            onExit = {}
        )
    }
}