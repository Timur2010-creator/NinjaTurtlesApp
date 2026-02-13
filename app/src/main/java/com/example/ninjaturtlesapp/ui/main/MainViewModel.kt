package com.example.ninjaturtlesapp.ui.main

import androidx.lifecycle.ViewModel
import com.example.ninjaturtlesapp.data.model.Turtle
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class MainViewModel : ViewModel() {

    private val allTurtles = mutableListOf<Turtle>()

    private val _turtles = MutableStateFlow<List<Turtle>>(emptyList())
    val turtles: StateFlow<List<Turtle>> = _turtles

    fun loadTurtles() {
        // Жёстко задаём данные (можно заменить API)
        val data = listOf(
            Turtle(1, "Leonardo", "Катана", "Синий"),
            Turtle(2, "Raphael", "Сай", "Красный"),
            Turtle(3, "Donatello", "Бо", "Фиолетовый"),
            Turtle(4, "Michelangelo", "Нунчаки", "Оранжевый")
        )
        allTurtles.clear()
        allTurtles.addAll(data)
        _turtles.value = data
    }

    fun search(query: String) {
        _turtles.value = if (query.isBlank()) allTurtles
        else allTurtles.filter { it.name.contains(query, ignoreCase = true) }
    }
}