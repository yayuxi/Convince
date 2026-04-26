package com.example.convince

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily


val ComicSans = FontFamily(
    Font(R.font.comic_sans)
)
@Composable
fun GameScreen(navController: NavController) {
    val context = LocalContext.current
    val questions = remember { loadQuestions(context) }
    var current by remember { mutableStateOf<DebateQuestion?>(null) }

    fun nextQuestion() {
        if (questions.isNotEmpty()) {
            current = questions.random()
        }
    }


    LaunchedEffect(Unit) {
        nextQuestion()
    }

    Box(modifier = Modifier.fillMaxSize()) {

        Image(
            painter = painterResource(id = R.drawable.background),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(current?.let { generatePrompt(it) } ?: "Loading...",
                color = Color.Blue,
                fontFamily = ComicSans
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(onClick = { nextQuestion() }) {
                Text("Next Question")
            }

            Spacer(modifier = Modifier.height(10.dp))

            Button(onClick = { navController.popBackStack() }) {
                Text("Back")
            }
        }
    }
}
