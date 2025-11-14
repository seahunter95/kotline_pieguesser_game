package com.example.pieguesser

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import kotlin.random.Random

data class GameUiState(
    val secretWord: String = "",
    val revealed: String = "",
    val wrongLetters: List<Char> = emptyList(),
    val attemptsLeft: Int = 6,
    val isGameOver: Boolean = false,
    val isWin: Boolean = false,
    val toastMessage: String? = null
)

class PieViewModel : ViewModel() {

    private val maxAttempts = 6

    // Pie flavour list
    private val flavors = listOf(
        "apple", "pumpkin", "cherry", "blueberry", "peach",
        "lemon", "strawberry", "banana", "key lime", "pecan"
    )

    // Variable watched by Compose which holds all the game information
    var uiState by mutableStateOf(GameUiState())
        private set

    // Internal mutable structures
    private var secretWordInternal: String = ""
    private var revealedChars: CharArray = charArrayOf()
    private val wrongGuesses = mutableSetOf<Char>()
    private val correctGuesses = mutableSetOf<Char>()
    private var attemptsLeftInternal = maxAttempts

    // Runs every time you create an instance of this view model:
    init {
        startNewGame()
    }

        // Resets the game - Choose a new secret word and reset all state (previous guesses, etc)
        fun startNewGame() {
            secretWordInternal = flavors[Random.nextInt(flavors.size)].lowercase()
            revealedChars =
                CharArray(secretWordInternal.length) {
                    if (secretWordInternal[it] == ' ') { // If the word has a space in it, keep the space, don't make it an _
                        ' '
                    } else {
                        '_'
                    } }
            wrongGuesses.clear()
            correctGuesses.clear()
            attemptsLeftInternal = maxAttempts
            updateUiState(clearMessage = true) // wipes any old messages from the screen
        }

        // User guesses a letter
        fun guessLetter(rawChar: Char) {
            val letter = rawChar.lowercaseChar()
            // Ignore non-letters
            if (!letter.isLetter()) {
                emitMessage("Please enter a letter A–Z")
                return
            }
            // Ignore duplicates
            if (letter in wrongGuesses || letter in correctGuesses) {
                emitMessage("You already guessed '$letter'")
                return
            }
            // Check if the guess is correct
            if (secretWordInternal.contains(letter, ignoreCase = true)) {
                for (i in secretWordInternal.indices) {
                    if (secretWordInternal[i].lowercaseChar() == letter) {
                        revealedChars[i] = secretWordInternal[i]
                    }
                }
                correctGuesses.add(letter)
            } else {
                wrongGuesses.add(letter)
                attemptsLeftInternal--
            }

            checkEndConditions()
        }

        private fun checkEndConditions() {
            val won = !revealedChars.contains('_')
            val lost = attemptsLeftInternal <= 0

            when {
                won ->  updateUiState(
                    isGameOver = true,
                    isWin = true
                )
                lost -> updateUiState(
                    isGameOver = true,
                    isWin = false
                )
                else -> updateUiState()
            }
        }

        private fun updateUiState(
            isGameOver: Boolean = false,
            isWin: Boolean = false,
            message: String? = null,
            clearMessage: Boolean = false
        ) {
            val revealedString = revealedChars.joinToString(" ")
            uiState = GameUiState(
                secretWord = if (isGameOver) secretWordInternal else secretWordInternal, // keep secret for now
                revealed = revealedString,
                wrongLetters = wrongGuesses.toList().sorted(),
                attemptsLeft = attemptsLeftInternal,
                isGameOver = isGameOver,
                isWin = isWin,
                toastMessage = if (clearMessage) null else message
            )
        }

        // One-off message: used for short notifications
        private fun emitMessage(message: String) {
            uiState = uiState.copy(toastMessage = message)
        }

        // Let the UI clear the one-off message after showing it
        fun clearMessage() {
            uiState = uiState.copy(toastMessage = null)
        }
}