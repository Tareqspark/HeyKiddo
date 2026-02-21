package com.xnz.heykiddo.data

object DataSource {

    val commonAudio = object {
        const val CORRECT_ANSWER = "common_audio/correct_answer.mp3"
        const val WRONG_ANSWER = "common_audio/wrong_answer.mp3"
        const val WHAT_IS_THIS = "common_audio/question_what_is_this.mp3"
        const val GLOBAL_SOUND_ON = "common_audio/global_sound_on.mp3"
        const val GLOBAL_SOUND_OFF = "common_audio/global_sound_off.mp3"
    }

    val categories = listOf(
        Category(
            id = "alphabets",
            name = "Alphabets",
            iconResId = "icons/alphabets_icon.png",
            type = CategoryType.LEARNING
        ),
        Category(
            id = "numbers",
            name = "Numbers",
            iconResId = "icons/numbers_icon.png",
            type = CategoryType.LEARNING
        ),
        Category(
            id = "animals_quiz",
            name = "Animal Quiz",
            iconResId = "icons/animals_quiz_icon.png",
            type = CategoryType.QUIZ
        ),
        Category(
            id = "rhymes",
            name = "Nursery Rhymes",
            iconResId = "icons/rhymes_icon.png",
            type = CategoryType.RHYME
        )
    )

    val learningItems = mapOf(
        "alphabets" to listOf(
            LearningItem("alpha_a", "Apple", "alphabets/a.png", "alphabets/a.mp3"),
            LearningItem("alpha_b", "Ball", "alphabets/b.png", "alphabets/b.mp3")
        ),
        "numbers" to listOf(
            LearningItem("num_one", "One", "numbers/one.png", "numbers/one.mp3"),
            LearningItem("num_two", "Two", "numbers/two.png", "numbers/two.mp3")
        ),
        "domestic_animals" to listOf(
            LearningItem("animal_dog", "Dog", "domestic_animals/dog.png", "domestic_animals/dog.mp3"),
            LearningItem("animal_cat", "Cat", "domestic_animals/cat.png", "domestic_animals/cat.mp3")
        )
    )

    val quizQuestions = mapOf(
        "animals_quiz" to listOf(
            QuizQuestion(
                id = "quiz_animal_1",
                categoryId = "animals_quiz",
                questionAudioResId = commonAudio.WHAT_IS_THIS,
                correctAnswerId = "animal_dog",
                options = listOf(
                    QuizOption("animal_dog", "domestic_animals/dog.png"),
                    QuizOption("animal_cat", "domestic_animals/cat.png"),
                    QuizOption("alpha_a", "alphabets/a.png") // Example of wrong type
                )
            )
        )
    )

    val rhymes = listOf(
        Rhyme(
            id = "twinkle_twinkle",
            title = "Twinkle, Twinkle, Little Star",
            lyrics = listOf(
                "Twinkle, twinkle, little star,",
                "How I wonder what you are.",
                "Up above the world so high,",
                "Like a diamond in the sky.",
                "Twinkle, twinkle, little star,",
                "How I wonder what you are."
            ),
            imageResId = "nursery_rhymes/twinkle_twinkle.png",
            audioResId = "nursery_rhymes/twinkle_twinkle.mp3"
        )
    )
}
