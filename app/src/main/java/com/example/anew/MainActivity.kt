package com.example.anew


import android.os.Bundle
import android.widget.Space
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.DataManager
import java.nio.file.WatchEvent
import kotlin.random.Random




class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MainLayout()
        }
    }
}


@Composable
fun MainLayout() {
    val dataManager : DataManager = viewModel()
    val navigationController = rememberNavController()


    NavHost(navController = navigationController, startDestination = "screen1") {
        composable("screen1") {


            Screen1Layout(navController = navigationController, dataManager = dataManager)

        }
        composable(

            route = "screen2/{data}",
            arguments = listOf(navArgument("data") {
                type = NavType.IntType
            })
        ) { previousScreen ->
            val passedNum = previousScreen.arguments?.getInt("data") ?: 0
            Screen2Layout(navController = navigationController, passedNum,dataManager = dataManager)
        }

        composable(
            route = "screen3/{userText}",
            arguments = listOf(navArgument("userText") {
                type = NavType.StringType
            })
        ) { previousScreen ->
            val passedString = previousScreen.arguments?.getString("userText") ?: ""
            Screen3Layout(navController = navigationController, passedString,dataManager=dataManager)
        }
    }
}



@Composable
fun Screen1Layout(navController: NavController, dataManager: DataManager) {
    val context = LocalContext.current
    val dataManager : DataManager = viewModel()
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .background(Color.Gray)
            .fillMaxSize()
    ) {
        val jokeSetups = listOf(
            "A group of penguins walk into a bar and...",
            "A group of robots walk into a bar and...",
            "My sex life is like...",
            "The problem with my love life is that I can’t find a good...",
            "The best ship is a...",
            "Life is like a vending machine, because...",
            "You know, there are no right or wrong answers in Quiplash, except for this one...",
            "It’s a tough crowd, but I’ll tell you one thing about the buffet...",
            "I just discovered what planking is...",
            "The worst thing to say on a first date is...",
            "The strangest thing to find in your grandma’s attic is...",
            "The one job robots should never take over is...",
            "The most awkward place to run into your ex is...",
            "The last thing you’d expect to hear from a fortune cookie is...",
            "The worst possible slogan for a dentist is..."
        )

        val words = listOf(
            "rambunctious", "pumpkin", "goblin machine", "bride",
            "prime", "chuck", "grandma", "table",
            "chair", "phone", "book", "shoes",
            "apple", "bread", "milk", "coffee", "sandwich",
            "school", "work", "bus", "park", "homework",
            "friend", "teacher", "happy", "tired", "laugh"
        )






        var prompt by rememberSaveable { mutableStateOf(jokeSetups[Random.nextInt(jokeSetups.size)]) }

        var keyword by rememberSaveable {mutableStateOf(words[Random.nextInt(words.size)])}

        var userInput by rememberSaveable { mutableStateOf("") }




        Text(text = "Player 1:", fontSize = 24.sp)
        Spacer(Modifier.height(50.dp))

        Text(text = "Prompt:", fontSize = 24.sp)
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = prompt, fontSize = 24.sp)
        Button(
            onClick = {
                prompt = jokeSetups[Random.nextInt(jokeSetups.size)]
            }
        ) {
            Text(text = "New Prompt", fontSize = 24.sp)
        }

        OutlinedTextField(
            value = userInput,
            onValueChange = { newText ->
                userInput = newText
            },
            label = { Text("Enter text here") },
            placeholder = { Text("Type something...") }
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Key Word: $keyword", fontSize = 24.sp)
        Button(
            onClick = {
                userInput = userInput +keyword
            }
        ) {
            Text(text = "Add Key Word", fontSize = 24.sp)
        }
    }
}

@Composable
fun Screen2Layout(navController: NavController, dataManager: DataManager) {
    val context = LocalContext.current
    val dataManager : DataManager = viewModel()
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .background(Color.Gray)
            .fillMaxSize()
    ) {
        val jokeSetups = listOf(
            "A group of penguins walk into a bar and...",
            "A group of robots walk into a bar and...",
            "My sex life is like...",
            "The problem with my love life is that I can’t find a good...",
            "The best ship is a...",
            "Life is like a vending machine, because...",
            "You know, there are no right or wrong answers in Quiplash, except for this one...",
            "It’s a tough crowd, but I’ll tell you one thing about the buffet...",
            "I just discovered what planking is...",
            "The worst thing to say on a first date is...",
            "The strangest thing to find in your grandma’s attic is...",
            "The one job robots should never take over is...",
            "The most awkward place to run into your ex is...",
            "The last thing you’d expect to hear from a fortune cookie is...",
            "The worst possible slogan for a dentist is..."
        )

        val words = listOf(
            "rambunctious", "pumpkin", "goblin machine", "bride",
            "prime", "chuck", "grandma", "table",
            "chair", "phone", "book", "shoes",
            "apple", "bread", "milk", "coffee", "sandwich",
            "school", "work", "bus", "park", "homework",
            "friend", "teacher", "happy", "tired", "laugh"
        )






        var prompt by rememberSaveable { mutableStateOf(jokeSetups[Random.nextInt(jokeSetups.size)]) }

        var keyword by rememberSaveable {mutableStateOf(words[Random.nextInt(words.size)])}

        var userInput by rememberSaveable { mutableStateOf("") }




        Text(text = "Player 1:", fontSize = 24.sp)
        Spacer(Modifier.height(50.dp))

        Text(text = "Prompt:", fontSize = 24.sp)
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = prompt, fontSize = 24.sp)
        Button(
            onClick = {
                prompt = jokeSetups[Random.nextInt(jokeSetups.size)]
            }
        ) {
            Text(text = "New Prompt", fontSize = 24.sp)
        }

        OutlinedTextField(
            value = userInput,
            onValueChange = { newText ->
                userInput = newText
            },
            label = { Text("Enter text here") },
            placeholder = { Text("Type something...") }
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Key Word: $keyword", fontSize = 24.sp)
        Button(
            onClick = {
                userInput = userInput +keyword
            }
        ) {
            Text(text = "Add Key Word", fontSize = 24.sp)
        }
    }
}


@Composable
fun Screen2Layout(navController: NavController, numFromScreen1: Int,dataManager: DataManager) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .background(Color.Gray)
            .fillMaxSize()
    ) {
        var textFieldValue by rememberSaveable { mutableStateOf("") }

        TextField(
            value = textFieldValue,
            onValueChange = {
                textFieldValue = it
            }
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Num: $numFromScreen1", fontSize = 36.sp)
        Spacer(modifier = Modifier.height(32.dp))
        Text(text = "Screen 2", fontSize = 24.sp)
        Button(
            onClick = {
                navController.navigate("screen3/$textFieldValue")
            }
        ) {
            Text(text = "Go to Screen 3", fontSize = 24.sp)
        }
    }
}


@Composable
fun Screen3Layout(navController: NavController, textFromScreen2: String,dataManager: DataManager) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .background(Color.Gray)
            .fillMaxSize()
    ) {
        var switchOn by remember { mutableStateOf(false) }
        Text(text = textFromScreen2, fontSize = 36.sp)
        Spacer(modifier = Modifier.height(32.dp))
        Text(text = "Screen 3", fontSize = 24.sp)
        Button(
            onClick = {
                navController.popBackStack()
            }
        ) {
            Text(text = "Back", fontSize = 24.sp)
        }
        Spacer(modifier = Modifier.height(32.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Gray Mode: ", fontSize = 24.sp)
            Switch(
                checked = switchOn,
                onCheckedChange = { updatedSwitchState ->
                    switchOn = updatedSwitchState
                }
            )
        }
    }
}
