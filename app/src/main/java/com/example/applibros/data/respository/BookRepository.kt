package com.example.applibros.data.respository

import com.example.applibros.data.api.ApiService
import com.example.applibros.data.models.Genero
import com.example.applibros.data.models.Libro

class BookRepository(private val api: ApiService) {
    suspend fun obtenerLibros() = try { Result.success(api.getLibros().body() ?: emptyList()) } catch (e: Exception) { Result.failure(e) }
    suspend fun obtenerLibro(id: Int) = try { Result.success(api.getLibro(id).body()) } catch (e: Exception) { Result.failure(e) }
    suspend fun crearLibro(libro: Libro) = try { Result.success(api.crearLibro(libro).body()) } catch (e: Exception) { Result.failure(e) }
    suspend fun actualizarLibro(id: Int, libro: Libro) = try { Result.success(api.actualizarLibro(id, libro).body()) } catch (e: Exception) { Result.failure(e) }
    suspend fun eliminarLibro(id: Int) = try { Result.success(api.eliminarLibro(id).isSuccessful) } catch (e: Exception) { Result.failure(e) }
    suspend fun obtenerGeneros() = try { Result.success(api.getGenero().body() ?: emptyList()) } catch (e: Exception) { Result.failure(e) }
    suspend fun crearGenero(genero: Genero) = try { Result.success(api.crearGenero(genero).body()) } catch (e: Exception) { Result.failure(e) }
    suspend fun eliminarGenero(id: Int) = try { Result.success(api.eliminarGenero(id).isSuccessful) } catch (e: Exception) { Result.failure(e) }
}