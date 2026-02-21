package com.xnz.heykiddo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.xnz.heykiddo.ui.theme.HeyKiddoTheme
import com.xnz.heykiddo.ui.screens.HomeScreen // To be created
import com.xnz.heykiddo.ui.screens.LearningScreen // To be created
import com.xnz.heykiddo.ui.screens.QuizScreen // To be created
import com.xnz.heykiddo.ui.screens.RhymesScreen // To be created

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HeyKiddoTheme {
                val navController = rememberNavController()
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "home",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("home") {
                            HomeScreen(navController = navController)
                        }
                        composable("learning/{categoryId}") { backStackEntry ->
                            val categoryId = backStackEntry.arguments?.getString("categoryId") ?: return@composable
                            LearningScreen(categoryId = categoryId, navController = navController)
                        }
                        composable("quiz/{categoryId}") { backStackEntry ->
                            val categoryId = backStackEntry.arguments?.getString("categoryId") ?: return@composable
                            QuizScreen(categoryId = categoryId, navController = navController)
                        }
                        composable("rhymes/{rhymeId}") { backStackEntry ->
                            val rhymeId = backStackEntry.arguments?.getString("rhymeId") ?: return@composable
                            RhymesScreen(rhymeId = rhymeId, navController = navController)
                        }
                        // Add more destinations as needed
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    HeyKiddoTheme {
        // Since we're using NavHost, the preview of MainActivity isn't straightforward.
        // We'll create separate previews for individual screens.
        Text("Hey Kiddo App")
    }
}
