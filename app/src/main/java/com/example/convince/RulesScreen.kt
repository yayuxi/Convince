package com.example.convince

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun RulesScreen(navController: NavController) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {

        Image(
            painter = painterResource(id = R.drawable.background),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Simple Game!\n You get a question,\n you choose your side,\n convince the other players to go to your side,\n the side with least people have to drink.\n\n" +
                    "This game is a non political debate game,\n it is the most fun when overplaying the debate. ",
                color = Color.Red,
                fontFamily = ComicSans)

            Spacer(modifier = Modifier.height(20.dp))

            Button(onClick = { navController.navigate("advanced") }) {
                Text("Advanced")
            }

            Button(onClick = { navController.popBackStack() }) {
                Text("Back")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewRules() {
    RulesScreen(navController = rememberNavController())
}