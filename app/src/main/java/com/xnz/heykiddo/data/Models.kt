package com.xnz.heykiddo.data

enum class CategoryType {
    LEARNING,
    QUIZ,
    RHYME
}

data class Category(
    val id: String,
    val name: String,
    val iconResId: String, // Filename of the icon in assets/icons
    val type: CategoryType
)

data class LearningItem(
    val id: String,
    val name: String,
    val imageResId: String, // Filename of the image in assets/category_id/
    val audioResId: String // Filename of the audio in assets/category_id/
)

data class QuizOption(
    val id: String, // Corresponds to LearningItem.id
    val imageResId: String // Filename of the image for this option
)

data class QuizQuestion(
    val id: String,
    val categoryId: String,
    val questionAudioResId: String, // Audio filename for the question (e.g., "what_is_this.mp3")
    val correctAnswerId: String, // ID of the correct LearningItem
    val options: List<QuizOption>
)

data class Rhyme(
    val id: String,
    val title: String,
    val lyrics: List<String>,
    val imageResId: String, // Filename of the main image for the rhyme
    val audioResId: String // Filename of the full audio for the rhyme
)
