package com.example.musictutor

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.*
import androidx.navigation.compose.*
import com.example.musictutor.ui.theme.MusicTutorTheme
import android.content.Intent
import android.util.Log
import com.example.musictutor.activities.QuizActivity
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.room.Room
import com.example.musictutor.activities.OptionsActivity


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MusicTutorTheme {
                AppNavigation()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val context = LocalContext.current
    val currentTitle = remember { mutableStateOf("Music Tutor") }

    LaunchedEffect(navController) {
        navController.addOnDestinationChangedListener { _, destination, _ ->
            currentTitle.value = when (destination.route) {
                "main" -> "Music Tutor"
                "quiz" -> "Quiz"
                "options" -> "Options"
                else -> "Music Tutor"
            }
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text(currentTitle.value) })
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = "main",
            modifier = Modifier.padding(paddingValues)
        ) {
            composable("main") { MainScreen(navController) }

            // Khi vào "quiz", mở QuizActivity và quay lại màn hình chính
            composable("quiz") {
                LaunchedEffect(Unit) {
                    val intent = Intent(context, QuizActivity::class.java)
                    context.startActivity(intent)
                    navController.popBackStack()
                }
            }

            composable("options") {
                LaunchedEffect(Unit) {
                    val intent = Intent(context, OptionsActivity::class.java)
                    context.startActivity(intent)
                    navController.popBackStack()
                }
            }
        }
    }
}

@Composable
fun MainScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp) // Giữ khoảng cách an toàn
            .padding(top = 56.dp), // Tránh bị che bởi TopAppBar
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Button(onClick = { navController.navigate("quiz") }) {
            Text("Start Quiz")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { navController.navigate("options") }) {
            Text("Go to Options")
        }
    }
}
