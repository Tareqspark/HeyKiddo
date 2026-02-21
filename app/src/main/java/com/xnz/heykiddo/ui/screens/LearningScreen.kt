package com.xnz.heykiddo.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.xnz.heykiddo.data.DataSource
import com.xnz.heykiddo.data.LearningItem
import com.xnz.heykiddo.utils.AssetLoader
import com.xnz.heykiddo.utils.SoundManager
import kotlin.math.abs

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LearningScreen(categoryId: String, navController: NavController) {
    val context = LocalContext.current
    val soundManager = remember { SoundManager(context) }
    val learningItems = remember(categoryId) {
        DataSource.learningItems[categoryId] ?: emptyList()
    }

    if (learningItems.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("No learning items for this category.")
        }
        return
    }

    var currentIndex by remember { mutableStateOf(0) }
    val currentItem = learningItems[currentIndex]

    // Play sound when item changes or screen is entered
    DisposableEffect(currentItem) {
        soundManager.playSound(currentItem.audioResId)
        onDispose {
            soundManager.stopCurrentSound()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = currentItem.name) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            )
        },
        modifier = Modifier.fillMaxSize()
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(MaterialTheme.colorScheme.background)
                .pointerInput(Unit) {
                    detectDragGestures(
                        onDragEnd = {
                            // This is a simplified swipe detection. For more robust detection,
                            // consider tracking the drag amount over time.
                            // For now, let's just allow navigating with simple tap for demonstration.
                        },
                        onDrag = { change, dragAmount ->
                            change.consume() // Consume the event to prevent parent scrolling
                            // Simple swipe detection based on horizontal drag
                            if (abs(dragAmount.x) > abs(dragAmount.y) && abs(dragAmount.x) > 50f) { // Threshold for a swipe
                                if (dragAmount.x < 0) { // Swiped left
                                    if (currentIndex < learningItems.size - 1) {
                                        currentIndex++
                                    }
                                } else { // Swiped right
                                    if (currentIndex > 0) {
                                        currentIndex--
                                    }
                                }
                            }
                        }
                    )
                }
                .pointerInput(Unit) {
                    detectTapGestures(onTap = { soundManager.playSound(currentItem.audioResId) })
                },
            contentAlignment = Alignment.Center
        ) {
            val imageBitmap = AssetLoader.loadImageAsset(context, currentItem.imageResId)?.asImageBitmap()
            if (imageBitmap != null) {
                Image(
                    bitmap = imageBitmap,
                    contentDescription = currentItem.name,
                    modifier = Modifier.fillMaxSize(0.9f) // Fill most of the screen
                )
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxSize(0.9f)
                        .background(Color.Gray),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Image Missing", color = Color.White)
                }
            }
        }
    }
}
