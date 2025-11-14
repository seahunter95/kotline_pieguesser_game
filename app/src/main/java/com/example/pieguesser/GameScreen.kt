package com.example.pieguesser

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pieguesser.ui.theme.BakeryTheme


// Layout and Background:
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameScreen(
    uiState: GameUiState,
    onGuess: (Char) -> Unit,
    onMessageShown: () -> Unit,
    onBack: () -> Unit,
    onGameOver: (Boolean, String) -> Unit
) {
    val isPreview = LocalInspectionMode.current
    val context = if (!isPreview) LocalContext.current else null

    // Toast logic:
    if (!isPreview) {
        LaunchedEffect(uiState.toastMessage) {
            uiState.toastMessage?.let { msg ->
                Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
                onMessageShown()
            }
        }
    }
    // Logic to end the game:
    LaunchedEffect(uiState.isGameOver) {
        if (uiState.isGameOver) {
            onGameOver(uiState.isWin, uiState.secretWord)
        }
    }
    Box(modifier = Modifier
        .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        // Background:
        Image(
            painter = painterResource(id = R.drawable.gamescreen_background2),
            contentDescription = "Background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // Back button:
        IconButton(
            onClick = onBack,
            modifier = Modifier
                .padding(16.dp, top = 36.dp)
                .align(Alignment.TopStart)
                .background(
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.85f),
                    shape = MaterialTheme.shapes.small
                )
        ) {
            Icon(
                Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                tint = MaterialTheme.colorScheme.onBackground
            )
        }

        // Main content
        GameContent(uiState = uiState, onGuess = onGuess)
    }
}

// Main content of the game:
@Composable
fun GameContent(uiState: GameUiState, onGuess: (Char) -> Unit) {
    var inputText by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth(0.8f)
            .wrapContentSize()
            .background(
                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f),
                shape = RoundedCornerShape(16.dp)
            )
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        PieImage(uiState.attemptsLeft)
        Spacer(modifier = Modifier.height(12.dp))
        MaskedWord(uiState.revealed)
        Spacer(modifier = Modifier.height(16.dp))
        Info(uiState.wrongLetters, uiState.attemptsLeft)
        Spacer(modifier = Modifier.height(16.dp))
        LetterInput(
            inputText = inputText,
            onInputChange = { inputText = it },
            onGuess = onGuess
        )
    }
}


// Pie Image:
@Composable
fun PieImage(attemptsLeft: Int) {
    val resId = when (attemptsLeft.coerceIn(0,6)) {
        6 -> R.drawable.pie_6
        5 -> R.drawable.pie_5
        4 -> R.drawable.pie_4
        3 -> R.drawable.pie_3
        2 -> R.drawable.pie_2
        1 -> R.drawable.pie_1
        else -> R.drawable.pie_0
    }

    Image(
        painter = painterResource(resId),
        contentDescription = "Pie image",
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp)
    )
}

// Hidden word
@Composable
fun MaskedWord(word: String) {
    Text(
        text = word,
        style = MaterialTheme.typography.headlineLarge,
        fontSize = 40.sp
    )
}

// Information re attempts and incorrect guesses:
@Composable
fun Info(wrongLetters: List<Char>, attemptsLeft: Int) {
    Text(
        text = "Wrong: ${wrongLetters.joinToString(", ").uppercase()}",
        fontSize = 30.sp
    )
    Text(
        text = "Attempts left: $attemptsLeft",
        fontSize = 30.sp
    )
}

// User interaction (input box and button):
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LetterInput(inputText: String,
                onInputChange: (String) -> Unit,
                onGuess: (Char) -> Unit)
{
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        val interactionSource = remember { MutableInteractionSource() }
        val isFocused by interactionSource.collectIsFocusedAsState()

        val borderWidth = if (isFocused) 4.dp else 2.dp

        Box(
            modifier = Modifier
                .width(120.dp)
                .border(
                    width = borderWidth,
                    color = MaterialTheme.colorScheme.secondary, // dark brown
                    shape = RoundedCornerShape(8.dp)
                )
                .background(MaterialTheme.colorScheme.background, RoundedCornerShape(8.dp))
        ) {
            OutlinedTextField(
                value = inputText,
                onValueChange = { value: String ->
                    // Keep only first char the user types
                    onInputChange(if (value.length <= 1) {
                        value
                    } else {
                        value.last().toString()
                    })
                },
                modifier = Modifier
                    .width(120.dp)
                    .background(
                        MaterialTheme.colorScheme.background,
                        RoundedCornerShape(12.dp)
                    ),
                singleLine = true,
                keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(onDone = {
                    if (inputText.isNotBlank()) {
                        onGuess(inputText[0])
                        onInputChange("")
                    }
                }),
                textStyle = TextStyle(
                    color = MaterialTheme.colorScheme.onBackground,
                    fontSize = 30.sp,
                    textAlign = TextAlign.Center
                ),
                placeholder = { Text("Letter",
                                fontSize = 30.sp,
                                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f))
                              },
                interactionSource = interactionSource,
                shape = RoundedCornerShape(8.dp),
                )
            }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                val txt = inputText.trim()
                if (txt.isNotEmpty()) {
                    onGuess(txt[0])
                    onInputChange("")
                }
            },
            modifier = Modifier
                .width(150.dp)
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.secondary, // dark brown
                contentColor = MaterialTheme.colorScheme.onPrimary // text color (cream)
            )
        ) {
            Text("Guess",
                style = MaterialTheme.typography.labelMedium
            )
        }
    }
}

// Preview:
@Preview(showBackground = true)
@Composable
fun GameScreenPreview() {
    val fakeUiState = GameUiState(
        secretWord = "apple",
        revealed = "_ p p _ e",
        wrongLetters = listOf('x', 'y'),
        attemptsLeft = 4,
        isGameOver = false,
        isWin = false,
        toastMessage = null
    )

    BakeryTheme {
        GameScreen(
            uiState = fakeUiState,
            onGuess = {},
            onMessageShown = {},
            onBack = {},
            onGameOver = { _, _ -> }
        )
    }
}