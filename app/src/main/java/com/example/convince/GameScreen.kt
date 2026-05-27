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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp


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
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(60.dp))

            // QUESTION TITLE
            Text(
                text = current?.question ?: "Loading...",
                color = Color.Blue,
                fontFamily = ComicSans,
                fontSize = 32.sp,
                lineHeight = 40.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(50.dp))

            // CHOICES
            current?.choices?.forEach { choice ->

                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.8f)
                        .padding(vertical = 8.dp)
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        text = choice,
                        color = Color.Black,
                        fontFamily = ComicSans,
                        fontSize = 24.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = { nextQuestion() },
                modifier = Modifier.fillMaxWidth(0.7f)
            ) {
                Text(
                    "Next Question",
                    fontFamily = ComicSans
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = { navController.popBackStack() },
                modifier = Modifier.fillMaxWidth(0.5f)
            ) {
                Text(
                    "Back",
                    fontFamily = ComicSans
                )
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewGame() {
    val fakeQuestion = DebateQuestion(
        question = "What is the best food?",
        choices = listOf("Pizza", "Burgers", "Tacos")
    )

    GameScreenPreviewContent(fakeQuestion)
}


@Composable
fun GameScreenPreviewContent(question: DebateQuestion) {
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
            Text(generatePrompt(question),
                color = Color.Blue,
                fontFamily = ComicSans)

            Spacer(modifier = Modifier.height(50.dp))

            Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.Bottom, horizontalAlignment = Alignment.CenterHorizontally){
                Button(onClick = { }) {
                    Text("Next Question")
                }

                Spacer(modifier = Modifier.height(10.dp))

                Button(onClick = { }) {
                    Text("Back")
                }
            }
        }
    }
}