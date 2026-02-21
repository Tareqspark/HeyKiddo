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
import androidx.compose.material.icons.filled.VolumeOff
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.xnz.heykiddo.data.Category
import com.xnz.heykiddo.data.CategoryType
import com.xnz.heykiddo.data.DataSource
import com.xnz.heykiddo.utils.AssetLoader
import com.xnz.heykiddo.utils.SoundManager

@Composable
fun HomeScreen(navController: NavController) {
    val context = LocalContext.current
    val soundManager = remember { SoundManager(context) }

    Column(modifier = Modifier.fillMaxSize()) {
        // Top bar for sound control
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { soundManager.toggleSound() }) {
                Icon(
                    imageVector = if (soundManager.isSoundEnabled) Icons.Filled.VolumeUp else Icons.Filled.VolumeOff,
                    contentDescription = if (soundManager.isSoundEnabled) "Turn sound off" else "Turn sound on",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(48.dp)
                )
            }
        }

        // Category Grid
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(DataSource.categories) { category ->
                CategoryCard(
                    category = category,
                    onCategoryClick = { clickedCategory ->
                        soundManager.playSound(DataSource.commonAudio.GLOBAL_SOUND_ON) // Play a click sound
                        when (clickedCategory.type) {
                            CategoryType.LEARNING -> navController.navigate("learning/${clickedCategory.id}")
                            CategoryType.QUIZ -> navController.navigate("quiz/${clickedCategory.id}")
                            CategoryType.RHYME -> navController.navigate("rhymes/${clickedCategory.id}")
                        }
                    },
                    context = context // Pass context for AssetLoader
                )
            }
        }
    }
}

@Composable
fun CategoryCard(category: Category, onCategoryClick: (Category) -> Unit, context: Context) {
    Card(
        modifier = Modifier
            .aspectRatio(1f) // Make cards square
            .clickable { onCategoryClick(category) },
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
            // Load image from assets
            val imageBitmap = AssetLoader.loadImageAsset(context, category.iconResId)?.asImageBitmap()
            if (imageBitmap != null) {
                Image(
                    bitmap = imageBitmap,
                    contentDescription = category.name,
                    modifier = Modifier
                        .size(96.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color.LightGray)
                )
            } else {
                // Placeholder if image fails to load
                Box(
                    modifier = Modifier
                        .size(96.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(MaterialTheme.colorScheme.errorContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Text("IMG", color = MaterialTheme.colorScheme.onErrorContainer)
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = category.name,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}
