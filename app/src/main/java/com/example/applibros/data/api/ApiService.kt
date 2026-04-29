package com.example.applibros.data.api

import com.example.applibros.data.models.Genero
import com.example.applibros.data.models.Libro
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.DELETE
import retrofit2.http.Path
import retrofit2.Response

interface ApiService {

    @GET("books")
    suspend fun getLibros(): Response<List<Libro>>

    @GET("books/{id}")
    suspend fun getLibro(@Path("id") id: Int): Response<Libro>

    @POST("books")
    suspend fun crearLibro(@Body libro: Libro): Response<Libro>

    @PUT("books/{id}")
    suspend fun actualizarLibro(@Path("id") id: Int, @Body libro: Libro): Response<Libro>

    @DELETE("books/{id}")
    suspend fun eliminarLibro(@Path("id") id: Int): Response<Unit>

    @GET("genero")
    suspend fun getGenero(): Response<List<Genero>>

    @POST("genero")
    suspend fun crearGenero(@Body genero: Genero): Response<Genero>

    @DELETE("genero/{id}")
    suspend fun eliminarGenero(@Path("id") id: Int): Response<Unit>
}