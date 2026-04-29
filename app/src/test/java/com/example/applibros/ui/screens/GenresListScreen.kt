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
import java.util.Collections.emptyList

@Composable
fun GenresListScreen(
    genresViewModel: GenresViewModel,
    onCrearGenero: () -> Unit
) {
    // RECOLECCIÓN REAL: No usamos null, usamos el state del ViewModel
    val generos by genresViewModel.generos.collectAsState(initial = emptyList())
    val loading by genresViewModel.loading.collectAsState(initial = false)
    val error by genresViewModel.error.collectAsState(initial = null)

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Géneros", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = onCrearGenero) {
            Text("＋ Nuevo Género")
        }
        Spacer(modifier = Modifier.height(12.dp))

        // Manejo de errores
        error?.let { msg ->
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)) {
                Row(modifier = Modifier.fillMaxWidth().padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(msg, color = MaterialTheme.colorScheme.onErrorContainer)
                    TextButton(onClick = { genresViewModel.limpiarError() }) { Text("✕") }
                }
            }
        }

        if (loading && generos.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else if (generos.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("No hay géneros registrados")
            }
        } else {
            LazyColumn {
                items(generos) { itemGenero ->
                    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                        Row(modifier = Modifier.fillMaxWidth().padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically) {

                            Text(text = itemGenero.nombre, style = MaterialTheme.typography.bodyLarge)

                            IconButton(onClick = { genresViewModel.eliminarGenero(itemGenero.id) { } }) {
                                Icon(Icons.Filled.Delete, contentDescription = "Eliminar")
                            }
                        }
                    }
                }
            }
        }
    }
}
