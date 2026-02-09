package com.project.funnycombination.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.project.funnycombination.presentation.game.GameScreen
import com.project.funnycombination.presentation.gameover.GameOverScreen
import com.project.funnycombination.presentation.highscore.HighScoreScreen
import com.project.funnycombination.presentation.menu.MainScreen
import com.project.funnycombination.presentation.privacy.PrivacyPolicyScreen
import com.project.funnycombination.presentation.splash.SplashScreen

@Composable
fun AppNavHost(
    onExit: () -> Unit,
    modifier: Modifier = Modifier
) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = SplashRoute,
        modifier = modifier
    ) {

        composable<SplashRoute> {
            SplashScreen(
                navigateToMainScreen = {
                    navController.navigate(MainRoute) {
                        popUpTo(0)
                    }
                }
            )
        }

        composable<MainRoute> {
            MainScreen(
                navigateToGameScreen = {
                    navController.navigate(GameRoute)
                },
                navigateToHighScoreScreen = {
                    navController.navigate(HighScoreRoute)
                },
                navigateToPrivacyPolicyScreen = {
                    navController.navigate(PrivacyPolicyRoute)
                },
                exit = onExit
            )
        }

        composable<GameRoute> {
            GameScreen(
                onGameOver = { score, isNewRecord ->
                    navController.navigate(GameOverRoute(score, isNewRecord)) {
                        popUpTo(GameRoute) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable<HighScoreRoute> {
            HighScoreScreen()
        }

        composable<GameOverRoute> {
            GameOverScreen(
                navigateToGameScreen = {
                    navController.navigate(GameRoute) {
                        popUpTo(MainRoute)
                    }
                },
                navigateToMenu = {
                    navController.navigate(MainRoute) {
                        popUpTo(MainRoute) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable<PrivacyPolicyRoute> {
            PrivacyPolicyScreen()
        }

    }

}