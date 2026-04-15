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


@Composable
fun Quiz(modifier: Modifier = Modifier ) {

    var currentIndex by rememberSaveable() { mutableIntStateOf(0) }
    val quizQuestion = quizQuestions
    val currentQuestion = quizQuestion[currentIndex]
    var start by rememberSaveable() { mutableStateOf(true) }
    var score by rememberSaveable() { mutableIntStateOf(0) }
    var answered by rememberSaveable() { mutableStateOf(false) }
    var selectedOption by rememberSaveable() { mutableStateOf("") }
    var showResult by rememberSaveable() { mutableStateOf(false) }

    Column(
        modifier = modifier
            .padding(24.dp)
            .verticalScroll(rememberScrollState())
            .fillMaxSize(),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        if (start) {
            Text("AndroidPedia", fontSize = 28.sp)
            Spacer(modifier = Modifier.height(8.dp))

            Text("¿Cuánto sabes de Android?", fontSize = 18.sp)
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                "Estudiante: Daniel Alexander Ayala Escobar - Carnet: 00045824",
                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = { start = false }) {
                Text("Comenzar Quiz")
            }
        } else if(showResult) {
            Text("Obtuviste $score de 3", fontSize = 22.sp)

            Spacer(modifier = Modifier.height(8.dp))

            val mensaje = when (score) {
                3 -> "Experto en Android"
                2 -> "Vas muy bien"
                1 -> "Puedes mejorar"
                else -> "Estudia más"
            }

            Text(mensaje)

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = {

                start = true
                currentIndex = 0
                score = 0
                answered = false
                selectedOption = ""
                showResult = false
            }) {
                Text("Reiniciar Quiz")
            }
        } else {
            Text("Pregunta ${currentIndex + 1} de 3")
            Text("Puntaje: $score / 3")

            Spacer(modifier = Modifier.height(16.dp))

            Card {
                Text(
                    text = currentQuestion.question,
                    modifier = Modifier.padding(16.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            currentQuestion.options.forEach { option ->

                val isCorrect = option == currentQuestion.correctAnswer
                val isSelected = selectedOption == option

                val backgroundColor = if (answered) {
                    if (isCorrect) {
                        Color(0xFF4CAF50)
                    } else if (isSelected) {
                        Color(0xFFF44336)
                    } else {
                        Color.LightGray
                    }
                } else {
                    Color.LightGray
                }

                Button(
                    onClick = {
                        if (!answered) {
                            selectedOption = option
                            answered = true

                            if (isCorrect) {
                                score++
                            }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = backgroundColor
                    ),
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Text(option)
                }
            }
            if (answered) {

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    if (selectedOption == currentQuestion.correctAnswer)
                        "Correcto"
                    else
                        "Incorrecto"
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(currentQuestion.funFact)

                Spacer(modifier = Modifier.height(16.dp))

                Button(onClick = {
                    if (currentIndex < quizQuestion.size - 1) {
                        currentIndex++
                        answered = false
                        selectedOption = ""
                    } else {
                        showResult = true
                    }
                }) {
                    Text(
                        if (currentIndex == quizQuestion.size - 1)
                            "Ver Resultado"
                        else
                            "Siguiente"
                    )
                }
            }
        }
    }

}