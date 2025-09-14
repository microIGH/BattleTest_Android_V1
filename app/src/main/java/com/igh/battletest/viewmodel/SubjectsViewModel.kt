package com.igh.battletest.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.igh.battletest.data.Subject

class SubjectsViewModel : ViewModel() {
    private val _subjects = MutableStateFlow<List<Subject>>(emptyList())
    val subjects: StateFlow<List<Subject>> = _subjects.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    val filteredSubjects: List<Subject>
        get() = _subjects.value.filter {
            it.name.contains(_searchQuery.value, ignoreCase = true)
        }

    fun updateSearch(query: String) {
        _searchQuery.value = query
    }

    fun navigateToQuizzes(subjectId: String) {
        // Navigation logic
    }
}