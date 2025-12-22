package com.example.anew


import android.content.Context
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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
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
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.DataManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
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
    val navController = rememberNavController()

    val context = LocalContext.current.applicationContext

    val dataManager = remember { DataManager(context) }





    NavHost(navController, startDestination = "screen1") {

        composable("screen1") {
            PlayerScreen(
                playerNumber = 1,
                navController = navController,
                dataManager = dataManager,
                onNextDestination = "screen2"
            )
        }

        composable("screen2") {
            PlayerScreen(
                playerNumber = 2,
                navController = navController,
                dataManager = dataManager,
                onNextDestination = "screen3"
            )
        }

        composable("screen3") {
            FinalScreen(
                navController = navController,
                dataManager = dataManager
            )
        }

        composable("history") {
            JokeHistoryScreen(context)
        }
    }



}

@Composable
fun PlayerScreen(
    playerNumber: Int,
    navController: NavController,
    dataManager: DataManager,
    onNextDestination: String
) {
    val words = listOf(
        "rambunctious", "pumpkin", "goblin machine", "bride",
        "prime", "chuck", "grandma", "table",
        "chair", "phone", "book", "shoes",
        "apple", "bread", "milk", "coffee", "sandwich",
        "school", "work", "bus", "park", "homework",
        "friend", "teacher", "happy", "tired", "laugh",
        "abundant", "zephyr", "catalyst", "quixotic", "ephemeral",
        "labyrinth", "breeze", "dazzle", "frostbite", "gargoyle",
        "hologram", "inkling", "jovial", "kaleidoscope", "luminous",
        "mystic", "nostalgia", "obsidian", "paradox", "quarantine",
        "resonance", "serendipity", "tranquil", "ubiquitous", "vortex",
        "whimsical", "xenial", "yearning", "zenith", "azure",
        "blizzard", "cascade", "dolphin", "ember", "fern",
        "glimmer", "harbor", "illusion", "jungle", "keystone",
        "labyrinthine", "meadow", "nectar", "oasis", "pebble",
        "quartz", "ripple", "saffron", "tapestry", "umbra",
        "verdant", "wavelength", "xylophone", "yonder", "zealous",
        "alchemy", "butterfly", "crescendo", "drizzle", "equinox",
        "firefly", "galaxy", "horizon", "incandescent", "jigsaw",
        "kingfisher", "lullaby", "moonbeam", "nightfall", "orchid",
        "prairie", "quiver", "rhapsody", "silhouette", "thunder",
        "unison", "voyager", "whisper", "xenophobia", "yesterday",
        "zengarden", "apricot", "balloon", "cinnamon", "dandelion",
        "echo", "figment", "grove", "harvest", "ignite",
        "jubilant", "kindle", "labyrinths", "marigold", "nebula",
        "opal", "pendulum", "quasar", "rendezvous", "sapphire",
        "tremor", "umbrella", "vying", "whirlpool", "xenolith",
        "yukon", "zodiac", "anthem", "boulder", "comet",
        "driftwood", "evergreen", "fjord", "glisten", "hearth",
        "indigo", "jasper", "krypton", "lagoon", "marathon",
        "nocturne", "orbital", "pinnacle", "quill", "radiant",
        "spectrum", "tempest", "utopia", "vista", "wyrd",
        "xylem", "yearling", "zeppelin", "apex", "brook",
        "canyon", "dusk", "emberglow", "fable", "glacier",
        "hush", "inkpot", "journey", "keystone", "lattice",
        "monolith", "nirvana", "oracle", "puzzle", "quench",
        "riddle", "solstice", "tribute", "unravel", "valiant",
        "wanderer", "xenodochial", "yodel", "zeitgeist", "arcane",
        "basilisk", "cobblestone", "dynamo", "eclipse", "fervent",
        "gallivant", "harbinger", "illusionist", "jargon", "kinetic"
    )
    val jokeSetups = listOf(
        "A group of penguins walk into a bar and...",
        "A group of robots walk into a bar and...",
//        "My sex life is like...",
        "The problem with my love life is that I can’t find a good...",
        "The best ship is a...",
        "Life is like a vending machine, because...",
        "I tried to teach my cat to dance, but...",
        "The strangest thing I found in my grandma’s attic was...",
        "On my first day as a superhero, I...",
        "The worst thing to say on a first date is...",
        "My cooking is like...",
        "If animals could talk, my dog would say...",
        "The last thing you want to hear from a fortune cookie is...",
        "Life is like a buffet because...",
        "I just discovered what planking is and...",
        "The most awkward place to run into your ex is...",
        "My new invention solves the problem of...",
        "The last person I expected to see at the party was...",
        "My morning routine is basically...",
        "If aliens visited Earth, the first thing they’d notice is...",
        "The most useless superpower is...",
        "The strangest law I accidentally broke was...",
        "The weirdest thing I’ve ever eaten is...",
        "The best prank I ever pulled involved...",
        "If I were a ghost, the first thing I’d haunt is...",
        "The most embarrassing thing that happened at work was...",
        "My secret talent is...",
        "The one thing I can never remember is...",
        "The worst slogan for a dentist would be...",
        "My last online order was a disaster because...",
        "The most bizarre advice I ever received was...",
        "The one job robots should never take over is...",
        "The strangest combination of foods I like is...",
        "The best way to ruin a quiet library is...",
        "If I could swap lives with anyone for a day, it would be...",
        "The weirdest hobby I’ve ever tried is..."
    )


    var prompt by rememberSaveable { mutableStateOf(jokeSetups.random()) }
    var keyword by rememberSaveable { mutableStateOf(words.random()) }
    var userInput by rememberSaveable { mutableStateOf("") }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .background(Color.Gray)
            .fillMaxSize()
    ) {
        Text("Player $playerNumber", fontSize = 24.sp)
        Spacer(Modifier.height(24.dp))

        Text(prompt, fontSize = 20.sp)
        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = userInput,
            onValueChange = { userInput = it },
            label = { Text("Your answer") }
        )

        Spacer(Modifier.height(16.dp))
        Text("Keyword: $keyword")

        Button(onClick = { userInput += keyword }) {
            Text("Add Keyword")
        }

        Spacer(Modifier.height(24.dp))

        Button(
            enabled = userInput.contains(keyword),
            onClick = {
                val fullJoke = "$prompt $userInput"
                dataManager.saveJoke(playerNumber, fullJoke)

                if (playerNumber == 2) {
                    dataManager.saveRoundToHistory()
                }

                navController.navigate(onNextDestination)


            }
        ) {
            Text("Next")
        }



    }
}




