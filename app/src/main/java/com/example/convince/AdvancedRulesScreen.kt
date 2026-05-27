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
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun AdvancedRulesScreen(navController: NavController) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {

        Image(
            painter = painterResource(id = R.drawable.background),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("The rules are only a recommendation of how to play the game,\n don't be sorry about making your own rules!\n" +
                    "That being said, if the base rules aren't fun enough,\n then these additional rules might help kickstarting the fun.\n" +
                    "You can choose any number of rules to add.\n" +
                    "\t1. Force people to take a side, then they have to advocate for that side,\n now people choose side not of what they think is best,\n but the side with the best speech.\n" +
                    "\t2. Change the tone, eg. someone acts like they are a pirate, \n another sings, and a third uses a different accent.\n It could also be acting like other people eg. The American President.",
                    color = Color.Red,
                    fontFamily = ComicSans)

            Spacer(modifier = Modifier.height(20.dp))

            Button(onClick = { navController.popBackStack() }) {
                Text("Back")
            }
        }
    }
}