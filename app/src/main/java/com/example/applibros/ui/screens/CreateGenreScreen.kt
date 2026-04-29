package com.example.applibros.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.applibros.ui.book.GenresViewModel

@Composable
fun CreateGenreScreen(
    genresViewModel: GenresViewModel,
    onBack: () -> Unit
) {
    var nombre by remember { mutableStateOf("") }
    val loading by genresViewModel.loading.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        TextButton(onClick = onBack) { Text("← Volver") }
        Text("Crear Nuevo Género", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre del Género") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp)
        )

        Button(
            onClick = {
                genresViewModel.crearGenero(nombre) { exito ->
                    if (exito) onBack() // Cambiado de onSave() a onBack()
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = nombre.isNotBlank() && !loading
        ) {
            Text("Guardar Género")
        }
    }
}