@Composable
fun FinalScreen(
    navController: NavController,
    dataManager: DataManager
) {
    var selected by remember { mutableStateOf<Int?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Which joke is better?", fontSize = 28.sp)
        Spacer(Modifier.height(24.dp))

        JokeOption(
            text = dataManager.player1Joke,
            onClick = { selected = 1 }
        )

        Spacer(Modifier.height(16.dp))

        JokeOption(
            text = dataManager.player2Joke,
            onClick = { selected = 2 }
        )

        Spacer(Modifier.height(24.dp))

        if (selected != null) {
            Text("Player $selected wins!", fontSize = 22.sp)
        }

        Spacer(Modifier.height(32.dp))

        Button(
            onClick = { navController.navigate("history") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("View All Jokes")
        }
    }
}

@Composable
fun JokeOption(
    text: String,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Text(text, fontSize = 18.sp)
    }
}


@Composable
fun JokeHistoryScreen(context: Context) {
    var jokes by remember { mutableStateOf(listOf<String>()) }

    LaunchedEffect(Unit) {
        jokes = JokeDataStore.loadJokes(context)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {



        Spacer(Modifier.height(48.dp))
        Text("All Jokes", fontSize = 28.sp)
        Spacer(Modifier.height(16.dp))

        if (jokes.isEmpty()) {
            Text("No jokes created", fontSize = 18.sp)
        } else {
            LazyColumn {
                items(jokes) { joke ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    ) {
                        Text(joke, modifier = Modifier.padding(8.dp))
                    }
                }
            }
        }

        Spacer(Modifier.height(24.dp))

        Button(
            onClick = {
                // Clear jokes in a coroutine
                CoroutineScope(Dispatchers.IO).launch {
                    JokeDataStore.clearJokes(context)
                    val cleared = JokeDataStore.loadJokes(context)
                    withContext(Dispatchers.Main) {
                        jokes = cleared
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Reset All Jokes")
        }
    }
}



