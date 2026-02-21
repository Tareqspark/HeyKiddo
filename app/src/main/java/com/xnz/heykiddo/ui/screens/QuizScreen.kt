package com.xnz.heykiddo.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.xnz.heykiddo.data.DataSource
import com.xnz.heykiddo.data.QuizOption
import com.xnz.heykiddo.data.QuizQuestion
import com.xnz.heykiddo.utils.AssetLoader
import com.xnz.heykiddo.utils.SoundManager

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(categoryId: String, navController: NavController) {
    val context = LocalContext.current
    val soundManager = remember { SoundManager(context) }
    val quizQuestions = remember(categoryId) {
        DataSource.quizQuestions[categoryId] ?: emptyList()
    }

    if (quizQuestions.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("No quiz questions for this category.")
        }
        return
    }

    var currentQuestionIndex by remember { mutableStateOf(0) }
    val currentQuestion = quizQuestions[currentQuestionIndex]
    var selectedOptionId by remember { mutableStateOf<String?>(null) }
    var isCorrect by remember { mutableStateOf<Boolean?>(null) }

    // Play question audio when question changes or screen is entered
    DisposableEffect(currentQuestion) {
        soundManager.playSound(currentQuestion.questionAudioResId)
        onDispose {
            soundManager.stopCurrentSound()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Quiz Time!") },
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceAround
        ) {
            // Question Indicator (optional - for now just text)
            Text(
                text = "Question ${currentQuestionIndex + 1} / ${quizQuestions.size}",
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            // Options Grid
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(8.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(currentQuestion.options) { option ->
                    QuizOptionCard(
                        option = option,
                        isSelected = (selectedOptionId == option.id),
                        isCorrect = isCorrect,
                        onClick = { clickedOptionId ->
                            if (selectedOptionId == null) { // Only allow selection if not already answered
                                selectedOptionId = clickedOptionId
                                isCorrect = (clickedOptionId == currentQuestion.correctAnswerId)
                                if (isCorrect == true) {
                                    soundManager.playSound(DataSource.commonAudio.CORRECT_ANSWER) {
                                        // Move to next question after sound plays
                                        currentQuestionIndex = (currentQuestionIndex + 1) % quizQuestions.size
                                        selectedOptionId = null
                                        isCorrect = null
                                    }
                                } else {
                                    soundManager.playSound(DataSource.commonAudio.WRONG_ANSWER)
                                }
                            }
                        },
                        context = context
                    )
                }
            }
        }
    }
}

@Composable
fun QuizOptionCard(
    option: QuizOption,
    isSelected: Boolean,
    isCorrect: Boolean?,
    onClick: (String) -> Unit,
    context: Context
) {
    val cardBackgroundColor = when {
        isSelected && isCorrect == true -> Color.Green.copy(alpha = 0.7f)
        isSelected && isCorrect == false -> Color.Red.copy(alpha = 0.7f)
        else -> MaterialTheme.colorScheme.surface
    }
    val borderColor = when {
        isSelected && isCorrect == true -> Color.Green
        isSelected && isCorrect == false -> Color.Red
        isSelected -> MaterialTheme.colorScheme.primary
        else -> Color.Transparent
    }

    Card(
        modifier = Modifier
            .aspectRatio(1f) // Make cards square
            .clickable(enabled = isCorrect == null) { onClick(option.id) }
            .background(cardBackgroundColor, RoundedCornerShape(16.dp))
            .clip(RoundedCornerShape(16.dp))
            .padding(4.dp) // For border effect
            .background(borderColor, RoundedCornerShape(16.dp)), // Border effect
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            val imageBitmap = AssetLoader.loadImageAsset(context, option.imageResId)?.asImageBitmap()
            if (imageBitmap != null) {
                Image(
                    bitmap = imageBitmap,
                    contentDescription = null, // Content description for quiz options might be complex
                    modifier = Modifier
                        .fillMaxSize(0.8f)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color.LightGray)
                )
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxSize(0.8f)
                        .clip(RoundedCornerShape(8.dp))
                        .background(MaterialTheme.colorScheme.errorContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Text("IMG", color = MaterialTheme.colorScheme.onErrorContainer)
                }
            }
        }
    }
}
