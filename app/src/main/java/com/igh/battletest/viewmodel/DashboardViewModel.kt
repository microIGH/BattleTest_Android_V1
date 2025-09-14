package com.igh.battletest.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.igh.battletest.data.Student
import com.igh.battletest.data.Achievement

class DashboardViewModel : ViewModel() {
    private val _student = MutableStateFlow(
        Student(name = "Usuario", email = "test@example.com")
    )
    val student: StateFlow<Student> = _student.asStateFlow()

    private val _achievements = MutableStateFlow<List<Achievement>>(emptyList())
    val achievements: StateFlow<List<Achievement>> = _achievements.asStateFlow()

    val studentName: String get() = _student.value.name
    val totalPoints: Int get() = _student.value.totalPoints
    val currentLevel: Int get() = _student.value.level
    val progressToNext: Float get() = _student.value.progressToNextLevel
    val weeklyStreak: Int get() = _student.value.currentStreak
}