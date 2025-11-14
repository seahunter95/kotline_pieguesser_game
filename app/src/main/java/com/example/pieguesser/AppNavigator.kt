package com.example.pieguesser

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigator() {
    val navController = rememberNavController()
    val viewModel: PieViewModel = viewModel()

    NavHost(navController = navController, startDestination = "home") {
        // Home screen route
        composable("home") {
            HomeScreen(
                onPlayClicked = {
                    viewModel.startNewGame()
                    navController.navigate("game")
                }
            )
        }

        // Game screen route
        composable("game") {
            GameScreen(
                uiState = viewModel.uiState,
                onGuess = { ch -> viewModel.guessLetter(ch) },
                onMessageShown = { viewModel.clearMessage() },
                onBack = { navController.navigate("home") {
                    popUpTo("home") { inclusive = true }
                } },
                onGameOver = { isWin, secretWord ->
                    navController.navigate("result/$isWin/$secretWord")
                }
            )
        }


        // Result Screen route
        composable("result/{isWin}/{secretWord}") { backStackEntry ->
            val isWin = backStackEntry.arguments?.getString("isWin")?.toBoolean() ?: false
            val secretWord = backStackEntry.arguments?.getString("secretWord") ?: "Unknown"

            ResultScreen(
                isWin = isWin,
                secretWord = secretWord,
                onPlayAgain = {
                    viewModel.startNewGame()
                    navController.navigate("game") {
                        popUpTo("result/{isWin}/{secretWord}") { inclusive = false }
                    }
                },
                onBackToHome = {
                    navController.popBackStack("home", inclusive = false)
                }
            )
        }
    }
}
