package com.igh.battletest.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.igh.battletest.data.Student
import com.igh.battletest.data.Achievement
import com.igh.battletest.data.Subject

class ProfileViewModel : ViewModel() {
    private val _student = MutableStateFlow(
        Student(name = "Usuario", email = "test@example.com")
    )
    val student: StateFlow<Student> = _student.asStateFlow()

    private val _subjectProgress = MutableStateFlow<Map<String, Int>>(emptyMap())
    val subjectProgress: StateFlow<Map<String, Int>> = _subjectProgress.asStateFlow()

    private val _allAchievements = MutableStateFlow<List<Achievement>>(emptyList())
    val allAchievements: StateFlow<List<Achievement>> = _allAchievements.asStateFlow()
}