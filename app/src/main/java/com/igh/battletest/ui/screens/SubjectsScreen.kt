package com.igh.battletest.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.igh.battletest.R
import com.igh.battletest.viewmodel.SubjectsViewModel
import com.igh.battletest.data.Subject
import com.igh.battletest.manager.QuizDataManager

@Composable
fun SubjectsScreen(viewModel: SubjectsViewModel = viewModel()) {
    val searchQuery by viewModel.searchQuery.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        SearchBar(
            query = searchQuery,
            onQueryChange = viewModel::updateSearch
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(QuizDataManager.subjects.filter {
                it.name.contains(searchQuery, ignoreCase = true)
            }) { subject ->
                SubjectCard(
                    subject = subject,
                    onClick = { viewModel.navigateToQuizzes(subject.id) }
                )
            }
        }
    }
}

@Composable
fun SearchBar(
    query: String,
    onQueryChange: (String) -> Unit
) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = Modifier.fillMaxWidth(),
        placeholder = { Text(stringResource(R.string.search_subject)) },
        singleLine = true
    )
}

@Composable
fun SubjectCard(
    subject: Subject,
    onClick: () -> Unit
) {
    // Mapear IDs reales a strings localizados
    val localizedName = when(subject.id) {
        "biologia" -> stringResource(R.string.biology)
        "fisica" -> stringResource(R.string.physics)
        "quimica" -> stringResource(R.string.chemistry)
        "matematicas" -> stringResource(R.string.mathematics)
        else -> subject.name
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = subject.color)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = subject.iconVector,
                contentDescription = localizedName,
                modifier = Modifier.size(48.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = localizedName,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}