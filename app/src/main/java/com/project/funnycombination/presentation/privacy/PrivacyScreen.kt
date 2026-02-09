package com.project.funnycombination.presentation.privacy

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.project.funnycombination.R
import com.project.funnycombination.ui.theme.FunnyCombinationTheme

@Composable
fun PrivacyPolicyScreen() {
    PrivacyPolicyContent()
}

@Composable
fun PrivacyPolicyContent() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = stringResource(R.string.privacy_policy_placeholder),
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp
        )
    }

}

@Preview(showSystemUi = true)
@Composable
private fun PrivacyPolicyContentPreview() {
    FunnyCombinationTheme {
        PrivacyPolicyContent()
    }
}