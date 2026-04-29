package com.example.applibros.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.layout.ContentScale
import coil.compose.AsyncImage
import com.example.applibros.ui.book.BooksViewModel

@Composable
fun BookDetailScreen(
    booksViewModel: BooksViewModel,
    bookId: Int,
    onBack: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    val libro by booksViewModel.libroDetalle.collectAsState()
    val loading by booksViewModel.loading.collectAsState()

    LaunchedEffect(bookId) {
        booksViewModel.cargarDetalle(bookId)
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) { Text("←") }
            Text("Detalle del Libro", style = MaterialTheme.typography.titleLarge)
        }
        Spacer(modifier = Modifier.height(12.dp))

        if (loading && libro == null) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else if (libro == null) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("No se pudo cargar la información del libro")
            }
        } else {
            val l = libro!!

            LazyColumn(modifier = Modifier.fillMaxSize()) {
                item {
                    if (l.imagen.isNotEmpty()) {
                        AsyncImage(
                            model = l.imagen,
                            contentDescription = "Portada",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(300.dp),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }

                item {
                    Text(text = l.name, style = MaterialTheme.typography.headlineMedium)
                    Text(text = "Autor: ${l.author}", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.secondary)

                    l.editorial?.takeIf { it.isNotBlank() }?.let {
                        Text(text = "Editorial: $it", style = MaterialTheme.typography.bodyMedium)
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "ISBN: ${l.ISBN}", style = MaterialTheme.typography.bodySmall)

                    l.rating?.let {
                        Text(text = "Calificación: $it/5", style = MaterialTheme.typography.bodyMedium)
                    }

                    l.sinopsis?.takeIf { it.isNotBlank() }?.let { sinopsisTexto ->
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(text = "Sinopsis:", style = MaterialTheme.typography.titleSmall)
                        Text(text = sinopsisTexto, style = MaterialTheme.typography.bodyMedium)
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(32.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = onEdit,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Editar")
                        }
                        Button(
                            onClick = onDelete,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.error
                            ),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Eliminar")
                        }
                    }
                }
            }
        }
    }
}