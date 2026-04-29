package com.example.applibros.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.applibros.ui.book.BooksViewModel
import com.example.applibros.data.models.Genero
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.collectAsState
import com.example.applibros.ui.book.GenresViewModel

@Composable
fun CreateEditBookScreen(
    booksViewModel: BooksViewModel,
    genresViewModel: GenresViewModel,
    bookId: Int? = null,
    onBack: () -> Unit,
    onSave: () -> Unit
) {
    val loading by booksViewModel.loading.collectAsState()
    val libro by booksViewModel.libroDetalle.collectAsState()
    val listaGeneros by genresViewModel.generos.collectAsState()

    var titulo by remember { mutableStateOf("") }
    var autor by remember { mutableStateOf("") }
    var isbn by remember { mutableStateOf("") }
    var generosSeleccionados by remember { mutableStateOf<List<Int>>(emptyList()) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(bookId) {
        genresViewModel.cargarGeneros()
        if (bookId != null) booksViewModel.cargarDetalle(bookId)
    }

    LaunchedEffect(libro) {
        libro?.let { l ->
            if (bookId != null) {
                titulo = l.name
                autor = l.author
                isbn = l.ISBN
                generosSeleccionados = l.generoIds
            }
        }
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())) {
        Text(text = if (bookId == null) "Crear Libro" else "Editar Libro", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(value = titulo, onValueChange = { titulo = it }, label = { Text("Título") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = autor, onValueChange = { autor = it }, label = { Text("Autor") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = isbn, onValueChange = { isbn = it }, label = { Text("ISBN") }, modifier = Modifier.fillMaxWidth())

        Spacer(modifier = Modifier.height(16.dp))

        Text("Géneros:", style = MaterialTheme.typography.titleSmall)

        listaGeneros.forEach { g: Genero ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = generosSeleccionados.contains(g.id),
                    onCheckedChange = { checked ->
                        generosSeleccionados = if (checked) generosSeleccionados + g.id else generosSeleccionados - g.id
                    }
                )
                Text(g.nombre)
            }
        }

        Button(
            onClick = {
                if (bookId == null) {
                    booksViewModel.crearLibro(titulo, autor, isbn, generoIds = generosSeleccionados) { exito, error ->
                        if (exito) onSave() else errorMessage = error
                    }
                } else {
                    booksViewModel.editarLibro(bookId, titulo, autor, isbn, generoIds = generosSeleccionados) { exito, error ->
                        if (exito) onSave() else errorMessage = error
                    }
                }
            },
            enabled = !loading,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar")
        }
    }
}