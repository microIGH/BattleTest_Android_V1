package com.igh.battletest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.igh.battletest.ui.screens.DashboardScreen
import com.igh.battletest.ui.screens.SubjectsScreen
import com.igh.battletest.ui.screens.ProfileScreen
import androidx.compose.ui.res.stringResource


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        com.igh.battletest.manager.UserProgressManager.initialize(this)

        setContent {
            BattleTestTheme {
                BattleTestApp()
            }
        }
    }
}

@Preview
@Composable
fun BattleTestApp() {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = { BottomNavigationBar(navController) }
    ) { paddingValues ->
        NavigationHost(navController, paddingValues)
    }
}


@Composable
fun BottomNavigationBar(navController: NavHostController) {
    NavigationBar {
        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate("dashboard") },
            icon = {
                Icon(
                    imageVector = Icons.Default.Home,
                    contentDescription = "Dashboard"
                )
            },
            label = { Text(stringResource(R.string.dashboard_title)) }
        )
        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate("subjects") },
            icon = {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = "Subjects"
                )
            },
            label = { Text(stringResource(R.string.subjects_title)) }
        )
        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate("profile") },
            icon = {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Profile"
                )
            },
            label = { Text(stringResource(R.string.profile_title)) }
        )
    }
}


@Composable
fun NavigationHost(navController: NavHostController, paddingValues: androidx.compose.foundation.layout.PaddingValues) {
    NavHost(
        navController = navController,
        startDestination = "dashboard",
        modifier = Modifier.padding(paddingValues)
    ) {
        composable("dashboard") { DashboardScreen() }
        composable("subjects") { SubjectsScreen() }
        composable("profile") { ProfileScreen() }
    }
}


@Composable
fun BattleTestTheme(content: @Composable () -> Unit) {
    MaterialTheme(content = content)
}