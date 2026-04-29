package com.example.applibros.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.applibros.ui.book.GenresViewModel
import com.example.applibros.data.models.Genero

@Composable
fun GenresListScreen(
    genresViewModel: GenresViewModel,
    onCrearGenero: () -> Unit
) {
    val generos by genresViewModel.generos.collectAsState()
    val loading by genresViewModel.loading.collectAsState()
    var generoAEliminar by remember { mutableStateOf<Genero?>(null) }

    // Diálogo de confirmación para eliminar (Requerimiento 8)
    if (generoAEliminar != null) {
        AlertDialog(
            onDismissRequest = { generoAEliminar = null },
            title = { Text("¿Eliminar género?") },
            text = { Text("Se eliminará '${generoAEliminar?.nombre}'.") },
            confirmButton = {
                TextButton(onClick = {
                    genresViewModel.eliminarGenero(generoAEliminar!!.id) {
                        generoAEliminar = null
                    }
                }) { Text("Eliminar", color = MaterialTheme.colorScheme.error) }
            },
            dismissButton = {
                TextButton(onClick = { generoAEliminar = null }) { Text("Cancelar") }
            }
        )
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Lista de Géneros", style = MaterialTheme.typography.headlineMedium)

        Button(onClick = onCrearGenero, modifier = Modifier.padding(vertical = 8.dp)) {
            Text("＋ Nuevo Género")
        }

        if (loading && generos.isEmpty()) {
            Box(Modifier.fillMaxSize(), Alignment.Center) { CircularProgressIndicator() }
        } else {
            LazyColumn {
                items(generos) { item ->
                    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(item.nombre)
                            IconButton(onClick = { generoAEliminar = item }) {
                                Icon(Icons.Default.Delete, "Eliminar")
                            }
                        }
                    }
                }
            }
        }
    }
}