package com.example.applibros.ui.book

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.applibros.data.models.Genero
import com.example.applibros.data.respository.BookRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import android.util.Log

import kotlinx.coroutines.launch

class GenresViewModel(private val repo: BookRepository) : ViewModel() {

    private val _generos = MutableStateFlow<List<Genero>>(emptyList())
    val generos: StateFlow<List<Genero>> = _generos

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun cargarGeneros() {
        viewModelScope.launch {
            _loading.value = true
            repo.obtenerGeneros()
                .onSuccess { lista ->
                    _generos.value = lista
                    _error.value = null
                }
                .onFailure { e ->
                    _error.value = e.message
                }
            _loading.value = false
        }
    }

    fun crearGenero(nombre: String, onComplete: (Boolean) -> Unit) {
        if (nombre.isBlank()) {
            _error.value = "El nombre no puede estar vacío"
            onComplete(false)
            return
        }
        viewModelScope.launch {
            _loading.value = true
            val resultado = repo.crearGenero(Genero(nombre = nombre))
            _loading.value = false

            resultado.onSuccess {
                cargarGeneros()
                onComplete(true)
            }.onFailure { e ->
                _error.value = e.message
                onComplete(false)
            }
        }
    }

    fun eliminarGenero(id: Int, onComplete: (Boolean) -> Unit) {
        viewModelScope.launch {
            val resultado = repo.eliminarGenero(id)
            val exito = resultado.getOrDefault(false)
            if (exito) cargarGeneros()
            onComplete(exito)
        }
    }

    fun limpiarError() { _error.value = null }
}