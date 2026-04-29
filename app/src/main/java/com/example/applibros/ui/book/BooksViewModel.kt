package com.example.applibros.ui.book

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.applibros.data.models.Libro
import com.example.applibros.data.respository.BookRepository
import com.example.applibros.utils.Validators
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class BooksViewModel(
    private val repo: BookRepository
) : ViewModel() {

    private val _libros = MutableStateFlow<List<Libro>>(emptyList())
    val libros: StateFlow<List<Libro>> = _libros

    private val _libroDetalle = MutableStateFlow<Libro?>(null)
    val libroDetalle: StateFlow<Libro?> = _libroDetalle

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun cargarLibros() {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null

            val resultado = repo.obtenerLibros()
            val onFailure = resultado.onSuccess { lista ->
                _libros.value = lista }.onFailure { e ->
                _error.value = e.message ?: "Error desconocido al cargar libros"
            }

            _loading.value = false
        }
    }

    fun cargarDetalle(id: Int) {
        viewModelScope.launch {
            _loading.value = true
            val resultado = repo.obtenerLibro(id)
            resultado.onSuccess { libro ->
                _libroDetalle.value = libro
            }.onFailure { e ->
                _error.value = e.message
            }
            _loading.value = false
        }
    }

    fun crearLibro(
        titulo: String,
        autor: String,
        isbn: String,
        editorial: String? = null,
        imagen: String? = null,
        sinopsis: String? = null,
        rating: Float? = null,
        generoIds: List<Int>,
        onComplete: (Boolean, String?) -> Unit
    ) {
        if (!validarEntrada(titulo, autor, isbn, imagen, onComplete)) return

        viewModelScope.launch {
            _loading.value = true
            val nuevoLibro = Libro(
                id = 0,
                name = titulo.trim(),
                author = autor.trim(),
                ISBN = isbn.trim(),
                editorial = editorial?.trim(),
                imagen = imagen ?: "",
                sinopsis = sinopsis?.trim(),
                rating = rating,
                generoIds = generoIds
            )

            val resultado = repo.crearLibro(nuevoLibro)
            _loading.value = false

            resultado.onSuccess {
                cargarLibros()
                onComplete(true, null)
            }.onFailure { e ->
                onComplete(false, e.message ?: "Error al crear el libro")
            }
        }
    }

    fun editarLibro(
        id: Int,
        titulo: String,
        autor: String,
        isbn: String,
        editorial: String? = null,
        imagen: String? = null,
        sinopsis: String? = null,
        rating: Float? = null,
        generoIds: List<Int>,
        onComplete: (Boolean, String?) -> Unit
    ) {
        if (!validarEntrada(titulo, autor, isbn, imagen, onComplete)) return

        viewModelScope.launch {
            _loading.value = true
            val libroActualizado = Libro(
                id = id,
                name = titulo.trim(),
                author = autor.trim(),
                ISBN = isbn.trim(),
                editorial = editorial?.trim(),
                imagen = imagen?.trim() ?: "",
                sinopsis = sinopsis?.trim(),
                rating = rating,
                generoIds = generoIds
            )

            val resultado = repo.actualizarLibro(id, libroActualizado)
            _loading.value = false

            resultado.onSuccess {
                cargarLibros()
                cargarDetalle(id)
                onComplete(true, null)
            }.onFailure { e ->
                onComplete(false, e.message ?: "Error al actualizar")
            }
        }
    }

    private fun validarEntrada(
        t: String, a: String, i: String, img: String?,
        onComplete: (Boolean, String?) -> Unit
    ): Boolean {
        return when {
            t.isBlank() || a.isBlank() -> { onComplete(false, "Campos obligatorios vacíos"); false }
            !Validators.isValidISBN(i) -> { onComplete(false, "ISBN inválido"); false }
            !img.isNullOrEmpty() && !Validators.isValidUrl(img) -> { onComplete(false, "URL de imagen inválida"); false }
            else -> true
        }
    }

    fun eliminarLibro(id: Int, onComplete: (Boolean) -> Unit) {
        viewModelScope.launch {
            _loading.value = true
            val resultado = repo.eliminarLibro(id)
            _loading.value = false

            val exito = resultado.getOrDefault(false)
            if (exito) cargarLibros()
            onComplete(exito)
        }
    }

    fun limpiarError() { _error.value = null }
}