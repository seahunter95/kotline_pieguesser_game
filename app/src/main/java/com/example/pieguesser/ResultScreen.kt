package com.example.pieguesser

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

// Background and Layout:
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResultScreen(
    isWin: Boolean,
    secretWord: String,
    onPlayAgain: () -> Unit,
    onBackToHome: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        // Background image
        Image(
            painter = painterResource(id = R.drawable.gamescreen_background2),
            contentDescription = "Background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        // Foreground content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            ResultMessage(isWin = isWin, secretWord = secretWord)
            Spacer(modifier = Modifier.height(36.dp))
            ResultActions(onPlayAgain = onPlayAgain, onBackToHome = onBackToHome)
        }
    }
}


// Text shown depending on win/loss:
@Composable
fun ResultMessage(isWin: Boolean, secretWord: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth(0.8f)
            .wrapContentSize()
            .background(
                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.9f),
                shape = RoundedCornerShape(16.dp)
            )
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
    Text(
        text = if (isWin) "You win - have some pie!"
        else "You lost - no pie for you!",
        style = MaterialTheme.typography.headlineLarge,
        textAlign = androidx.compose.ui.text.style.TextAlign.Center
    )
    Text(
        text = if (isWin) "The flavour is $secretWord!"
        else "The flavour was $secretWord.",
        style = MaterialTheme.typography.bodyLarge,
        textAlign = androidx.compose.ui.text.style.TextAlign.Center
    ) }
}


// Buttons:
@Composable
fun ResultActions(onPlayAgain: () -> Unit, onBackToHome: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Button(onClick = onPlayAgain,
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary, // dark brown
                contentColor = MaterialTheme.colorScheme.onPrimary // text color (cream)
            )
        ) {
            Text("Play Again",
                style = MaterialTheme.typography.labelMedium
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onBackToHome,
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.secondary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        ){
            Text("Home",
                style = MaterialTheme.typography.labelMedium
            )
        }
    }
}
