package com.example.composebasics

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.composebasics.ui.theme.ComposeBasicsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeBasicsTheme {
                MainNavigation()
            }
        }
    }
}

@Composable
fun MainNavigation() {
    var currentScreen by remember { mutableStateOf<String?>(null) }

    when (currentScreen) {
        "birthday"   -> BirthdayScreen(onBack = { currentScreen = null })
        "card"       -> BusinessCardScreen(onBack = { currentScreen = null })
        "article"    -> ComposeArticleScreen(onBack = { currentScreen = null })
        "tasks"      -> TaskManagerScreen(onBack = { currentScreen = null })
        "quadrant"   -> ComposeQuadrantScreen(onBack = { currentScreen = null })
        else         -> HomeMenu(onNavigate = { currentScreen = it })
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeMenu(onNavigate: (String) -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Compose Basics — Módulo 1") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Text(
                    text = "Selecciona un ejercicio",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(vertical = 16.dp)
                )
            }
            val exercises = listOf(
                "birthday"  to "1. App: Feliz Cumpleaños",
                "card"      to "2. App: Tarjeta de Presentación",
                "article"   to "3. App: Artículo de Compose",
                "tasks"     to "4. App: Administrador de Tareas",
                "quadrant"  to "5. App: Cuadrante de Compose"
            )
            exercises.forEach { (key, label) ->
                item {
                    Button(
                        onClick = { onNavigate(key) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                    ) {
                        Text(text = label, fontSize = 15.sp)
                    }
                }
            }
        }
    }
}
