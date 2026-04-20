package com.pdm0126.taller1_00045824.UI

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import com.pdm0126.taller1_00045824.module.quizQuestions
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pdm0126.taller1_00045824.module.Question


@Composable
fun Quiz(modifier: Modifier = Modifier) {

    var currentIndex by rememberSaveable { mutableIntStateOf(0) }
    var score by rememberSaveable { mutableIntStateOf(0) }
    var selectedOption by rememberSaveable { mutableStateOf("") }
    var answered by rememberSaveable { mutableStateOf(false) }

    var screen by rememberSaveable { mutableStateOf("start") }

    val currentQuestion = quizQuestions[currentIndex]

    Column(
        modifier = modifier
            .padding(24.dp)
            .verticalScroll(rememberScrollState())
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        when (screen) {

            "start" -> {
                StartScreen {
                    screen = "quiz"
                }
            }

            "quiz" -> {
                QuestionScreen(
                    question = currentQuestion,
                    index = currentIndex,
                    score = score,
                    total = quizQuestions.size,
                    selectedOption = selectedOption,
                    answered = answered,
                    onOptionClick = { option ->
                        if (!answered) {
                            selectedOption = option
                            answered = true
                            if (option == currentQuestion.correctAnswer) {
                                score++
                            }
                        }
                    },
                    onNext = {
                        if (currentIndex < quizQuestions.size - 1) {
                            currentIndex++
                            selectedOption = ""
                            answered = false
                        } else {
                            screen = "result"
                        }
                    }
                )
            }

            "result" -> {
                ResultScreen(
                    score = score,
                    onRestart = {
                        currentIndex = 0
                        score = 0
                        selectedOption = ""
                        answered = false
                        screen = "start"
                    }
                )
            }
        }
    }
}

@Composable
fun StartScreen(onStart: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {

        Text("AndroidPedia", fontSize = 28.sp)
        Text("¿Cuánto sabes de Android?")
        Text("Daniel Alexander Ayala Escobar - 00045824")

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = onStart) {
            Text("Comenzar Quiz")
        }
    }
}

@Composable
fun QuestionScreen(
    question: Question,
    index: Int,
    score: Int,
    total: Int,
    selectedOption: String,
    answered: Boolean,
    onOptionClick: (String) -> Unit,
    onNext: () -> Unit
) {

    Column(horizontalAlignment = Alignment.CenterHorizontally) {

        Text("Pregunta ${index + 1} de $total")
        Text("Puntaje: $score / $total")

        Spacer(modifier = Modifier.height(16.dp))

        Card {
            Text(question.question, modifier = Modifier.padding(16.dp))
        }

        Spacer(modifier = Modifier.height(16.dp))

        question.options.forEach { option ->
            OptionButton(
                option,
                question.correctAnswer,
                selectedOption,
                answered
            ) {
                onOptionClick(option)
            }
        }

        if (answered) {
            AnswerSection(
                isCorrect = selectedOption == question.correctAnswer,
                funFact = question.funFact,
                isLast = index == total - 1,
                onNext = onNext
            )
        }
    }
}

@Composable
fun OptionButton(
    option: String,
    correctAnswer: String,
    selectedOption: String,
    answered: Boolean,
    onClick: () -> Unit
) {

    val isCorrect = option == correctAnswer
    val isSelected = option == selectedOption

    val backgroundColor = when {
        !answered -> Color.LightGray
        isCorrect -> Color(0xFF4CAF50)
        isSelected -> Color(0xFFF44336)
        else -> Color.LightGray
    }

    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(containerColor = backgroundColor),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Text(option)
    }
}

@Composable
fun AnswerSection(
    isCorrect: Boolean,
    funFact: String,
    isLast: Boolean,
    onNext: () -> Unit
) {

    Column(horizontalAlignment = Alignment.CenterHorizontally) {

        Text(if (isCorrect) "Correcto" else "Incorrecto")

        Spacer(modifier = Modifier.height(8.dp))

        Text(funFact)

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = onNext) {
            Text(if (isLast) "Ver Resultado" else "Siguiente")
        }
    }
}

@Composable
fun ResultScreen(score: Int, onRestart: () -> Unit) {

    val mensaje = when (score) {
        3 -> "Experto en Android"
        2 -> "Vas muy bien"
        1 -> "Puedes mejorar"
        else -> "Estudia más"
    }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {

        Text("Obtuviste $score de 3", fontSize = 22.sp)
        Text(mensaje)

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = onRestart) {
            Text("Reiniciar Quiz")
        }
    }
}